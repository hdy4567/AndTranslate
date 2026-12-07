package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YoutubeLiveSubtitleAgent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent$startBatchLoop$1", f = "YoutubeLiveSubtitleAgent.kt", i = {1, 2, 2}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF, 111, 69}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "batchToProcess", "combinedJpText"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
final class YoutubeLiveSubtitleAgent$startBatchLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ YoutubeLiveSubtitleAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeLiveSubtitleAgent$startBatchLoop$1(YoutubeLiveSubtitleAgent youtubeLiveSubtitleAgent, Continuation<? super YoutubeLiveSubtitleAgent$startBatchLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubeLiveSubtitleAgent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeLiveSubtitleAgent$startBatchLoop$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeLiveSubtitleAgent$startBatchLoop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:75|76|(1:78)|10|11|(5:14|(1:16)(1:23)|(3:18|19|20)(1:22)|21|12)|24|25|(11:28|(1:30)|31|32|(1:34)(1:47)|35|(1:37)|38|(2:45|46)(2:42|43)|44|26)|48|49|50|51|(2:85|86)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x025e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x025f, code lost:
    
        r5 = r0;
        r0 = r1;
        r1 = r9;
        r9 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0189 A[Catch: Exception -> 0x025e, TryCatch #0 {Exception -> 0x025e, blocks: (B:11:0x0152, B:12:0x0183, B:14:0x0189, B:19:0x01a4, B:25:0x01a8, B:26:0x01cb, B:28:0x01d1, B:30:0x01d9, B:31:0x01dc, B:35:0x01f4, B:38:0x01fe, B:40:0x0208, B:42:0x0214, B:44:0x021f, B:49:0x0241, B:76:0x012a), top: B:10:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d1 A[Catch: Exception -> 0x025e, TryCatch #0 {Exception -> 0x025e, blocks: (B:11:0x0152, B:12:0x0183, B:14:0x0189, B:19:0x01a4, B:25:0x01a8, B:26:0x01cb, B:28:0x01d1, B:30:0x01d9, B:31:0x01dc, B:35:0x01f4, B:38:0x01fe, B:40:0x0208, B:42:0x0214, B:44:0x021f, B:49:0x0241, B:76:0x012a), top: B:10:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ac A[Catch: all -> 0x0274, TRY_LEAVE, TryCatch #1 {all -> 0x0274, blocks: (B:62:0x00a0, B:80:0x00ac), top: B:61:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0279  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x014f -> B:10:0x0152). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x026e -> B:43:0x0061). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent$startBatchLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
