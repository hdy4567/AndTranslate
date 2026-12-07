package com.viitor.data.local;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VocabularyEntity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J}\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014¨\u00060"}, d2 = {"Lcom/viitor/data/local/VocabularyEntity;", "", "id", "", "word", "", "tras2layer", "origin1layer", "anchorTimeMs", "", "videoId", "timestamp", "source", "nextReviewAt", "wrongCount", "reviewIntervalDays", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;JII)V", "getAnchorTimeMs", "()J", "getId", "()I", "getNextReviewAt", "getOrigin1layer", "()Ljava/lang/String;", "getReviewIntervalDays", "getSource", "getTimestamp", "getTras2layer", "getVideoId", "getWord", "getWrongCount", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public final /* data */ class VocabularyEntity {
    private final long anchorTimeMs;
    private final int id;
    private final long nextReviewAt;
    private final String origin1layer;
    private final int reviewIntervalDays;
    private final String source;
    private final long timestamp;
    private final String tras2layer;
    private final String videoId;
    private final String word;
    private final int wrongCount;

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getWrongCount() {
        return this.wrongCount;
    }

    /* renamed from: component11, reason: from getter */
    public final int getReviewIntervalDays() {
        return this.reviewIntervalDays;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTras2layer() {
        return this.tras2layer;
    }

    /* renamed from: component4, reason: from getter */
    public final String getOrigin1layer() {
        return this.origin1layer;
    }

    /* renamed from: component5, reason: from getter */
    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    /* renamed from: component6, reason: from getter */
    public final String getVideoId() {
        return this.videoId;
    }

    /* renamed from: component7, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component9, reason: from getter */
    public final long getNextReviewAt() {
        return this.nextReviewAt;
    }

    public final VocabularyEntity copy(int id, String word, String tras2layer, String origin1layer, long anchorTimeMs, String videoId, long timestamp, String source, long nextReviewAt, int wrongCount, int reviewIntervalDays) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(source, "source");
        return new VocabularyEntity(id, word, tras2layer, origin1layer, anchorTimeMs, videoId, timestamp, source, nextReviewAt, wrongCount, reviewIntervalDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VocabularyEntity)) {
            return false;
        }
        VocabularyEntity vocabularyEntity = (VocabularyEntity) other;
        return this.id == vocabularyEntity.id && Intrinsics.areEqual(this.word, vocabularyEntity.word) && Intrinsics.areEqual(this.tras2layer, vocabularyEntity.tras2layer) && Intrinsics.areEqual(this.origin1layer, vocabularyEntity.origin1layer) && this.anchorTimeMs == vocabularyEntity.anchorTimeMs && Intrinsics.areEqual(this.videoId, vocabularyEntity.videoId) && this.timestamp == vocabularyEntity.timestamp && Intrinsics.areEqual(this.source, vocabularyEntity.source) && this.nextReviewAt == vocabularyEntity.nextReviewAt && this.wrongCount == vocabularyEntity.wrongCount && this.reviewIntervalDays == vocabularyEntity.reviewIntervalDays;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31;
        String str = this.tras2layer;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.origin1layer;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.anchorTimeMs)) * 31;
        String str3 = this.videoId;
        return ((((((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp)) * 31) + this.source.hashCode()) * 31) + Long.hashCode(this.nextReviewAt)) * 31) + Integer.hashCode(this.wrongCount)) * 31) + Integer.hashCode(this.reviewIntervalDays);
    }

    public String toString() {
        return "VocabularyEntity(id=" + this.id + ", word=" + this.word + ", tras2layer=" + this.tras2layer + ", origin1layer=" + this.origin1layer + ", anchorTimeMs=" + this.anchorTimeMs + ", videoId=" + this.videoId + ", timestamp=" + this.timestamp + ", source=" + this.source + ", nextReviewAt=" + this.nextReviewAt + ", wrongCount=" + this.wrongCount + ", reviewIntervalDays=" + this.reviewIntervalDays + ")";
    }

    public VocabularyEntity(int id, String word, String tras2layer, String origin1layer, long anchorTimeMs, String videoId, long timestamp, String source, long nextReviewAt, int wrongCount, int reviewIntervalDays) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.word = word;
        this.tras2layer = tras2layer;
        this.origin1layer = origin1layer;
        this.anchorTimeMs = anchorTimeMs;
        this.videoId = videoId;
        this.timestamp = timestamp;
        this.source = source;
        this.nextReviewAt = nextReviewAt;
        this.wrongCount = wrongCount;
        this.reviewIntervalDays = reviewIntervalDays;
    }

    public /* synthetic */ VocabularyEntity(int i, String str, String str2, String str3, long j, String str4, long j2, String str5, long j3, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, str, str2, str3, (i4 & 16) != 0 ? 0L : j, (i4 & 32) != 0 ? null : str4, (i4 & 64) != 0 ? System.currentTimeMillis() : j2, (i4 & 128) != 0 ? "Tab4_Lens" : str5, (i4 & 256) != 0 ? System.currentTimeMillis() : j3, (i4 & 512) != 0 ? 0 : i2, (i4 & 1024) != 0 ? 1 : i3);
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getTras2layer() {
        return this.tras2layer;
    }

    public final String getOrigin1layer() {
        return this.origin1layer;
    }

    public final long getAnchorTimeMs() {
        return this.anchorTimeMs;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getSource() {
        return this.source;
    }

    public final long getNextReviewAt() {
        return this.nextReviewAt;
    }

    public final int getWrongCount() {
        return this.wrongCount;
    }

    public final int getReviewIntervalDays() {
        return this.reviewIntervalDays;
    }
}
