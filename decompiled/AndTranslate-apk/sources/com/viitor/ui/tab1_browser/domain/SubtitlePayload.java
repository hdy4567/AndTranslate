package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubtitlePayload.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;", "", "anchorTimeMs", "", "origin1layer", "", "(JLjava/lang/String;)V", "getAnchorTimeMs", "()J", "getOrigin1layer", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class SubtitlePayload {
    private final long anchorTimeMs;
    private final String origin1layer;

    public static /* synthetic */ SubtitlePayload copy$default(SubtitlePayload subtitlePayload, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = subtitlePayload.anchorTimeMs;
        }
        if ((i & 2) != 0) {
            str = subtitlePayload.origin1layer;
        }
        return subtitlePayload.copy(j, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrigin1layer() {
        return this.origin1layer;
    }

    public final SubtitlePayload copy(long anchorTimeMs, String origin1layer) {
        Intrinsics.checkNotNullParameter(origin1layer, "origin1layer");
        return new SubtitlePayload(anchorTimeMs, origin1layer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitlePayload)) {
            return false;
        }
        SubtitlePayload subtitlePayload = (SubtitlePayload) other;
        return this.anchorTimeMs == subtitlePayload.anchorTimeMs && Intrinsics.areEqual(this.origin1layer, subtitlePayload.origin1layer);
    }

    public int hashCode() {
        return (Long.hashCode(this.anchorTimeMs) * 31) + this.origin1layer.hashCode();
    }

    public String toString() {
        return "SubtitlePayload(anchorTimeMs=" + this.anchorTimeMs + ", origin1layer=" + this.origin1layer + ")";
    }

    public SubtitlePayload(long anchorTimeMs, String origin1layer) {
        Intrinsics.checkNotNullParameter(origin1layer, "origin1layer");
        this.anchorTimeMs = anchorTimeMs;
        this.origin1layer = origin1layer;
    }

    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    public final String getOrigin1layer() {
        return this.origin1layer;
    }
}
