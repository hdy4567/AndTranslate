package com.viitor.hijack;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.text.Regex;

/* compiled from: TwitchHijackEngine.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/viitor/hijack/TwitchHijackEngine;", "Lcom/viitor/hijack/IHijackEngine;", "()V", "injectScript", "", "getInjectScript", "()Ljava/lang/String;", "shutdownScript", "getShutdownScript", "urlPattern", "Lkotlin/text/Regex;", "getUrlPattern", "()Lkotlin/text/Regex;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class TwitchHijackEngine implements IHijackEngine {
    public static final TwitchHijackEngine INSTANCE = new TwitchHijackEngine();
    private static final Regex urlPattern = new Regex("twitch\\.tv");
    private static final String injectScript = "javascript:(function() {\n    const TAG = '[ANDTRANS][2.JS-HIJACK][TWITCH]';\n    console.log(TAG + ' Premium 0.1s Engine Injecting...');\n\n    if (window.andTransObserver) { window.andTransObserver.disconnect(); }\n    if (window.andTransIntervalId) { clearInterval(window.andTransIntervalId); }\n\n    let lastText = \"\";\n    let lastSyncTime = 0;\n\n    const captureTwitch = (force = false) => {\n        const video = document.querySelector('video');\n        if (!video) return;\n\n        // [SELECTOR] 트위치 자막 컨테이너 및 텍스트 추출\n        const captions = document.querySelectorAll('.player-captions-container span');\n        const fullText = Array.from(captions).map(e => e.innerText).join(' ').trim();\n        const aTime = Math.floor(video.currentTime * 1000);\n\n        // [ANCHORING] 0.3초 주기 시간 동기화 브로드캐스트\n        if (Math.abs(Date.now() - lastSyncTime) >= 300 || force) {\n            lastSyncTime = Date.now();\n            if (window.AndTransBridge) {\n                AndTransBridge.onTimeUpdate(aTime);\n            }\n        }\n\n        if (fullText !== lastText || force) {\n            if (fullText !== lastText) {\n                console.log(TAG + ' [2.JS-HIJACK] Captured: ' + fullText.substring(0, 30));\n            }\n            lastText = fullText;\n            \n            const payload = JSON.stringify({ anchorTimeMs: aTime, origin1layer: fullText });\n            if (window.AndTransBridge && fullText) {\n                AndTransBridge.onSubtitleExtracted(payload);\n            }\n        }\n    };\n\n    // [PERFORMANCE] 0.1초(100ms) 성능 지표용 폴링 엔진\n    window.andTransIntervalId = setInterval(() => captureTwitch(false), 100);\n\n    // [REACTIVE] 즉각적 자막 생성을 위한 옵저버 병행\n    let targetNode = document.querySelector('.player-captions-container') || document.body;\n    window.andTransObserver = new MutationObserver(() => captureTwitch(false));\n    window.andTransObserver.observe(targetNode, { childList: true, subtree: true });\n\n    console.log(TAG + ' 0.1s High-Perf Tracking enabled.');\n})();";
    private static final String shutdownScript = "javascript:(function() {\n    if (window.andTransObserver) { window.andTransObserver.disconnect(); window.andTransObserver = null; }\n    if (window.andTransIntervalId) { clearInterval(window.andTransIntervalId); window.andTransIntervalId = null; }\n    console.log('[ANDTRANS][TWITCH] Hijack Shutdown complete.');\n})();";

    private TwitchHijackEngine() {
    }

    @Override // com.viitor.hijack.IHijackEngine
    public Regex getUrlPattern() {
        return urlPattern;
    }

    @Override // com.viitor.hijack.IHijackEngine
    public String getInjectScript() {
        return injectScript;
    }

    @Override // com.viitor.hijack.IHijackEngine
    public String getShutdownScript() {
        return shutdownScript;
    }
}
