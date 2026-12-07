package com.viitor.ui.tab1_browser;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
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
import kotlinx.coroutines.sync.Mutex;

/* compiled from: YoutubeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$onVideoChanged$1", f = "YoutubeViewModel.kt", i = {0}, l = {264}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
/* loaded from: classes11.dex */
final class YoutubeViewModel$onVideoChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $videoId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ YoutubeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeViewModel$onVideoChanged$1(YoutubeViewModel youtubeViewModel, String str, Continuation<? super YoutubeViewModel$onVideoChanged$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubeViewModel;
        this.$videoId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeViewModel$onVideoChanged$1(this.this$0, this.$videoId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeViewModel$onVideoChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Mutex $this$withLock_u24default$iv;
        YoutubeViewModel youtubeViewModel;
        String str;
        Object owner$iv;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withLock_u24default$iv = this.this$0.bufferMutex;
                youtubeViewModel = this.this$0;
                str = this.$videoId;
                owner$iv = null;
                this.L$0 = $this$withLock_u24default$iv;
                this.L$1 = youtubeViewModel;
                this.L$2 = str;
                this.label = 1;
                if ($this$withLock_u24default$iv.lock(null, this) != coroutine_suspended) {
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                str = (String) this.L$2;
                youtubeViewModel = (YoutubeViewModel) this.L$1;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            list = youtubeViewModel.subtitleBuffer;
            list.clear();
            youtubeViewModel.lastOrigin1L = "";
            GlobalSubtitleRelay.Emitter.INSTANCE.clear();
            GlobalSubtitleRelay.INSTANCE.flush();
            GlobalSubtitleRelay.INSTANCE.requestRepair();
            Function1<String, Unit> onVideoDetected = youtubeViewModel.getOnVideoDetected();
            if (onVideoDetected != null) {
                onVideoDetected.invoke(str);
            }
            Log.i("YoutubeViewModel", "[V5-UNIFIED-SYNC] Video Changed: " + str + ", Global Stream Reset.");
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }
}
