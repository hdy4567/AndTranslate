package com.viitor.ui.tab1_browser;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.ui.SharedSyncViewModel;
import com.viitor.ui.tab1_browser.domain.OverlayModel;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: BrowserFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$4", f = "BrowserFragment.kt", i = {}, l = {356}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class BrowserFragment$observeViewModel$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Lazy<SharedSyncViewModel> $sharedViewModel$delegate;
    int label;
    final /* synthetic */ BrowserFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserFragment$observeViewModel$4(BrowserFragment browserFragment, Lazy<SharedSyncViewModel> lazy, Continuation<? super BrowserFragment$observeViewModel$4> continuation) {
        super(2, continuation);
        this.this$0 = browserFragment;
        this.$sharedViewModel$delegate = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserFragment$observeViewModel$4(this.this$0, this.$sharedViewModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserFragment$observeViewModel$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: BrowserFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "model", "Lcom/viitor/ui/tab1_browser/domain/OverlayModel;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$4$1", f = "BrowserFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$observeViewModel$4$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<OverlayModel, Continuation<? super Unit>, Object> {
        final /* synthetic */ Lazy<SharedSyncViewModel> $sharedViewModel$delegate;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Lazy<SharedSyncViewModel> lazy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sharedViewModel$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sharedViewModel$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(OverlayModel overlayModel, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(overlayModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharedSyncViewModel observeViewModel$lambda$5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    OverlayModel model = (OverlayModel) this.L$0;
                    if (StringsKt.isBlank(model.getPayload().getOrigin1layer())) {
                        return Unit.INSTANCE;
                    }
                    observeViewModel$lambda$5 = BrowserFragment.observeViewModel$lambda$5(this.$sharedViewModel$delegate);
                    observeViewModel$lambda$5.appendScript(new SubtitleData(null, model.getPayload().getAnchorTimeMs(), model.getPayload().getOrigin1layer(), model.getTras2layer(), model.getPron3layer(), 1, null));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
                if (FlowKt.collectLatest(youtubeViewModel.getOverlayState(), new AnonymousClass1(this.$sharedViewModel$delegate, null), this) != coroutine_suspended) {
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
