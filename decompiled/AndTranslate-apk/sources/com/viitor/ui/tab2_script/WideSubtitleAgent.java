package com.viitor.ui.tab2_script;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WideSubtitleAgent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/viitor/ui/tab2_script/WideSubtitleAgent;", "", "()V", "aggressiveExtract", "", "Lcom/viitor/pipeline/core/SubtitleData;", "videoId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public final class WideSubtitleAgent {
    public static final WideSubtitleAgent INSTANCE = new WideSubtitleAgent();

    private WideSubtitleAgent() {
    }

    public final Object aggressiveExtract(String videoId, Continuation<? super List<SubtitleData>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new WideSubtitleAgent$aggressiveExtract$2(videoId, null), continuation);
    }
}
