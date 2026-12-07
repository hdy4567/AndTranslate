package com.viitor.ui.tab1_browser;

import android.content.res.ColorStateList;
import android.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButton;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: BrowserFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$setupAbLoopButton$2", f = "BrowserFragment.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class BrowserFragment$setupAbLoopButton$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MaterialButton $btnAbLoop;
    int label;
    final /* synthetic */ BrowserFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserFragment$setupAbLoopButton$2(BrowserFragment browserFragment, MaterialButton materialButton, Continuation<? super BrowserFragment$setupAbLoopButton$2> continuation) {
        super(2, continuation);
        this.this$0 = browserFragment;
        this.$btnAbLoop = materialButton;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserFragment$setupAbLoopButton$2(this.this$0, this.$btnAbLoop, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserFragment$setupAbLoopButton$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: BrowserFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "config", "Lcom/viitor/pipeline/core/GlobalSubtitleRelay$LoopConfig;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.tab1_browser.BrowserFragment$setupAbLoopButton$2$1", f = "BrowserFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.viitor.ui.tab1_browser.BrowserFragment$setupAbLoopButton$2$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<GlobalSubtitleRelay.LoopConfig, Continuation<? super Unit>, Object> {
        final /* synthetic */ MaterialButton $btnAbLoop;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BrowserFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BrowserFragment browserFragment, MaterialButton materialButton, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = browserFragment;
            this.$btnAbLoop = materialButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$btnAbLoop, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(GlobalSubtitleRelay.LoopConfig loopConfig, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(loopConfig, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            String formatTime;
            String formatTime2;
            int i2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    GlobalSubtitleRelay.LoopConfig config = (GlobalSubtitleRelay.LoopConfig) this.L$0;
                    if (!config.getEnabled()) {
                        i2 = this.this$0.abLoopState;
                        if (i2 == 2) {
                            this.this$0.abLoopState = 0;
                            MaterialButton materialButton = this.$btnAbLoop;
                            if (materialButton != null) {
                                materialButton.setText("[A-B] 구간 반복");
                            }
                            MaterialButton materialButton2 = this.$btnAbLoop;
                            if (materialButton2 != null) {
                                materialButton2.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#55FFFFFF")));
                            }
                            MaterialButton materialButton3 = this.$btnAbLoop;
                            if (materialButton3 != null) {
                                materialButton3.setBackgroundColor(Color.parseColor("#D91E1E1E"));
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    if (config.getEnabled()) {
                        i = this.this$0.abLoopState;
                        if (i != 2) {
                            this.this$0.abLoopState = 2;
                            MaterialButton materialButton4 = this.$btnAbLoop;
                            if (materialButton4 != null) {
                                formatTime = this.this$0.formatTime(config.getStartMs());
                                formatTime2 = this.this$0.formatTime(config.getEndMs());
                                materialButton4.setText("🔁 " + formatTime + "~" + formatTime2);
                            }
                            MaterialButton materialButton5 = this.$btnAbLoop;
                            if (materialButton5 != null) {
                                materialButton5.setStrokeColor(ColorStateList.valueOf(Color.parseColor("#4CAF50")));
                            }
                            MaterialButton materialButton6 = this.$btnAbLoop;
                            if (materialButton6 != null) {
                                materialButton6.setBackgroundColor(Color.parseColor("#E61B3A24"));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (FlowKt.collectLatest(GlobalSubtitleRelay.INSTANCE.getLoopConfig(), new AnonymousClass1(this.this$0, this.$btnAbLoop, null), this) != coroutine_suspended) {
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
