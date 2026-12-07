package com.viitor.service;

import android.os.Handler;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.service.overlay.OverlayViewManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: SubtitleCaptureService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "Lcom/viitor/pipeline/core/SubtitleData;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
final class SubtitleCaptureService$onCreate$streamListener$1 extends Lambda implements Function1<SubtitleData, Unit> {
    final /* synthetic */ SubtitleCaptureService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubtitleCaptureService$onCreate$streamListener$1(SubtitleCaptureService subtitleCaptureService) {
        super(1);
        this.this$0 = subtitleCaptureService;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SubtitleData subtitleData) {
        invoke2(subtitleData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final SubtitleData data) {
        Handler handler;
        Intrinsics.checkNotNullParameter(data, "data");
        handler = this.this$0.mainHandler;
        final SubtitleCaptureService subtitleCaptureService = this.this$0;
        handler.post(new Runnable() { // from class: com.viitor.service.SubtitleCaptureService$onCreate$streamListener$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SubtitleCaptureService$onCreate$streamListener$1.invoke$lambda$0(SubtitleData.this, subtitleCaptureService);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SubtitleData data, SubtitleCaptureService this$0) {
        OverlayViewManager overlayViewManager;
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String take = StringsKt.take(data.getOrigin1layer(), 20);
        String tras2layer = data.getTras2layer();
        Log.i("SubtitleCaptureService", "[5.RELAY] Received: origin1layer=" + take + ", tras2layer=" + (tras2layer != null ? StringsKt.take(tras2layer, 20) : null));
        overlayViewManager = this$0.overlayViewManager;
        if (overlayViewManager != null) {
            overlayViewManager.updateSubtitles(data);
        }
    }
}
