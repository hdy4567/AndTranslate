package com.viitor.ui.tab1_browser;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.ui.SharedSyncViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: BrowserFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$3", f = "BrowserFragment.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class BrowserFragment$observeViewModel$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Lazy<SharedSyncViewModel> $sharedViewModel$delegate;
    int label;
    final /* synthetic */ BrowserFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserFragment$observeViewModel$3(BrowserFragment browserFragment, Lazy<SharedSyncViewModel> lazy, Continuation<? super BrowserFragment$observeViewModel$3> continuation) {
        super(2, continuation);
        this.this$0 = browserFragment;
        this.$sharedViewModel$delegate = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserFragment$observeViewModel$3(this.this$0, this.$sharedViewModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserFragment$observeViewModel$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: BrowserFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "timeMs", ""}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$3$1", f = "BrowserFragment.kt", i = {0}, l = {345}, m = "invokeSuspend", n = {"loop"}, s = {"L$0"})
    /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$3$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<SharedSyncViewModel> $sharedViewModel$delegate;
        /* synthetic */ long J$0;
        Object L$0;
        int label;
        final /* synthetic */ BrowserFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BrowserFragment browserFragment, Lazy<SharedSyncViewModel> lazy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = browserFragment;
            this.$sharedViewModel$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$sharedViewModel$delegate, continuation);
            anonymousClass1.J$0 = ((Number) obj).longValue();
            return anonymousClass1;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                java.lang.String r2 = ");"
                java.lang.String r3 = "if(window.andTransShadow) window.andTransShadow.seekTo("
                r4 = 0
                switch(r1) {
                    case 0: goto L1f;
                    case 1: goto L16;
                    default: goto Le;
                }
            Le:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L16:
                r0 = r10
                java.lang.Object r1 = r0.L$0
                com.viitor.pipeline.core.GlobalSubtitleRelay$LoopConfig r1 = (com.viitor.pipeline.core.GlobalSubtitleRelay.LoopConfig) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L7d
            L1f:
                kotlin.ResultKt.throwOnFailure(r11)
                r1 = r10
                long r5 = r1.J$0
                kotlin.Lazy<com.viitor.ui.SharedSyncViewModel> r7 = r1.$sharedViewModel$delegate
                com.viitor.ui.SharedSyncViewModel r7 = com.viitor.ui.tab1_browser.BrowserFragment.access$observeViewModel$lambda$5(r7)
                r7.broadcastRealtimeSync(r5)
                com.viitor.pipeline.core.GlobalSubtitleRelay r7 = com.viitor.pipeline.core.GlobalSubtitleRelay.INSTANCE
                kotlinx.coroutines.flow.StateFlow r7 = r7.getLoopConfig()
                java.lang.Object r7 = r7.getValue()
                com.viitor.pipeline.core.GlobalSubtitleRelay$LoopConfig r7 = (com.viitor.pipeline.core.GlobalSubtitleRelay.LoopConfig) r7
                boolean r8 = r7.getEnabled()
                if (r8 == 0) goto Lcf
                long r8 = r7.getEndMs()
                int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                if (r8 < 0) goto Lcf
                com.viitor.ui.tab1_browser.BrowserFragment r8 = r1.this$0
                boolean r8 = com.viitor.ui.tab1_browser.BrowserFragment.access$isShadowPausing$p(r8)
                if (r8 != 0) goto Lcf
                boolean r5 = r7.getShadowPauseEnabled()
                if (r5 == 0) goto Laa
                com.viitor.ui.tab1_browser.BrowserFragment r5 = r1.this$0
                r6 = 1
                com.viitor.ui.tab1_browser.BrowserFragment.access$setShadowPausing$p(r5, r6)
                com.viitor.ui.tab1_browser.BrowserFragment r5 = r1.this$0
                android.webkit.WebView r5 = com.viitor.ui.tab1_browser.BrowserFragment.access$getWebView$p(r5)
                if (r5 == 0) goto L69
                java.lang.String r8 = "var v=document.querySelector('video'); if(v) v.pause();"
                r5.evaluateJavascript(r8, r4)
            L69:
                long r8 = r7.getShadowPauseMs()
                r5 = r1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r1.L$0 = r7
                r1.label = r6
                java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r8, r5)
                if (r5 != r0) goto L7b
                return r0
            L7b:
                r0 = r1
                r1 = r7
            L7d:
                com.viitor.ui.tab1_browser.BrowserFragment r5 = r0.this$0
                android.webkit.WebView r5 = com.viitor.ui.tab1_browser.BrowserFragment.access$getWebView$p(r5)
                if (r5 == 0) goto La2
                long r6 = r1.getStartMs()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.StringBuilder r3 = r8.append(r3)
                java.lang.StringBuilder r3 = r3.append(r6)
                java.lang.StringBuilder r2 = r3.append(r2)
                java.lang.String r2 = r2.toString()
                r5.evaluateJavascript(r2, r4)
            La2:
                com.viitor.ui.tab1_browser.BrowserFragment r1 = r0.this$0
                r2 = 0
                com.viitor.ui.tab1_browser.BrowserFragment.access$setShadowPausing$p(r1, r2)
                r1 = r0
                goto Lcf
            Laa:
                com.viitor.ui.tab1_browser.BrowserFragment r0 = r1.this$0
                android.webkit.WebView r0 = com.viitor.ui.tab1_browser.BrowserFragment.access$getWebView$p(r0)
                if (r0 == 0) goto Lcf
                long r5 = r7.getStartMs()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.StringBuilder r3 = r8.append(r3)
                java.lang.StringBuilder r3 = r3.append(r5)
                java.lang.StringBuilder r2 = r3.append(r2)
                java.lang.String r2 = r2.toString()
                r0.evaluateJavascript(r2, r4)
            Lcf:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        YoutubeViewModel youtubeViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                youtubeViewModel = this.this$0.viewModel;
                if (youtubeViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    youtubeViewModel = null;
                }
                this.label = 1;
                if (FlowKt.collectLatest(youtubeViewModel.getCurrentTimeMs(), new AnonymousClass1(this.this$0, this.$sharedViewModel$delegate, null), this) != coroutine_suspended) {
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
