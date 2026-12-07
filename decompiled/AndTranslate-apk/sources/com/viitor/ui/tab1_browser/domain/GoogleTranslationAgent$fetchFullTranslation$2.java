package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GoogleTranslationAgent.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent$fetchFullTranslation$2", f = "GoogleTranslationAgent.kt", i = {0, 0, 0, 1, 1, 1}, l = {183, 190}, m = "invokeSuspend", n = {"lastException", "maxRetries", "attempt", "lastException", "maxRetries", "attempt"}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
final class GoogleTranslationAgent$fetchFullTranslation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    final /* synthetic */ List<String> $futureContext;
    final /* synthetic */ String $origin1layer;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ GoogleTranslationAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleTranslationAgent$fetchFullTranslation$2(String str, GoogleTranslationAgent googleTranslationAgent, List<String> list, Continuation<? super GoogleTranslationAgent$fetchFullTranslation$2> continuation) {
        super(2, continuation);
        this.$origin1layer = str;
        this.this$0 = googleTranslationAgent;
        this.$futureContext = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleTranslationAgent$fetchFullTranslation$2(this.$origin1layer, this.this$0, this.$futureContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
        return ((GoogleTranslationAgent$fetchFullTranslation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0532  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x04cf -> B:8:0x0530). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x051b -> B:7:0x051e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x0527 -> B:8:0x0530). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 1390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent$fetchFullTranslation$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
