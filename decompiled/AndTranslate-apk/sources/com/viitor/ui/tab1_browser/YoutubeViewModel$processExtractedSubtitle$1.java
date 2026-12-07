package com.viitor.ui.tab1_browser;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.ui.tab1_browser.domain.SubtitlePayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YoutubeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$processExtractedSubtitle$1", f = "YoutubeViewModel.kt", i = {0}, l = {264}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes11.dex */
final class YoutubeViewModel$processExtractedSubtitle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cleanedRaw;
    final /* synthetic */ SubtitlePayload $payloadCleaned;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ YoutubeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeViewModel$processExtractedSubtitle$1(YoutubeViewModel youtubeViewModel, SubtitlePayload subtitlePayload, String str, Continuation<? super YoutubeViewModel$processExtractedSubtitle$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubeViewModel;
        this.$payloadCleaned = subtitlePayload;
        this.$cleanedRaw = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeViewModel$processExtractedSubtitle$1(this.this$0, this.$payloadCleaned, this.$cleanedRaw, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeViewModel$processExtractedSubtitle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0112, code lost:
    
        if (r0.isActive() == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0105  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.YoutubeViewModel$processExtractedSubtitle$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
