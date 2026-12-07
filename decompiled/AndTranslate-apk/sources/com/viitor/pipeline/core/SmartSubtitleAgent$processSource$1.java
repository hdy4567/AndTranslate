package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.ui.tab2_script.WideSubtitleAgent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SmartSubtitleAgent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.pipeline.core.SmartSubtitleAgent$processSource$1", f = "SmartSubtitleAgent.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class SmartSubtitleAgent$processSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $sourceId;
    int label;
    final /* synthetic */ SmartSubtitleAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartSubtitleAgent$processSource$1(String str, SmartSubtitleAgent smartSubtitleAgent, Continuation<? super SmartSubtitleAgent$processSource$1> continuation) {
        super(2, continuation);
        this.$sourceId = str;
        this.this$0 = smartSubtitleAgent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmartSubtitleAgent$processSource$1(this.$sourceId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SmartSubtitleAgent$processSource$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        SmartSubtitleAgent$processSource$1 smartSubtitleAgent$processSource$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                smartSubtitleAgent$processSource$1 = this;
                Log.d("SmartSubtitleAgent", "[STREAM] Initiating extraction for: " + smartSubtitleAgent$processSource$1.$sourceId);
                smartSubtitleAgent$processSource$1.label = 1;
                Object aggressiveExtract = WideSubtitleAgent.INSTANCE.aggressiveExtract(smartSubtitleAgent$processSource$1.$sourceId, smartSubtitleAgent$processSource$1);
                if (aggressiveExtract != coroutine_suspended) {
                    $result = aggressiveExtract;
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                smartSubtitleAgent$processSource$1 = this;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List results = (List) $result;
        if (true ^ results.isEmpty()) {
            Log.i("SmartSubtitleAgent", "[STREAM] Extraction successful, relaying to overlay.");
            String topResult = ((SubtitleData) results.get(0)).getOrigin1layer();
            SubtitleData mockData = new SubtitleData(smartSubtitleAgent$processSource$1.$sourceId, System.currentTimeMillis(), topResult, "[번역] " + topResult, "[발음] " + topResult);
            Function1<SubtitleData, Unit> onSubtitleResult = smartSubtitleAgent$processSource$1.this$0.getOnSubtitleResult();
            if (onSubtitleResult != null) {
                onSubtitleResult.invoke(mockData);
            }
        } else {
            Log.w("SmartSubtitleAgent", "[STREAM] Extraction empty.");
        }
        return Unit.INSTANCE;
    }
}
