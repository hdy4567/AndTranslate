package com.viitor.ui.tab1_browser;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.viitor.hijack.HijackDispatcher;
import com.viitor.hijack.IHijackEngine;
import com.viitor.hijack.YoutubeLiveHijackEngine;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.service.SubtitleCaptureService;
import com.viitor.ui.SharedSyncViewModel;
import com.viitor.ui.tab1_browser.bridge.YoutubeJsBridgeImpl;
import com.viitor.ui.tab1_browser.memory.IMemoryManager;
import com.viitor.ui.tab1_browser.memory.Tab1MemoryManager;
import com.viitor.util.ResourceBroker;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: BrowserFragment.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u0012\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010'\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010*\u001a\u00020\u0017H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+²\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002"}, d2 = {"Lcom/viitor/ui/tab1_browser/BrowserFragment;", "Landroidx/fragment/app/Fragment;", "()V", "abLoopState", "", "customView", "Landroid/view/View;", "customViewCallback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "isOverlayActive", "", "isShadowPausing", "memoryManager", "Lcom/viitor/ui/tab1_browser/memory/IMemoryManager;", "shutdownTimerJob", "Lkotlinx/coroutines/Job;", "tempPointAMs", "", "viewModel", "Lcom/viitor/ui/tab1_browser/YoutubeViewModel;", "webView", "Landroid/webkit/WebView;", "bindViews", "", "view", "executeFullShutdown", "formatTime", "", "ms", "injectHijackScript", "observeViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "setupAbLoopButton", "setupOverlayToggleBtn", "setupWebView", "android_debug", "sharedViewModel", "Lcom/viitor/ui/SharedSyncViewModel;"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BrowserFragment extends Fragment {
    private int abLoopState;
    private View customView;
    private WebChromeClient.CustomViewCallback customViewCallback;
    private boolean isOverlayActive = true;
    private boolean isShadowPausing;
    private IMemoryManager memoryManager;
    private Job shutdownTimerJob;
    private long tempPointAMs;
    private YoutubeViewModel viewModel;
    private WebView webView;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (YoutubeViewModel) new ViewModelProvider(this).get(YoutubeViewModel.class);
        GlobalSubtitleRelay.INSTANCE.setOnRepairRequested(new Function0<Unit>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$onCreate$1
            {
                super(0);
            }

            /* compiled from: BrowserFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$onCreate$1$1", f = "BrowserFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$onCreate$1$1, reason: invalid class name */
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ BrowserFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BrowserFragment browserFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = browserFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            Log.i("BrowserFragment", "[REPAIR-TRIGGER] Injecting hijack script due to overlay signal");
                            this.this$0.injectHijackScript();
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(BrowserFragment.this), null, null, new AnonymousClass1(BrowserFragment.this, null), 3, null);
            }
        });
        GlobalSubtitleRelay.INSTANCE.setOnTogglePlayback(new Function0<Unit>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$onCreate$2
            {
                super(0);
            }

            /* compiled from: BrowserFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$onCreate$2$1", f = "BrowserFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$onCreate$2$1, reason: invalid class name */
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ BrowserFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BrowserFragment browserFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = browserFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    WebView webView;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            Log.i("BrowserFragment", "[REMOTE-PLAYBACK] Toggling video state");
                            webView = this.this$0.webView;
                            if (webView != null) {
                                webView.evaluateJavascript("if(window.andTransShadow) window.andTransShadow.toggle();", null);
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(BrowserFragment.this), null, null, new AnonymousClass1(BrowserFragment.this, null), 3, null);
            }
        });
        this.memoryManager = new Tab1MemoryManager(new Function0<Unit>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$onCreate$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Log.d("BrowserFragment", "Tab1 memory manager trigger onDestroyCallback");
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View root = inflater.inflate(ResourceBroker.INSTANCE.getLayoutBrowser(), container, false);
        Intrinsics.checkNotNull(root);
        bindViews(root);
        return root;
    }

    private final void bindViews(View view) {
        this.webView = (WebView) view.findViewById(ResourceBroker.INSTANCE.getIdWebView());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupWebView();
        setupOverlayToggleBtn(view);
        setupAbLoopButton(view);
        observeViewModel();
        IMemoryManager iMemoryManager = this.memoryManager;
        if (iMemoryManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("memoryManager");
            iMemoryManager = null;
        }
        iMemoryManager.startIdleTimer();
    }

    private final void setupWebView() {
        WebView it = this.webView;
        if (it != null) {
            it.getSettings().setJavaScriptEnabled(true);
            it.getSettings().setCacheMode(-1);
            it.getSettings().setDomStorageEnabled(true);
            if (Build.VERSION.SDK_INT >= 29) {
                it.getSettings().setForceDark(2);
            }
            YoutubeViewModel youtubeViewModel = this.viewModel;
            if (youtubeViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                youtubeViewModel = null;
            }
            YoutubeJsBridgeImpl jsBridge = new YoutubeJsBridgeImpl(youtubeViewModel);
            it.addJavascriptInterface(jsBridge, "AndTransBridge");
            it.setWebViewClient(new WebViewClient() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$setupWebView$1$1
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    BrowserFragment.this.injectHijackScript();
                }

                @Override // android.webkit.WebViewClient
                public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
                    super.doUpdateVisitedHistory(view, url, isReload);
                    Log.d("BrowserFragment", "[SPA-SYNC] URL Change detected to: " + url);
                    BrowserFragment.this.injectHijackScript();
                }
            });
            it.setWebChromeClient(new WebChromeClient() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$setupWebView$1$2
                @Override // android.webkit.WebChromeClient
                public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
                    View view2;
                    WebView webView;
                    Window window;
                    Window window2;
                    view2 = BrowserFragment.this.customView;
                    if (view2 == null) {
                        BrowserFragment.this.customView = view;
                        BrowserFragment.this.customViewCallback = callback;
                        FragmentActivity activity = BrowserFragment.this.getActivity();
                        View view3 = null;
                        View decorView = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
                        FrameLayout root = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
                        if (root != null) {
                            root.addView(view, new FrameLayout.LayoutParams(-1, -1));
                        }
                        webView = BrowserFragment.this.webView;
                        if (webView != null) {
                            webView.setVisibility(8);
                        }
                        FragmentActivity activity2 = BrowserFragment.this.getActivity();
                        if (activity2 != null && (window = activity2.getWindow()) != null) {
                            view3 = window.getDecorView();
                        }
                        if (view3 == null) {
                            return;
                        }
                        view3.setSystemUiVisibility(4102);
                        return;
                    }
                    if (callback != null) {
                        callback.onCustomViewHidden();
                    }
                }

                @Override // android.webkit.WebChromeClient
                public void onHideCustomView() {
                    WebChromeClient.CustomViewCallback customViewCallback;
                    WebView webView;
                    Window window;
                    View view;
                    Window window2;
                    FragmentActivity activity = BrowserFragment.this.getActivity();
                    View view2 = null;
                    View decorView = (activity == null || (window2 = activity.getWindow()) == null) ? null : window2.getDecorView();
                    FrameLayout root = decorView instanceof FrameLayout ? (FrameLayout) decorView : null;
                    if (root != null) {
                        view = BrowserFragment.this.customView;
                        root.removeView(view);
                    }
                    BrowserFragment.this.customView = null;
                    customViewCallback = BrowserFragment.this.customViewCallback;
                    if (customViewCallback != null) {
                        customViewCallback.onCustomViewHidden();
                    }
                    webView = BrowserFragment.this.webView;
                    if (webView != null) {
                        webView.setVisibility(0);
                    }
                    FragmentActivity activity2 = BrowserFragment.this.getActivity();
                    if (activity2 != null && (window = activity2.getWindow()) != null) {
                        view2 = window.getDecorView();
                    }
                    if (view2 == null) {
                        return;
                    }
                    view2.setSystemUiVisibility(0);
                }
            });
            it.loadUrl("https://www.youtube.com");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void injectHijackScript() {
        String script;
        WebView webView = this.webView;
        String currentUrl = webView != null ? webView.getUrl() : null;
        IHijackEngine engine = HijackDispatcher.INSTANCE.resolve(currentUrl);
        if (engine == null) {
            Log.w("BrowserFragment", "[2.JS-HIJACK] No engine for URL=" + currentUrl + ", skipping inject.");
            return;
        }
        Log.i("BrowserFragment", "[2.JS-HIJACK] Injecting " + Reflection.getOrCreateKotlinClass(engine.getClass()).getSimpleName() + " for URL=" + currentUrl);
        if (engine instanceof YoutubeLiveHijackEngine) {
            script = StringsKt.trimIndent("\n            (function() {\n                function tryIgnite() {\n                    if (window.AndTransBridge) {\n                        " + ((YoutubeLiveHijackEngine) engine).getInjectScript() + "\n                    } else {\n                        setTimeout(tryIgnite, 500);\n                    }\n                }\n                tryIgnite();\n            })();\n            ");
        } else {
            script = engine.getInjectScript();
        }
        WebView webView2 = this.webView;
        if (webView2 != null) {
            webView2.evaluateJavascript(script, null);
        }
    }

    private final void setupOverlayToggleBtn(View view) {
        FloatingActionButton toggleBtn = (FloatingActionButton) view.findViewById(ResourceBroker.INSTANCE.getIdOverlayToggle());
        if (toggleBtn != null) {
            toggleBtn.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BrowserFragment.setupOverlayToggleBtn$lambda$1(BrowserFragment.this, view2);
                }
            });
        }
        if (toggleBtn != null) {
            toggleBtn.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    boolean z;
                    z = BrowserFragment.setupOverlayToggleBtn$lambda$2(BrowserFragment.this, view2);
                    return z;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupOverlayToggleBtn$lambda$1(BrowserFragment this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent serviceIntent = new Intent(this$0.requireContext(), (Class<?>) SubtitleCaptureService.class);
        this$0.requireContext().startForegroundService(serviceIntent);
        Toast.makeText(this$0.requireContext(), "오버레이 자막창 부활", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupOverlayToggleBtn$lambda$2(BrowserFragment this$0, View it) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isOverlayActive = !this$0.isOverlayActive;
        Job job = this$0.shutdownTimerJob;
        YoutubeViewModel youtubeViewModel = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Intent serviceIntent = new Intent(this$0.requireContext(), (Class<?>) SubtitleCaptureService.class);
        if (this$0.isOverlayActive) {
            YoutubeViewModel youtubeViewModel2 = this$0.viewModel;
            if (youtubeViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                youtubeViewModel = youtubeViewModel2;
            }
            youtubeViewModel.reviveEngine();
            this$0.injectHijackScript();
            this$0.requireContext().startForegroundService(serviceIntent);
            Toast.makeText(this$0.requireContext(), "실시간 오버레이 엔진 재점화", 0).show();
        } else {
            this$0.requireContext().stopService(serviceIntent);
            Toast.makeText(this$0.requireContext(), "오버레이 엔진 셧다운 예약", 0).show();
            LifecycleOwner viewLifecycleOwner = this$0.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new BrowserFragment$setupOverlayToggleBtn$2$1(this$0, null), 3, null);
            this$0.shutdownTimerJob = launch$default;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeFullShutdown() {
        WebView webView;
        Intent serviceIntent = new Intent(requireContext(), (Class<?>) SubtitleCaptureService.class);
        requireContext().stopService(serviceIntent);
        HijackDispatcher hijackDispatcher = HijackDispatcher.INSTANCE;
        WebView webView2 = this.webView;
        YoutubeViewModel youtubeViewModel = null;
        IHijackEngine engine = hijackDispatcher.resolve(webView2 != null ? webView2.getUrl() : null);
        if (engine != null && (webView = this.webView) != null) {
            webView.evaluateJavascript(engine.getShutdownScript(), null);
        }
        YoutubeViewModel youtubeViewModel2 = this.viewModel;
        if (youtubeViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            youtubeViewModel = youtubeViewModel2;
        }
        youtubeViewModel.shutdownEngine();
        Toast.makeText(requireContext(), "엔진 완전 셧다운 완료", 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatTime(long ms) {
        long totalSec = ms / 1000;
        long j = 60;
        long min = totalSec / j;
        long sec = totalSec % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(min), Long.valueOf(sec)}, 2));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final void setupAbLoopButton(View view) {
        final MaterialButton btnAbLoop = (MaterialButton) view.findViewById(ResourceBroker.INSTANCE.getIdBrowserAbLoop());
        if (btnAbLoop != null) {
            btnAbLoop.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BrowserFragment.setupAbLoopButton$lambda$4(BrowserFragment.this, btnAbLoop, view2);
                }
            });
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new BrowserFragment$setupAbLoopButton$2(this, btnAbLoop, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAbLoopButton$lambda$4(BrowserFragment this$0, MaterialButton $btnAbLoop, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        YoutubeViewModel youtubeViewModel = this$0.viewModel;
        if (youtubeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            youtubeViewModel = null;
        }
        long curTime = youtubeViewModel.getCurrentTimeMs().getValue().longValue();
        switch (this$0.abLoopState) {
            case 0:
                this$0.tempPointAMs = curTime;
                this$0.abLoopState = 1;
                $btnAbLoop.setText("[A] " + this$0.formatTime(curTime) + " ➔ B 설정");
                $btnAbLoop.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#FFB300")));
                $btnAbLoop.setBackgroundColor(Color.parseColor("#E6332800"));
                Toast.makeText(this$0.requireContext(), "시작점 A (" + this$0.formatTime(this$0.tempPointAMs) + ") 지정됨. 종료 지점에서 다시 누르세요.", 0).show();
                break;
            case 1:
                long j = this$0.tempPointAMs;
                long pointBMs = curTime > j ? curTime : j + 3000;
                GlobalSubtitleRelay.setAbLoop$default(GlobalSubtitleRelay.INSTANCE, this$0.tempPointAMs, pointBMs, false, 4, null);
                this$0.abLoopState = 2;
                $btnAbLoop.setText("🔁 " + this$0.formatTime(this$0.tempPointAMs) + "~" + this$0.formatTime(pointBMs));
                $btnAbLoop.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
                $btnAbLoop.setBackgroundColor(Color.parseColor("#E61B3A24"));
                Toast.makeText(this$0.requireContext(), "🔁 A-B 루프 활성화: " + this$0.formatTime(this$0.tempPointAMs) + " ~ " + this$0.formatTime(pointBMs), 0).show();
                break;
            case 2:
                GlobalSubtitleRelay.INSTANCE.clearAbLoop();
                this$0.abLoopState = 0;
                $btnAbLoop.setText("[A-B] 구간 반복");
                $btnAbLoop.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#55FFFFFF")));
                $btnAbLoop.setBackgroundColor(Color.parseColor("#D91E1E1E"));
                Toast.makeText(this$0.requireContext(), "구간 반복 해제됨", 0).show();
                break;
        }
    }

    private final void observeViewModel() {
        final BrowserFragment $this$activityViewModels_u24default$iv = this;
        final Function0 extrasProducer$iv = null;
        final Lazy sharedViewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy($this$activityViewModels_u24default$iv, Reflection.getOrCreateKotlinClass(SharedSyncViewModel.class), new Function0<ViewModelStore>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function0 = Function0.this;
                if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = $this$activityViewModels_u24default$iv.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        YoutubeViewModel youtubeViewModel = this.viewModel;
        if (youtubeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            youtubeViewModel = null;
        }
        youtubeViewModel.setOnVideoDetected(new Function1<String, Unit>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String videoId) {
                SharedSyncViewModel observeViewModel$lambda$5;
                Intrinsics.checkNotNullParameter(videoId, "videoId");
                observeViewModel$lambda$5 = BrowserFragment.observeViewModel$lambda$5(sharedViewModel$delegate);
                observeViewModel$lambda$5.broadcastVideoId(videoId);
            }
        });
        YoutubeViewModel youtubeViewModel2 = this.viewModel;
        if (youtubeViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            youtubeViewModel2 = null;
        }
        youtubeViewModel2.setOnLiveFallbackListener(new Function0<Unit>() { // from class: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* compiled from: BrowserFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$2$1", f = "BrowserFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$2$1, reason: invalid class name */
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ BrowserFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BrowserFragment browserFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = browserFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    WebView webView;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            webView = this.this$0.webView;
                            if (webView != null) {
                                webView.evaluateJavascript(YoutubeLiveHijackEngine.INSTANCE.getInjectScript(), null);
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Log.e("BrowserFragment", "⚠️ [ENGINE-SWAP] VOD Engine signaled failure. Swapping to LIVE OMEGA...");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(BrowserFragment.this), null, null, new AnonymousClass1(BrowserFragment.this, null), 3, null);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new BrowserFragment$observeViewModel$3(this, sharedViewModel$delegate, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new BrowserFragment$observeViewModel$4(this, sharedViewModel$delegate, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new BrowserFragment$observeViewModel$5(sharedViewModel$delegate, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedSyncViewModel observeViewModel$lambda$5(Lazy<SharedSyncViewModel> lazy) {
        return lazy.getValue();
    }
}
