package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/OverlayModel;", "", "payload", "Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;", "tras2layer", "", "pron3layer", "(Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;Ljava/lang/String;Ljava/lang/String;)V", "getPayload", "()Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;", "getPron3layer", "()Ljava/lang/String;", "getTras2layer", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class OverlayModel {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final SubtitlePayload payload;
    private final String pron3layer;
    private final String tras2layer;

    public static /* synthetic */ OverlayModel copy$default(OverlayModel overlayModel, SubtitlePayload subtitlePayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            subtitlePayload = overlayModel.payload;
        }
        if ((i & 2) != 0) {
            str = overlayModel.tras2layer;
        }
        if ((i & 4) != 0) {
            str2 = overlayModel.pron3layer;
        }
        return overlayModel.copy(subtitlePayload, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final SubtitlePayload getPayload() {
        return this.payload;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTras2layer() {
        return this.tras2layer;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPron3layer() {
        return this.pron3layer;
    }

    public final OverlayModel copy(SubtitlePayload payload, String tras2layer, String pron3layer) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(tras2layer, "tras2layer");
        Intrinsics.checkNotNullParameter(pron3layer, "pron3layer");
        return new OverlayModel(payload, tras2layer, pron3layer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayModel)) {
            return false;
        }
        OverlayModel overlayModel = (OverlayModel) other;
        return Intrinsics.areEqual(this.payload, overlayModel.payload) && Intrinsics.areEqual(this.tras2layer, overlayModel.tras2layer) && Intrinsics.areEqual(this.pron3layer, overlayModel.pron3layer);
    }

    public int hashCode() {
        return (((this.payload.hashCode() * 31) + this.tras2layer.hashCode()) * 31) + this.pron3layer.hashCode();
    }

    public String toString() {
        return "OverlayModel(payload=" + this.payload + ", tras2layer=" + this.tras2layer + ", pron3layer=" + this.pron3layer + ")";
    }

    public OverlayModel(SubtitlePayload payload, String tras2layer, String pron3layer) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(tras2layer, "tras2layer");
        Intrinsics.checkNotNullParameter(pron3layer, "pron3layer");
        this.payload = payload;
        this.tras2layer = tras2layer;
        this.pron3layer = pron3layer;
    }

    public final SubtitlePayload getPayload() {
        return this.payload;
    }

    public final String getTras2layer() {
        return this.tras2layer;
    }

    public final String getPron3layer() {
        return this.pron3layer;
    }

    /* compiled from: OverlayModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/OverlayModel$Companion;", "", "()V", "empty", "Lcom/viitor/ui/tab1_browser/domain/OverlayModel;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OverlayModel empty() {
            return new OverlayModel(new SubtitlePayload(0L, ""), "", "");
        }
    }
}
