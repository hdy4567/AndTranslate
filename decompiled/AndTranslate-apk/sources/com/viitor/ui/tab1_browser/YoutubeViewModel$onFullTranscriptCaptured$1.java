package com.viitor.ui.tab1_browser;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.ui.tab2_script.SubtitleParserUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: YoutubeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$onFullTranscriptCaptured$1", f = "YoutubeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class YoutubeViewModel$onFullTranscriptCaptured$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $data;
    int label;
    final /* synthetic */ YoutubeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    YoutubeViewModel$onFullTranscriptCaptured$1(String str, YoutubeViewModel youtubeViewModel, Continuation<? super YoutubeViewModel$onFullTranscriptCaptured$1> continuation) {
        super(2, continuation);
        this.$data = str;
        this.this$0 = youtubeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YoutubeViewModel$onFullTranscriptCaptured$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((YoutubeViewModel$onFullTranscriptCaptured$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (StringsKt.contains$default((CharSequence) this.$data, (CharSequence) "events", false, 2, (Object) null)) {
                    list = SubtitleParserUtil.INSTANCE.parseJson3Content(this.$data);
                } else if (StringsKt.contains$default((CharSequence) this.$data, (CharSequence) "actions", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) this.$data, (CharSequence) "continuation", false, 2, (Object) null)) {
                    Log.w("YoutubeViewModel", "🎯 [LIVE-RADAR-HIT] Capture Success! Analyzing...");
                    list = CollectionsKt.emptyList();
                } else {
                    list = CollectionsKt.emptyList();
                }
                if (!list.isEmpty()) {
                    this.this$0.updateManualTranscript(list);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
