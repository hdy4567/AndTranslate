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
@DebugMetadata(c = "com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent$feed$1", f = "YoutubeLiveSubtitleAgent.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class YoutubeLiveSubtitleAgent$feed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitlePayload $payload;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ YoutubeLiveSubtitleAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeLiveSubtitleAgent$feed$1(YoutubeLiveSubtitleAgent youtubeLiveSubtitleAgent, SubtitlePayload subtitlePayload, Continuation<? super YoutubeLiveSubtitleAgent$feed$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubeLiveSubtitleAgent;
        this.$payload = subtitlePayload;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeLiveSubtitleAgent$feed$1(this.this$0, this.$payload, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeLiveSubtitleAgent$feed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0080, code lost:
    
        if (r1.isActive() == false) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            switch(r1) {
                case 0: goto L24;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L11:
            r0 = r9
            r1 = 0
            java.lang.Object r2 = r0.L$2
            com.viitor.ui.tab1_browser.domain.SubtitlePayload r2 = (com.viitor.ui.tab1_browser.domain.SubtitlePayload) r2
            java.lang.Object r3 = r0.L$1
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r3 = (com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent) r3
            r4 = 0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4a
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            r1 = r9
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r2 = r1.this$0
            kotlinx.coroutines.sync.Mutex r5 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getBufferMutex$p(r2)
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r3 = r1.this$0
            com.viitor.ui.tab1_browser.domain.SubtitlePayload r2 = r1.$payload
            r4 = 0
            r6 = 0
            r7 = r1
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r1.L$0 = r5
            r1.L$1 = r3
            r1.L$2 = r2
            r8 = 1
            r1.label = r8
            java.lang.Object r7 = r5.lock(r4, r7)
            if (r7 != r0) goto L48
            return r0
        L48:
            r0 = r1
            r1 = r6
        L4a:
            r6 = 0
            java.util.List r7 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getSubtitleBuffer$p(r3)     // Catch: java.lang.Throwable -> L8a
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L8a
            r8 = 5
            if (r7 < r8) goto L5f
            java.util.List r7 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getSubtitleBuffer$p(r3)     // Catch: java.lang.Throwable -> L8a
            r8 = 0
            r7.remove(r8)     // Catch: java.lang.Throwable -> L8a
        L5f:
            java.util.List r3 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getSubtitleBuffer$p(r3)     // Catch: java.lang.Throwable -> L8a
            r3.add(r2)     // Catch: java.lang.Throwable -> L8a
            r5.unlock(r4)
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r1 = r0.this$0
            kotlinx.coroutines.Job r1 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getBatchJob$p(r1)
            if (r1 == 0) goto L82
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r1 = r0.this$0
            kotlinx.coroutines.Job r1 = com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$getBatchJob$p(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r1 = r1.isActive()
            if (r1 != 0) goto L87
        L82:
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent r1 = r0.this$0
            com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent.access$startBatchLoop(r1)
        L87:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L8a:
            r2 = move-exception
            r5.unlock(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab1_browser.domain.YoutubeLiveSubtitleAgent$feed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
