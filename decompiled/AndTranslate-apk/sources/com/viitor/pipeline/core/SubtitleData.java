package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SubtitleData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\u0006\u0010\u001f\u001a\u00020\u001bJ\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/viitor/pipeline/core/SubtitleData;", "", "videoId", "", "anchorTimeMs", "", "origin1layer", "tras2layer", "pron3layer", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnchorTimeMs", "()J", "getOrigin1layer", "()Ljava/lang/String;", "getPron3layer", "setPron3layer", "(Ljava/lang/String;)V", "getTras2layer", "setTras2layer", "getVideoId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "isEmpty", "toString", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final /* data */ class SubtitleData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SubtitleData";
    private final long anchorTimeMs;
    private final String origin1layer;
    private String pron3layer;
    private String tras2layer;
    private final String videoId;

    public SubtitleData() {
        this(null, 0L, null, null, null, 31, null);
    }

    public static /* synthetic */ SubtitleData copy$default(SubtitleData subtitleData, String str, long j, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subtitleData.videoId;
        }
        if ((i & 2) != 0) {
            j = subtitleData.anchorTimeMs;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            str2 = subtitleData.origin1layer;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = subtitleData.tras2layer;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            str4 = subtitleData.pron3layer;
        }
        return subtitleData.copy(str, j2, str5, str6, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOrigin1layer() {
        return this.origin1layer;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTras2layer() {
        return this.tras2layer;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPron3layer() {
        return this.pron3layer;
    }

    public final SubtitleData copy(String videoId, long anchorTimeMs, String origin1layer, String tras2layer, String pron3layer) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(origin1layer, "origin1layer");
        return new SubtitleData(videoId, anchorTimeMs, origin1layer, tras2layer, pron3layer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleData)) {
            return false;
        }
        SubtitleData subtitleData = (SubtitleData) other;
        return Intrinsics.areEqual(this.videoId, subtitleData.videoId) && this.anchorTimeMs == subtitleData.anchorTimeMs && Intrinsics.areEqual(this.origin1layer, subtitleData.origin1layer) && Intrinsics.areEqual(this.tras2layer, subtitleData.tras2layer) && Intrinsics.areEqual(this.pron3layer, subtitleData.pron3layer);
    }

    public int hashCode() {
        int hashCode = ((((this.videoId.hashCode() * 31) + Long.hashCode(this.anchorTimeMs)) * 31) + this.origin1layer.hashCode()) * 31;
        String str = this.tras2layer;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pron3layer;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SubtitleData(videoId=" + this.videoId + ", anchorTimeMs=" + this.anchorTimeMs + ", origin1layer=" + this.origin1layer + ", tras2layer=" + this.tras2layer + ", pron3layer=" + this.pron3layer + ")";
    }

    public SubtitleData(String videoId, long anchorTimeMs, String origin1layer, String tras2layer, String pron3layer) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(origin1layer, "origin1layer");
        this.videoId = videoId;
        this.anchorTimeMs = anchorTimeMs;
        this.origin1layer = origin1layer;
        this.tras2layer = tras2layer;
        this.pron3layer = pron3layer;
    }

    public /* synthetic */ SubtitleData(String str, long j, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "UNKNOWN" : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    public final String getOrigin1layer() {
        return this.origin1layer;
    }

    public final String getTras2layer() {
        return this.tras2layer;
    }

    public final void setTras2layer(String str) {
        this.tras2layer = str;
    }

    public final String getPron3layer() {
        return this.pron3layer;
    }

    public final void setPron3layer(String str) {
        this.pron3layer = str;
    }

    public final boolean isEmpty() {
        return StringsKt.isBlank(this.origin1layer) && this.anchorTimeMs == 0;
    }

    /* compiled from: SubtitleData.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/viitor/pipeline/core/SubtitleData$Companion;", "", "()V", "TAG", "", "empty", "Lcom/viitor/pipeline/core/SubtitleData;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SubtitleData empty() {
            Log.w(SubtitleData.TAG, "[DATA-VACUUM] Empty SubtitleData generated. Check matching logic if this is unexpected.");
            return new SubtitleData("UNKNOWN", 0L, "", "", "");
        }
    }
}
