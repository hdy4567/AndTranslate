package com.viitor.ui.tab1_browser;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YoutubeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$startBatchLoop$1", f = "YoutubeViewModel.kt", i = {0, 0, 0, 0, 1, 1}, l = {264, 125, 169}, m = "invokeSuspend", n = {"combinedOrigin1L", "batchToProcess", "$this$withLock_u24default$iv", "cycleStartTime", "batchToProcess", "cycleStartTime"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "J$0"})
/* loaded from: classes11.dex */
final class YoutubeViewModel$startBatchLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $targetApiCycleMs;
    final /* synthetic */ int $targetSentenceParity;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ YoutubeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeViewModel$startBatchLoop$1(YoutubeViewModel youtubeViewModel, int i, long j, Continuation<? super YoutubeViewModel$startBatchLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubeViewModel;
        this.$targetSentenceParity = i;
        this.$targetApiCycleMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeViewModel$startBatchLoop$1(this.this$0, this.$targetSentenceParity, this.$targetApiCycleMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeViewModel$startBatchLoop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:40|41|42|(4:45|46|47|43)|59|60|61|62|63|64|65|(5:68|(1:70)(1:77)|(3:72|73|74)(1:76)|75|66)|78|79|(3:120|121|(6:130|131|132|(2:134|135)|136|137)(4:123|124|(3:126|127|128)|129))(1:81)|82|(18:85|86|(1:88)|89|(1:91)(1:117)|92|93|94|95|96|97|(1:99)|100|(3:102|103|(4:111|112|106|107))(1:113)|105|106|107|83)|118|119|52|(1:54)|55|(1:57)(4:58|7|8|(2:157|158)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0389, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x038a, code lost:
    
        r18 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0295 A[Catch: Exception -> 0x038d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x038d, blocks: (B:42:0x01d5, B:43:0x01fb, B:60:0x021c, B:65:0x0229, B:66:0x0248, B:79:0x026e, B:82:0x02e3, B:83:0x02ec, B:85:0x02f2, B:89:0x02fd, B:92:0x0313, B:97:0x031d, B:100:0x0336, B:102:0x033e, B:120:0x0295, B:123:0x02d5), top: B:41:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b5 A[Catch: all -> 0x03de, TryCatch #8 {all -> 0x03de, blocks: (B:16:0x00a7, B:18:0x00b5, B:19:0x00e7), top: B:15:0x00a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x024e A[Catch: Exception -> 0x0215, TRY_ENTER, TryCatch #6 {Exception -> 0x0215, blocks: (B:46:0x0201, B:68:0x024e, B:73:0x0269, B:81:0x0284, B:88:0x02fa, B:135:0x02a9, B:137:0x02af, B:127:0x02dd), top: B:45:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0284 A[Catch: Exception -> 0x0215, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0215, blocks: (B:46:0x0201, B:68:0x024e, B:73:0x0269, B:81:0x0284, B:88:0x02fa, B:135:0x02a9, B:137:0x02af, B:127:0x02dd), top: B:45:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02f2 A[Catch: Exception -> 0x038d, TRY_LEAVE, TryCatch #2 {Exception -> 0x038d, blocks: (B:42:0x01d5, B:43:0x01fb, B:60:0x021c, B:65:0x0229, B:66:0x0248, B:79:0x026e, B:82:0x02e3, B:83:0x02ec, B:85:0x02f2, B:89:0x02fd, B:92:0x0313, B:97:0x031d, B:100:0x0336, B:102:0x033e, B:120:0x0295, B:123:0x02d5), top: B:41:0x01d5 }] */
    /* JADX WARN: Type inference failed for: r7v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v28, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x03d7 -> B:7:0x03d8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.YoutubeViewModel$startBatchLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
