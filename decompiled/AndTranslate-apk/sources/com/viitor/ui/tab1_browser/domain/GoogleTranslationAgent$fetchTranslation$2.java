package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GoogleTranslationAgent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent$fetchTranslation$2", f = "GoogleTranslationAgent.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class GoogleTranslationAgent$fetchTranslation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $origin1layer;
    int label;
    final /* synthetic */ GoogleTranslationAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleTranslationAgent$fetchTranslation$2(String str, GoogleTranslationAgent googleTranslationAgent, Continuation<? super GoogleTranslationAgent$fetchTranslation$2> continuation) {
        super(2, continuation);
        this.$origin1layer = str;
        this.this$0 = googleTranslationAgent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleTranslationAgent$fetchTranslation$2(this.$origin1layer, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((GoogleTranslationAgent$fetchTranslation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!StringsKt.isBlank(this.$origin1layer)) {
                    this.label = 1;
                    Object fetchFullTranslation$default = GoogleTranslationAgent.fetchFullTranslation$default(this.this$0, this.$origin1layer, null, this, 2, null);
                    if (fetchFullTranslation$default != coroutine_suspended) {
                        $result = fetchFullTranslation$default;
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                } else {
                    return "";
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Pair) $result).getFirst();
    }
}
