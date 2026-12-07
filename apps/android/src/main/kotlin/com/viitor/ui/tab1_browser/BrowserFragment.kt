package com.viitor.ui.tab1_browser

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.viitor.ui.SharedSyncViewModel
import com.viitor.ui.tab1_browser.bridge.YoutubeJsBridgeImpl
import com.viitor.ui.tab1_browser.domain.OverlayModel
import com.viitor.hijack.HijackDispatcher
import com.viitor.hijack.YoutubeLiveHijackEngine
import com.viitor.ui.tab1_browser.memory.IMemoryManager
import com.viitor.ui.tab1_browser.memory.Tab1MemoryManager
import com.viitor.util.ResourceBroker
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class BrowserFragment : Fragment() {

    private lateinit var viewModel: YoutubeViewModel
    private lateinit var memoryManager: IMemoryManager
    
    private var webView: WebView? = null
    private var isOverlayActive = true
    private var isShadowPausing = false

    // 5초 셧다운 데스 타이머 예약 객체 (Side Bubble 또는 전역 셧다운 발생시 사용)
    private var shutdownTimerJob: Job? = null
    
    // [FULLSCREEN-STABILIZATION] 전체화면 대응용 뷰 핸들러
    private var customView: View? = null
    private var customViewCallback: WebChromeClient.CustomViewCallback? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[YoutubeViewModel::class.java]
        
        // [REPAIR-ENGINE] 오버레이의 수리 요청을 수신하여 JS 엔진 재주입 실행
        com.viitor.pipeline.core.GlobalSubtitleRelay.onRepairRequested = {
            lifecycleScope.launch {
                Log.i("BrowserFragment", "[REPAIR-TRIGGER] Injecting hijack script due to overlay signal")
                injectHijackScript()
            }
        }

        // [REMOTE-PLAYBACK] 오버레이의 재생/정지 버튼 연동 (⏯)
        com.viitor.pipeline.core.GlobalSubtitleRelay.onTogglePlayback = {
            lifecycleScope.launch {
                Log.i("BrowserFragment", "[REMOTE-PLAYBACK] Toggling video state")
                webView?.evaluateJavascript("if(window.andTransShadow) window.andTransShadow.toggle();", null)
            }
        }

        memoryManager = Tab1MemoryManager(
            onDestroyCallback = {
                Log.d("BrowserFragment", "Tab1 memory manager trigger onDestroyCallback")
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(ResourceBroker.layoutBrowser, container, false)
        bindViews(root)
        return root
    }

    private fun bindViews(view: View) {
        webView = view.findViewById(ResourceBroker.idWebView)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupWebView()
        setupOverlayToggleBtn(view)
        setupAbLoopButton(view)
        observeViewModel()
        memoryManager.startIdleTimer()
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun setupWebView() {
        webView?.let {
            it.settings.javaScriptEnabled = true
            it.settings.cacheMode = WebSettings.LOAD_DEFAULT
            it.settings.domStorageEnabled = true

            // [NATIVE-DARK-MODE] 구글/유튜브 다크모드 강제 적용 (Force Dark)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                it.settings.forceDark = WebSettings.FORCE_DARK_ON
            }
            
            val jsBridge = YoutubeJsBridgeImpl(viewModel)
            it.addJavascriptInterface(jsBridge, "AndTransBridge")

            it.webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    super.onPageFinished(view, url)
                    injectHijackScript()
                }

                override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
                    super.doUpdateVisitedHistory(view, url, isReload)
                    // [SPA-HYDRATION] URL 변화(pushState) 감지하여 엔진 재주입
                    Log.d("BrowserFragment", "[SPA-SYNC] URL Change detected to: $url")
                    injectHijackScript()
                }
            }

            // [FULLSCREEN-STABILIZATION] 전체화면 대응을 위한 WebChromeClient 적용
            it.webChromeClient = object : WebChromeClient() {
                override fun onShowCustomView(view: View?, callback: CustomViewCallback?) {
                    if (customView != null) {
                        callback?.onCustomViewHidden()
                        return
                    }
                    customView = view
                    customViewCallback = callback

                    val root = activity?.window?.decorView as? FrameLayout
                    root?.addView(view, FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                    ))
                    webView?.visibility = View.GONE
                    
                    // [IMMERSIVE-MODE] 유저의 피드백을 반영하여 정교한 시스템 UI 상수 적용
                    activity?.window?.decorView?.systemUiVisibility = (View.SYSTEM_UI_FLAG_FULLSCREEN 
                            or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION 
                            or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY)
                }

                override fun onHideCustomView() {
                    val root = activity?.window?.decorView as? FrameLayout
                    root?.removeView(customView)
                    customView = null
                    customViewCallback?.onCustomViewHidden()
                    
                    webView?.visibility = View.VISIBLE
                    // 시스템 UI 복구
                    activity?.window?.decorView?.systemUiVisibility = View.SYSTEM_UI_FLAG_VISIBLE
                }
            }

            it.loadUrl("https://www.youtube.com")
        }
    }

    private fun injectHijackScript() {
        val currentUrl = webView?.url
        val engine = HijackDispatcher.resolve(currentUrl)
        if (engine == null) {
            Log.w("BrowserFragment", "[2.JS-HIJACK] No engine for URL=$currentUrl, skipping inject.")
            return
        }
        
        Log.i("BrowserFragment", "[2.JS-HIJACK] Injecting ${engine::class.simpleName} for URL=$currentUrl")
        
        val script = if (engine is YoutubeLiveHijackEngine) {
            // [V7-DEEP-IGNITION] 브릿지 준비 완료 시점에 즉시 SONAR 가동
            """
            (function() {
                function tryIgnite() {
                    if (window.AndTransBridge) {
                        ${engine.injectScript}
                    } else {
                        setTimeout(tryIgnite, 500);
                    }
                }
                tryIgnite();
            })();
            """.trimIndent()
        } else {
            engine.injectScript
        }

        webView?.evaluateJavascript(script, null)
    }

    private fun setupOverlayToggleBtn(view: View) {
        val toggleBtn = view.findViewById<FloatingActionButton>(ResourceBroker.idOverlayToggle)

        // [SINGLE-CLICK] 오버레이 자막창 즉시 부활/노출
        toggleBtn?.setOnClickListener {
            val serviceIntent = Intent(requireContext(), com.viitor.service.SubtitleCaptureService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                requireContext().startForegroundService(serviceIntent)
            } else {
                requireContext().startService(serviceIntent)
            }
            Toast.makeText(requireContext(), "오버레이 자막창 부활", Toast.LENGTH_SHORT).show()
        }

        // [LONG-CLICK] 엔진 셧다운/재점화 (기존 로직 유지)
        toggleBtn?.setOnLongClickListener {
            isOverlayActive = !isOverlayActive
            shutdownTimerJob?.cancel()

            val serviceIntent = Intent(requireContext(), com.viitor.service.SubtitleCaptureService::class.java)

            if (isOverlayActive) {
                // 부활 시퀀스: 엔진 재점화 및 서비스 기동
                viewModel.reviveEngine()
                injectHijackScript()
                
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    requireContext().startForegroundService(serviceIntent)
                } else {
                    requireContext().startService(serviceIntent)
                }
                
                Toast.makeText(requireContext(), "실시간 오버레이 엔진 재점화", Toast.LENGTH_SHORT).show()
            } else {
                // 종료 시퀀스: 서비스 중단 및 5초 후 완전 셧다운 예약
                requireContext().stopService(serviceIntent)
                Toast.makeText(requireContext(), "오버레이 엔진 셧다운 예약", Toast.LENGTH_SHORT).show()
                
                shutdownTimerJob = viewLifecycleOwner.lifecycleScope.launch {
                    delay(5000)
                    if (!isOverlayActive) {
                        executeFullShutdown()
                    }
                }
            }
            true
        }
    }

    private fun executeFullShutdown() {
        val serviceIntent = Intent(requireContext(), com.viitor.service.SubtitleCaptureService::class.java)
        requireContext().stopService(serviceIntent)

        val engine = HijackDispatcher.resolve(webView?.url)
        engine?.let { webView?.evaluateJavascript(it.shutdownScript, null) }
        viewModel.shutdownEngine()
        Toast.makeText(requireContext(), "엔진 완전 셧다운 완료", Toast.LENGTH_LONG).show()
    }

    private var abLoopState = 0 // 0: IDLE, 1: POINT_A_SET, 2: LOOPING
    private var tempPointAMs = 0L

    private fun formatTime(ms: Long): String {
        val totalSec = ms / 1000
        val min = totalSec / 60
        val sec = totalSec % 60
        return String.format("%02d:%02d", min, sec)
    }

    private fun setupAbLoopButton(view: View) {
        val btnAbLoop = view.findViewById<com.google.android.material.button.MaterialButton>(ResourceBroker.idBrowserAbLoop)
        btnAbLoop?.setOnClickListener {
            val curTime = viewModel.currentTimeMs.value
            when (abLoopState) {
                0 -> {
                    tempPointAMs = curTime
                    abLoopState = 1
                    btnAbLoop.text = "[A] ${formatTime(tempPointAMs)} ➔ B 설정"
                    btnAbLoop.strokeColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#FFB300"))
                    btnAbLoop.setBackgroundColor(android.graphics.Color.parseColor("#E6332800"))
                    Toast.makeText(requireContext(), "시작점 A (${formatTime(tempPointAMs)}) 지정됨. 종료 지점에서 다시 누르세요.", Toast.LENGTH_SHORT).show()
                }
                1 -> {
                    val pointBMs = if (curTime > tempPointAMs) curTime else tempPointAMs + 3000L
                    com.viitor.pipeline.core.GlobalSubtitleRelay.setAbLoop(tempPointAMs, pointBMs)
                    abLoopState = 2
                    btnAbLoop.text = "🔁 ${formatTime(tempPointAMs)}~${formatTime(pointBMs)}"
                    btnAbLoop.strokeColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#4CAF50"))
                    btnAbLoop.setBackgroundColor(android.graphics.Color.parseColor("#E61B3A24"))
                    Toast.makeText(requireContext(), "🔁 A-B 루프 활성화: ${formatTime(tempPointAMs)} ~ ${formatTime(pointBMs)}", Toast.LENGTH_SHORT).show()
                }
                2 -> {
                    com.viitor.pipeline.core.GlobalSubtitleRelay.clearAbLoop()
                    abLoopState = 0
                    btnAbLoop.text = "[A-B] 구간 반복"
                    btnAbLoop.strokeColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#55FFFFFF"))
                    btnAbLoop.setBackgroundColor(android.graphics.Color.parseColor("#D91E1E1E"))
                    Toast.makeText(requireContext(), "구간 반복 해제됨", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // LoopConfig 상태 관찰하여 외부에서 루프 해제/설정 시에도 동기화
        viewLifecycleOwner.lifecycleScope.launch {
            com.viitor.pipeline.core.GlobalSubtitleRelay.loopConfig.collectLatest { config ->
                if (!config.enabled && abLoopState == 2) {
                    abLoopState = 0
                    btnAbLoop?.text = "[A-B] 구간 반복"
                    btnAbLoop?.strokeColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#55FFFFFF"))
                    btnAbLoop?.setBackgroundColor(android.graphics.Color.parseColor("#D91E1E1E"))
                } else if (config.enabled && abLoopState != 2) {
                    abLoopState = 2
                    btnAbLoop?.text = "🔁 ${formatTime(config.startMs)}~${formatTime(config.endMs)}"
                    btnAbLoop?.strokeColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#4CAF50"))
                    btnAbLoop?.setBackgroundColor(android.graphics.Color.parseColor("#E61B3A24"))
                }
            }
        }
    }

    private fun observeViewModel() {
        val sharedViewModel: SharedSyncViewModel by activityViewModels() // [CROSS-TAB]
        
        // [VIDEO-CHANGE-SYNC] 자동 감지된 비디오 정보를 공유 뷰모델에 전파하여 타 탭 상태 동기화
        viewModel.onVideoDetected = { videoId ->
            sharedViewModel.broadcastVideoId(videoId)
        }

        viewModel.onLiveFallbackListener = {
            Log.e("BrowserFragment", "⚠️ [ENGINE-SWAP] VOD Engine signaled failure. Swapping to LIVE OMEGA...")
            lifecycleScope.launch {
                webView?.evaluateJavascript(com.viitor.hijack.YoutubeLiveHijackEngine.injectScript, null)
            }
        }

        // [AB-LOOP & SHADOW-PAUSE] 재생 시간 감시 후 종료점(B) 도달 시 시작점(A)으로 루프
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.currentTimeMs.collectLatest { timeMs ->
                sharedViewModel.broadcastRealtimeSync(timeMs)
                val loop = com.viitor.pipeline.core.GlobalSubtitleRelay.loopConfig.value
                // [AB-LOOP] 앵커 2개(A,B) + 기존 앵커 점프(commandJumpToTime) 재사용: 비교 1회, 추가 렌더 없음
                if (loop.enabled && timeMs >= loop.endMs && !isShadowPausing) {
                    if (loop.shadowPauseEnabled) {
                        isShadowPausing = true
                        webView?.evaluateJavascript("var v=document.querySelector('video'); if(v) v.pause();", null)
                        // collectLatest 취소에 휘말려 isShadowPausing이 true로 고착되지 않도록 별도 코루틴 + finally
                        viewLifecycleOwner.lifecycleScope.launch {
                            try {
                                kotlinx.coroutines.delay(loop.shadowPauseMs)
                                sharedViewModel.commandJumpToTime(loop.startMs)
                            } finally {
                                isShadowPausing = false
                            }
                        }
                    } else {
                        sharedViewModel.commandJumpToTime(loop.startMs)
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.overlayState.collectLatest { model ->
                if (model.payload.origin1layer.isBlank()) return@collectLatest
                
                // [SCRIPT-ACCRUAL] 번역된 데이터를 공유 뷰모델 리스트에 실시간 누적 (2탭 동화)
                sharedViewModel.appendScript(
                    com.viitor.pipeline.core.SubtitleData(
                        origin1layer = model.payload.origin1layer,
                        tras2layer = model.tras2layer,
                        pron3layer = model.pron3layer,
                        anchorTimeMs = model.payload.anchorTimeMs // 보정된 시간 전달
                    )
                )
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            sharedViewModel.jumpCommandEvent.collectLatest { targetTimeMs ->
                Log.i("BrowserFragment", "[WARP] Jumping to $targetTimeMs ms")
                webView?.evaluateJavascript("if(window.andTransShadow) window.andTransShadow.seekTo($targetTimeMs);", null)
            }
        }
    }
}
