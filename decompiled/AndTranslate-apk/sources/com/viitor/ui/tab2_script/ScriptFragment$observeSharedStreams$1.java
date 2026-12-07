package com.viitor.ui.tab2_script;

import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import java.util.List;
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

/* compiled from: ScriptFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab2_script.ScriptFragment$observeSharedStreams$1", f = "ScriptFragment.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
final class ScriptFragment$observeSharedStreams$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ScriptFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScriptFragment$observeSharedStreams$1(ScriptFragment scriptFragment, Continuation<? super ScriptFragment$observeSharedStreams$1> continuation) {
        super(2, continuation);
        this.this$0 = scriptFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScriptFragment$observeSharedStreams$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScriptFragment$observeSharedStreams$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: ScriptFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "lines", "", "Lcom/viitor/pipeline/core/SubtitleData;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.tab2_script.ScriptFragment$observeSharedStreams$1$1", f = "ScriptFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.viitor.ui.tab2_script.ScriptFragment$observeSharedStreams$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<List<? extends SubtitleData>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ScriptFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ScriptFragment scriptFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = scriptFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(List<? extends SubtitleData> list, Continuation<? super Unit> continuation) {
            return invoke2((List<SubtitleData>) list, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(List<SubtitleData> list, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            ProgressBar progressBar;
            View view2;
            ScriptAdapter scriptAdapter;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    List<SubtitleData> list = (List) this.L$0;
                    View view3 = null;
                    ScriptAdapter scriptAdapter2 = null;
                    if (!list.isEmpty()) {
                        progressBar = this.this$0.pbLoading;
                        if (progressBar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pbLoading");
                            progressBar = null;
                        }
                        progressBar.setVisibility(8);
                        view2 = this.this$0.tvEmptyInfo;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvEmptyInfo");
                            view2 = null;
                        }
                        view2.setVisibility(8);
                        scriptAdapter = this.this$0.adapter;
                        if (scriptAdapter == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            scriptAdapter2 = scriptAdapter;
                        }
                        scriptAdapter2.submitList(list);
                        Log.d("ScriptFragment", "[V5-SYNC] SSOT Transcript Applied to UI: " + list.size() + " lines.");
                    } else {
                        view = this.this$0.tvEmptyInfo;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvEmptyInfo");
                        } else {
                            view3 = view;
                        }
                        view3.setVisibility(0);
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
                if (FlowKt.collectLatest(GlobalSubtitleRelay.INSTANCE.getTranscriptFlow(), new AnonymousClass1(this.this$0, null), this) != coroutine_suspended) {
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
