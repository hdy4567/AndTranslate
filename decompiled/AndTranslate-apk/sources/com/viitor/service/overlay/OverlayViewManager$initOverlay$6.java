package com.viitor.service.overlay;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OverlayViewManager.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
final class OverlayViewManager$initOverlay$6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ OverlayViewManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OverlayViewManager$initOverlay$6(OverlayViewManager overlayViewManager) {
        super(0);
        this.this$0 = overlayViewManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final SubtitleData data;
        TextView textView;
        data = this.this$0.lastData;
        if (data != null) {
            final OverlayViewManager overlayViewManager = this.this$0;
            textView = overlayViewManager.origin1layerView;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("origin1layerView");
                textView = null;
            }
            textView.post(new Runnable() { // from class: com.viitor.service.overlay.OverlayViewManager$initOverlay$6$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OverlayViewManager$initOverlay$6.invoke$lambda$1$lambda$0(OverlayViewManager.this, data);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(OverlayViewManager this$0, SubtitleData data) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        this$0.updateSubtitles(data);
    }
}
