package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.ui.tab1_browser.domain.OverlayModel;
import com.viitor.ui.tab1_browser.domain.SubtitlePayload;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: GlobalSubtitleRelay.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003{|}B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010^\u001a\u00020)J\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010`\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0007J\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010c\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0007J\u001e\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010c\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0007H\u0002J\u0010\u0010e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010f\u001a\u00020\u0012J\u000e\u0010g\u001a\u00020\u000f2\u0006\u0010h\u001a\u00020\tJ\u0006\u0010i\u001a\u00020)J\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010c\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u0007J\u000e\u0010l\u001a\u00020\u001b2\u0006\u0010h\u001a\u00020\tJ\u0006\u0010m\u001a\u00020)J \u0010n\u001a\u00020)2\u0006\u0010o\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u00122\b\b\u0002\u0010q\u001a\u00020\u001bJ\u0006\u0010r\u001a\u00020)J\u0006\u0010s\u001a\u00020)J\u0014\u0010t\u001a\u00020)2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020A0\u000eJ\u0014\u0010v\u001a\u00020)2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010x\u001a\u00020)2\u0006\u0010y\u001a\u00020\u000fJ\u000e\u0010z\u001a\u00020)2\u0006\u0010y\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u0011j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010!\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R(\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R(\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\"\u00104\u001a\n\u0012\u0004\u0012\u00020)\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010:\u001a\n\u0012\u0004\u0012\u00020)\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\"\u0010=\u001a\n\u0012\u0004\u0012\u00020)\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00107\"\u0004\b?\u00109R \u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER \u0010F\u001a\b\u0012\u0004\u0012\u00020\t0GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001a\u0010Q\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010N\"\u0004\bS\u0010PR\u001d\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0$¢\u0006\b\n\u0000\u001a\u0004\bU\u0010&R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010CR$\u0010Y\u001a\u00020X2\u0006\u0010\u0014\u001a\u00020X@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006~"}, d2 = {"Lcom/viitor/pipeline/core/GlobalSubtitleRelay;", "", "()V", "EN_REGEX", "Lkotlin/text/Regex;", "JP_REGEX", "MAX_BUFFER_SIZE", "", "TAG", "", "_loopConfig", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/viitor/pipeline/core/GlobalSubtitleRelay$LoopConfig;", "_transcriptRegistry", "", "Lcom/viitor/pipeline/core/SubtitleData;", "bufferRegistry", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "value", "currentTras2LayerColor", "getCurrentTras2LayerColor", "()I", "setCurrentTras2LayerColor", "(I)V", "isPron3LayerEnabled", "", "()Z", "setPron3LayerEnabled", "(Z)V", "isScriptAutoScrollEnabled", "setScriptAutoScrollEnabled", "isVocabHighlightEnabled", "setVocabHighlightEnabled", "loopConfig", "Lkotlinx/coroutines/flow/StateFlow;", "getLoopConfig", "()Lkotlinx/coroutines/flow/StateFlow;", "onColorChanged", "Lkotlin/Function1;", "", "getOnColorChanged", "()Lkotlin/jvm/functions/Function1;", "setOnColorChanged", "(Lkotlin/jvm/functions/Function1;)V", "onLanguageChanged", "getOnLanguageChanged", "setOnLanguageChanged", "onNewData", "getOnNewData", "setOnNewData", "onRepairRequested", "Lkotlin/Function0;", "getOnRepairRequested", "()Lkotlin/jvm/functions/Function0;", "setOnRepairRequested", "(Lkotlin/jvm/functions/Function0;)V", "onTogglePlayback", "getOnTogglePlayback", "setOnTogglePlayback", "onVocabUpdated", "getOnVocabUpdated", "setOnVocabUpdated", "savedVocabList", "Lcom/viitor/data/local/VocabularyEntity;", "getSavedVocabList", "()Ljava/util/List;", "setSavedVocabList", "(Ljava/util/List;)V", "savedVocabWords", "", "getSavedVocabWords", "()Ljava/util/Set;", "setSavedVocabWords", "(Ljava/util/Set;)V", "sourceLanguage", "getSourceLanguage", "()Ljava/lang/String;", "setSourceLanguage", "(Ljava/lang/String;)V", "targetLanguage", "getTargetLanguage", "setTargetLanguage", "transcriptFlow", "getTranscriptFlow", "transcriptRegistry", "getTranscriptRegistry", "Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode;", "translationMode", "getTranslationMode", "()Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode;", "setTranslationMode", "(Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode;)V", "clearAbLoop", "findFutureTranscripts", "startTimeMs", "count", "findPastOriginals", "currentTimeMs", "findPastSubtitleData", "findTranscriptMatch", "timeMs", "findTranscriptMatchByText", "text", "flush", "getUntranslatedSegment", "targetSentenceParity", "isValidSourceText", "requestRepair", "setAbLoop", "startMs", "endMs", "shadowPause", "togglePlayback", "toggleShadowPause", "updateSavedVocab", "list", "updateTranscript", "newList", "upsertTranscriptFull", "data", "upsertTranscriptWithDedupe", "Emitter", "LoopConfig", "TranslationMode", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class GlobalSubtitleRelay {
    private static final Regex EN_REGEX;
    private static final Regex JP_REGEX;
    private static final int MAX_BUFFER_SIZE = 10;
    private static final String TAG = "GlobalSubtitleRelay";
    private static final MutableStateFlow<LoopConfig> _loopConfig;
    private static MutableStateFlow<List<SubtitleData>> _transcriptRegistry;
    private static int currentTras2LayerColor;
    private static final StateFlow<LoopConfig> loopConfig;
    private static Function1<? super Integer, Unit> onColorChanged;
    private static Function1<? super String, Unit> onLanguageChanged;
    private static Function1<? super SubtitleData, Unit> onNewData;
    private static Function0<Unit> onRepairRequested;
    private static Function0<Unit> onTogglePlayback;
    private static Function0<Unit> onVocabUpdated;
    private static String sourceLanguage;
    private static String targetLanguage;
    private static final StateFlow<List<SubtitleData>> transcriptFlow;
    private static TranslationMode translationMode;
    public static final GlobalSubtitleRelay INSTANCE = new GlobalSubtitleRelay();
    private static final LinkedHashMap<Long, SubtitleData> bufferRegistry = new LinkedHashMap<>();
    private static boolean isPron3LayerEnabled = true;
    private static boolean isScriptAutoScrollEnabled = true;
    private static boolean isVocabHighlightEnabled = true;
    private static Set<String> savedVocabWords = SetsKt.emptySet();
    private static List<VocabularyEntity> savedVocabList = CollectionsKt.emptyList();

    private GlobalSubtitleRelay() {
    }

    public final Function1<SubtitleData, Unit> getOnNewData() {
        return onNewData;
    }

    public final void setOnNewData(Function1<? super SubtitleData, Unit> function1) {
        onNewData = function1;
    }

    public final Function0<Unit> getOnRepairRequested() {
        return onRepairRequested;
    }

    public final void setOnRepairRequested(Function0<Unit> function0) {
        onRepairRequested = function0;
    }

    public final Function0<Unit> getOnTogglePlayback() {
        return onTogglePlayback;
    }

    public final void setOnTogglePlayback(Function0<Unit> function0) {
        onTogglePlayback = function0;
    }

    static {
        MutableStateFlow<LoopConfig> MutableStateFlow = StateFlowKt.MutableStateFlow(new LoopConfig(false, 0L, 0L, false, 0L, 31, null));
        _loopConfig = MutableStateFlow;
        loopConfig = MutableStateFlow;
        translationMode = TranslationMode.JA_TO_KO;
        sourceLanguage = "ja";
        targetLanguage = "ko";
        JP_REGEX = new Regex("[\u3040-ゟ゠-ヿ一-\u9fff]");
        EN_REGEX = new Regex("[a-zA-Z]");
        MutableStateFlow<List<SubtitleData>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        _transcriptRegistry = MutableStateFlow2;
        transcriptFlow = MutableStateFlow2;
        currentTras2LayerColor = -1;
    }

    public final boolean isPron3LayerEnabled() {
        return isPron3LayerEnabled;
    }

    public final void setPron3LayerEnabled(boolean z) {
        isPron3LayerEnabled = z;
    }

    public final boolean isScriptAutoScrollEnabled() {
        return isScriptAutoScrollEnabled;
    }

    public final void setScriptAutoScrollEnabled(boolean z) {
        isScriptAutoScrollEnabled = z;
    }

    public final boolean isVocabHighlightEnabled() {
        return isVocabHighlightEnabled;
    }

    public final void setVocabHighlightEnabled(boolean z) {
        isVocabHighlightEnabled = z;
    }

    public final Set<String> getSavedVocabWords() {
        return savedVocabWords;
    }

    public final void setSavedVocabWords(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        savedVocabWords = set;
    }

    public final List<VocabularyEntity> getSavedVocabList() {
        return savedVocabList;
    }

    public final void setSavedVocabList(List<VocabularyEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        savedVocabList = list;
    }

    public final Function0<Unit> getOnVocabUpdated() {
        return onVocabUpdated;
    }

    public final void setOnVocabUpdated(Function0<Unit> function0) {
        onVocabUpdated = function0;
    }

    public final void updateSavedVocab(List<VocabularyEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        savedVocabList = list;
        List<VocabularyEntity> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            VocabularyEntity it = (VocabularyEntity) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it.getWord()).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        savedVocabWords = CollectionsKt.toSet((List) destination$iv$iv2);
        Function0<Unit> function0 = onVocabUpdated;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* compiled from: GlobalSubtitleRelay.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/viitor/pipeline/core/GlobalSubtitleRelay$LoopConfig;", "", "enabled", "", "startMs", "", "endMs", "shadowPauseEnabled", "shadowPauseMs", "(ZJJZJ)V", "getEnabled", "()Z", "getEndMs", "()J", "getShadowPauseEnabled", "getShadowPauseMs", "getStartMs", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final /* data */ class LoopConfig {
        private final boolean enabled;
        private final long endMs;
        private final boolean shadowPauseEnabled;
        private final long shadowPauseMs;
        private final long startMs;

        public LoopConfig() {
            this(false, 0L, 0L, false, 0L, 31, null);
        }

        public static /* synthetic */ LoopConfig copy$default(LoopConfig loopConfig, boolean z, long j, long j2, boolean z2, long j3, int i, Object obj) {
            return loopConfig.copy((i & 1) != 0 ? loopConfig.enabled : z, (i & 2) != 0 ? loopConfig.startMs : j, (i & 4) != 0 ? loopConfig.endMs : j2, (i & 8) != 0 ? loopConfig.shadowPauseEnabled : z2, (i & 16) != 0 ? loopConfig.shadowPauseMs : j3);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* renamed from: component2, reason: from getter */
        public final long getStartMs() {
            return this.startMs;
        }

        /* renamed from: component3, reason: from getter */
        public final long getEndMs() {
            return this.endMs;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getShadowPauseEnabled() {
            return this.shadowPauseEnabled;
        }

        /* renamed from: component5, reason: from getter */
        public final long getShadowPauseMs() {
            return this.shadowPauseMs;
        }

        public final LoopConfig copy(boolean enabled, long startMs, long endMs, boolean shadowPauseEnabled, long shadowPauseMs) {
            return new LoopConfig(enabled, startMs, endMs, shadowPauseEnabled, shadowPauseMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoopConfig)) {
                return false;
            }
            LoopConfig loopConfig = (LoopConfig) other;
            return this.enabled == loopConfig.enabled && this.startMs == loopConfig.startMs && this.endMs == loopConfig.endMs && this.shadowPauseEnabled == loopConfig.shadowPauseEnabled && this.shadowPauseMs == loopConfig.shadowPauseMs;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.enabled) * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs)) * 31) + Boolean.hashCode(this.shadowPauseEnabled)) * 31) + Long.hashCode(this.shadowPauseMs);
        }

        public String toString() {
            return "LoopConfig(enabled=" + this.enabled + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", shadowPauseEnabled=" + this.shadowPauseEnabled + ", shadowPauseMs=" + this.shadowPauseMs + ")";
        }

        public LoopConfig(boolean enabled, long startMs, long endMs, boolean shadowPauseEnabled, long shadowPauseMs) {
            this.enabled = enabled;
            this.startMs = startMs;
            this.endMs = endMs;
            this.shadowPauseEnabled = shadowPauseEnabled;
            this.shadowPauseMs = shadowPauseMs;
        }

        public /* synthetic */ LoopConfig(boolean z, long j, long j2, boolean z2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? 0L : j, (i & 4) == 0 ? j2 : 0L, (i & 8) == 0 ? z2 : false, (i & 16) != 0 ? 1500L : j3);
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final long getEndMs() {
            return this.endMs;
        }

        public final boolean getShadowPauseEnabled() {
            return this.shadowPauseEnabled;
        }

        public final long getShadowPauseMs() {
            return this.shadowPauseMs;
        }
    }

    public final StateFlow<LoopConfig> getLoopConfig() {
        return loopConfig;
    }

    public static /* synthetic */ void setAbLoop$default(GlobalSubtitleRelay globalSubtitleRelay, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = _loopConfig.getValue().getShadowPauseEnabled();
        }
        globalSubtitleRelay.setAbLoop(j, j2, z);
    }

    public final void setAbLoop(long startMs, long endMs, boolean shadowPause) {
        long safeStart = RangesKt.coerceAtLeast(Math.min(startMs, endMs), 0L);
        long safeEnd = RangesKt.coerceAtLeast(Math.max(startMs, endMs), 1000 + safeStart);
        MutableStateFlow<LoopConfig> mutableStateFlow = _loopConfig;
        mutableStateFlow.setValue(LoopConfig.copy$default(mutableStateFlow.getValue(), true, safeStart, safeEnd, shadowPause, 0L, 16, null));
        Log.i(TAG, "[AB-LOOP] Enabled: " + safeStart + " ms -> " + safeEnd + " ms (shadowPause=" + shadowPause + ")");
    }

    public final void toggleShadowPause() {
        MutableStateFlow<LoopConfig> mutableStateFlow = _loopConfig;
        LoopConfig cur = mutableStateFlow.getValue();
        mutableStateFlow.setValue(LoopConfig.copy$default(cur, false, 0L, 0L, !cur.getShadowPauseEnabled(), 0L, 23, null));
    }

    public final void clearAbLoop() {
        MutableStateFlow<LoopConfig> mutableStateFlow = _loopConfig;
        mutableStateFlow.setValue(new LoopConfig(false, 0L, 0L, mutableStateFlow.getValue().getShadowPauseEnabled(), 0L, 23, null));
        Log.i(TAG, "[AB-LOOP] Cleared.");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GlobalSubtitleRelay.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nj\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode;", "", "sourceLang", "", "targetLang", "code", "title", "shortLabel", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getShortLabel", "getSourceLang", "getTargetLang", "getTitle", "JA_TO_KO", "EN_TO_KO", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class TranslationMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TranslationMode[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private final String code;
        private final String shortLabel;
        private final String sourceLang;
        private final String targetLang;
        private final String title;
        public static final TranslationMode JA_TO_KO = new TranslationMode("JA_TO_KO", 0, "ja", "ko", "JA_KO", "🇯🇵 일본어 ➔ 🇰🇷 한국어", "JA ➔ KO");
        public static final TranslationMode EN_TO_KO = new TranslationMode("EN_TO_KO", 1, "en", "ko", "EN_KO", "🇺🇸 영어 ➔ 🇰🇷 한국어", "EN ➔ KO");

        private static final /* synthetic */ TranslationMode[] $values() {
            return new TranslationMode[]{JA_TO_KO, EN_TO_KO};
        }

        public static EnumEntries<TranslationMode> getEntries() {
            return $ENTRIES;
        }

        public static TranslationMode valueOf(String str) {
            return (TranslationMode) Enum.valueOf(TranslationMode.class, str);
        }

        public static TranslationMode[] values() {
            return (TranslationMode[]) $VALUES.clone();
        }

        private TranslationMode(String $enum$name, int $enum$ordinal, String sourceLang, String targetLang, String code, String title, String shortLabel) {
            this.sourceLang = sourceLang;
            this.targetLang = targetLang;
            this.code = code;
            this.title = title;
            this.shortLabel = shortLabel;
        }

        public final String getSourceLang() {
            return this.sourceLang;
        }

        public final String getTargetLang() {
            return this.targetLang;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getShortLabel() {
            return this.shortLabel;
        }

        static {
            TranslationMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
            INSTANCE = new Companion(null);
        }

        /* compiled from: GlobalSubtitleRelay.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode$Companion;", "", "()V", "fromCode", "Lcom/viitor/pipeline/core/GlobalSubtitleRelay$TranslationMode;", "code", "", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final TranslationMode fromCode(String code) {
                TranslationMode it;
                Intrinsics.checkNotNullParameter(code, "code");
                TranslationMode[] values = TranslationMode.values();
                int length = values.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        it = null;
                        break;
                    }
                    it = values[i];
                    if (Intrinsics.areEqual(it.getCode(), code)) {
                        break;
                    }
                    i++;
                }
                return it == null ? TranslationMode.JA_TO_KO : it;
            }
        }
    }

    public final TranslationMode getTranslationMode() {
        return translationMode;
    }

    public final void setTranslationMode(TranslationMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        translationMode = value;
        sourceLanguage = value.getSourceLang();
        targetLanguage = value.getTargetLang();
        Function1<? super String, Unit> function1 = onLanguageChanged;
        if (function1 != null) {
            function1.invoke(value.getTargetLang());
        }
    }

    public final String getSourceLanguage() {
        return sourceLanguage;
    }

    public final void setSourceLanguage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        sourceLanguage = str;
    }

    public final String getTargetLanguage() {
        return targetLanguage;
    }

    public final void setTargetLanguage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        targetLanguage = str;
    }

    public final Function1<String, Unit> getOnLanguageChanged() {
        return onLanguageChanged;
    }

    public final void setOnLanguageChanged(Function1<? super String, Unit> function1) {
        onLanguageChanged = function1;
    }

    public final boolean isValidSourceText(String text) {
        CharSequence $this$any$iv;
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return false;
        }
        String str = sourceLanguage;
        if (!Intrinsics.areEqual(str, "ja")) {
            if (Intrinsics.areEqual(str, "en")) {
                return EN_REGEX.containsMatchIn(text);
            }
            String $this$any$iv2 = text;
            for (int i = 0; i < $this$any$iv2.length(); i++) {
                char element$iv = $this$any$iv2.charAt(i);
                if (Character.isLetter(element$iv)) {
                    return true;
                }
            }
            return false;
        }
        if (!JP_REGEX.containsMatchIn(text)) {
            String $this$any$iv3 = text;
            int i2 = 0;
            while (true) {
                if (i2 < $this$any$iv3.length()) {
                    char element$iv2 = $this$any$iv3.charAt(i2);
                    if (Character.isLetter(element$iv2)) {
                        $this$any$iv = 1;
                        break;
                    }
                    i2++;
                } else {
                    $this$any$iv = null;
                    break;
                }
            }
            if ($this$any$iv == null) {
                return false;
            }
        }
        return true;
    }

    public final StateFlow<List<SubtitleData>> getTranscriptFlow() {
        return transcriptFlow;
    }

    private final List<SubtitleData> getTranscriptRegistry() {
        return _transcriptRegistry.getValue();
    }

    public final synchronized void updateTranscript(List<SubtitleData> newList) {
        boolean isRedundant;
        Intrinsics.checkNotNullParameter(newList, "newList");
        List deduped = new ArrayList();
        List<SubtitleData> $this$sortedBy$iv = newList;
        List<SubtitleData> sortedInput = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$updateTranscript$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SubtitleData it = (SubtitleData) t;
                SubtitleData it2 = (SubtitleData) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getAnchorTimeMs()), Long.valueOf(it2.getAnchorTimeMs()));
            }
        });
        for (SubtitleData item : sortedInput) {
            String text = new Regex("\\s+").replace(StringsKt.trim((CharSequence) item.getOrigin1layer()).toString(), " ");
            if (!(text.length() == 0)) {
                int i = 0;
                while (true) {
                    if (i >= deduped.size()) {
                        isRedundant = false;
                        break;
                    }
                    String existingNorm = new Regex("\\s+").replace(StringsKt.trim((CharSequence) ((SubtitleData) deduped.get(i)).getOrigin1layer()).toString(), " ");
                    if (!StringsKt.contains$default((CharSequence) text, (CharSequence) existingNorm, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) existingNorm, (CharSequence) text, false, 2, (Object) null)) {
                        i++;
                    }
                    if (text.length() > existingNorm.length()) {
                        deduped.remove(i);
                    } else {
                        isRedundant = true;
                        break;
                    }
                }
                if (!isRedundant) {
                    deduped.add(SubtitleData.copy$default(item, null, 0L, text, null, null, 27, null));
                }
            }
        }
        List $this$sortedBy$iv2 = deduped;
        _transcriptRegistry.setValue(CollectionsKt.sortedWith($this$sortedBy$iv2, new Comparator() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$updateTranscript$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SubtitleData it = (SubtitleData) t;
                SubtitleData it2 = (SubtitleData) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getAnchorTimeMs()), Long.valueOf(it2.getAnchorTimeMs()));
            }
        }));
        Log.i(TAG, "[REGISTRY-SSOT] Global Atomic Clean completed: " + deduped.size() + " lines.");
    }

    public final synchronized void upsertTranscriptFull(SubtitleData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List currentList = CollectionsKt.toMutableList((Collection) getTranscriptRegistry());
        int index$iv = 0;
        Iterator it = currentList.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                SubtitleData it2 = (SubtitleData) item$iv;
                if (it2.getAnchorTimeMs() == data.getAnchorTimeMs()) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int index = index$iv;
        if (index != -1) {
            currentList.set(index, data);
        } else {
            currentList.add(data);
        }
        List $this$sortedBy$iv = currentList;
        _transcriptRegistry.setValue(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$upsertTranscriptFull$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SubtitleData it3 = (SubtitleData) t;
                SubtitleData it4 = (SubtitleData) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it3.getAnchorTimeMs()), Long.valueOf(it4.getAnchorTimeMs()));
            }
        }));
    }

    public final synchronized void upsertTranscriptWithDedupe(SubtitleData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List currentList = CollectionsKt.toMutableList((Collection) getTranscriptRegistry());
        String rawInput = StringsKt.trim((CharSequence) data.getOrigin1layer()).toString();
        if (rawInput.length() == 0) {
            return;
        }
        String newText = new Regex("\\s+").replace(rawInput, " ");
        int i = 0;
        while (i < currentList.size()) {
            SubtitleData existing = (SubtitleData) currentList.get(i);
            String existingNorm = new Regex("\\s+").replace(StringsKt.trim((CharSequence) existing.getOrigin1layer()).toString(), " ");
            if ((!StringsKt.contains$default((CharSequence) newText, (CharSequence) existingNorm, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) existingNorm, (CharSequence) newText, false, 2, (Object) null)) || Math.abs(data.getAnchorTimeMs() - existing.getAnchorTimeMs()) >= 500) {
                i++;
            } else if (newText.length() < existing.getOrigin1layer().length()) {
                return;
            } else {
                currentList.remove(i);
            }
        }
        currentList.add(SubtitleData.copy$default(data, null, 0L, newText, null, null, 27, null));
        List $this$sortedBy$iv = currentList;
        _transcriptRegistry.setValue(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$upsertTranscriptWithDedupe$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SubtitleData it = (SubtitleData) t;
                SubtitleData it2 = (SubtitleData) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it.getAnchorTimeMs()), Long.valueOf(it2.getAnchorTimeMs()));
            }
        }));
    }

    public final List<SubtitleData> getUntranslatedSegment(long currentTimeMs, int targetSentenceParity) {
        int safeSegmentCount = targetSentenceParity * 3;
        Iterable $this$filter$iv = getTranscriptRegistry();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SubtitleData it = (SubtitleData) element$iv$iv;
            boolean z = false;
            if (it.getAnchorTimeMs() >= currentTimeMs) {
                String tras2layer = it.getTras2layer();
                if (tras2layer == null || StringsKt.isBlank(tras2layer)) {
                    z = true;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.take((List) destination$iv$iv, safeSegmentCount);
    }

    public final synchronized void flush() {
        bufferRegistry.clear();
        _transcriptRegistry.setValue(CollectionsKt.emptyList());
        clearAbLoop();
        Function1<? super SubtitleData, Unit> function1 = onNewData;
        if (function1 != null) {
            function1.invoke(SubtitleData.INSTANCE.empty());
        }
        Log.i(TAG, "[FLUSH-SSOT] Global Subtitle State Reset.");
    }

    public final SubtitleData findTranscriptMatch(long timeMs) {
        Object obj;
        Iterator<T> it = getTranscriptRegistry().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            SubtitleData it2 = (SubtitleData) obj;
            if (Math.abs(it2.getAnchorTimeMs() - timeMs) < 1000) {
                break;
            }
        }
        return (SubtitleData) obj;
    }

    public final SubtitleData findTranscriptMatchByText(String text) {
        Object obj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (getTranscriptRegistry().isEmpty()) {
            return SubtitleData.INSTANCE.empty();
        }
        Iterator<T> it = getTranscriptRegistry().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            SubtitleData it2 = (SubtitleData) obj;
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it2.getOrigin1layer()).toString(), StringsKt.trim((CharSequence) text).toString())) {
                break;
            }
        }
        SubtitleData subtitleData = (SubtitleData) obj;
        return subtitleData == null ? SubtitleData.INSTANCE.empty() : subtitleData;
    }

    public final List<String> findFutureTranscripts(long startTimeMs, int count) {
        Iterable $this$filter$iv = getTranscriptRegistry();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            SubtitleData it = (SubtitleData) element$iv$iv;
            if (it.getAnchorTimeMs() > startTimeMs) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = CollectionsKt.take((List) destination$iv$iv, count);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubtitleData it2 = (SubtitleData) item$iv$iv;
            destination$iv$iv2.add(it2.getOrigin1layer());
        }
        return (List) destination$iv$iv2;
    }

    public final List<String> findPastOriginals(long currentTimeMs, int count) {
        Iterable $this$map$iv = findPastSubtitleData(currentTimeMs, count);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubtitleData it = (SubtitleData) item$iv$iv;
            destination$iv$iv.add(it.getOrigin1layer());
        }
        return (List) destination$iv$iv;
    }

    private final List<SubtitleData> findPastSubtitleData(long currentTimeMs, int count) {
        Iterable $this$filter$iv = getTranscriptRegistry();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            SubtitleData it2 = (SubtitleData) element$iv$iv;
            if (it2.getAnchorTimeMs() < currentTimeMs) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List fromRegistry = (List) destination$iv$iv;
        if (!fromRegistry.isEmpty()) {
            return CollectionsKt.takeLast(fromRegistry, count);
        }
        Iterable values = bufferRegistry.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterable $this$filter$iv2 = values;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            SubtitleData it3 = (SubtitleData) element$iv$iv2;
            SubtitleData it4 = it3.getAnchorTimeMs() < currentTimeMs ? 1 : null;
            if (it4 != null) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        return CollectionsKt.takeLast(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$findPastSubtitleData$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                SubtitleData it5 = (SubtitleData) t;
                SubtitleData it6 = (SubtitleData) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it5.getAnchorTimeMs()), Long.valueOf(it6.getAnchorTimeMs()));
            }
        }), count);
    }

    public final Function1<Integer, Unit> getOnColorChanged() {
        return onColorChanged;
    }

    public final void setOnColorChanged(Function1<? super Integer, Unit> function1) {
        onColorChanged = function1;
    }

    public final int getCurrentTras2LayerColor() {
        return currentTras2LayerColor;
    }

    public final void setCurrentTras2LayerColor(int value) {
        currentTras2LayerColor = value;
        Function1<? super Integer, Unit> function1 = onColorChanged;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(value));
        }
    }

    /* compiled from: GlobalSubtitleRelay.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002J\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/viitor/pipeline/core/GlobalSubtitleRelay$Emitter;", "", "()V", "_overlayState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/viitor/ui/tab1_browser/domain/OverlayModel;", "lastRelayedText", "", "lastRelayedTimeMs", "", "overlayState", "Lkotlinx/coroutines/flow/StateFlow;", "getOverlayState", "()Lkotlinx/coroutines/flow/StateFlow;", "assembleContextVOD", "Lcom/viitor/pipeline/core/SubtitleData;", "dataL1", "dataL2L3", "registry", "", "clear", "", "emit", "timeMs", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Emitter {
        public static final Emitter INSTANCE = new Emitter();
        private static final MutableStateFlow<OverlayModel> _overlayState;
        private static String lastRelayedText;
        private static long lastRelayedTimeMs;
        private static final StateFlow<OverlayModel> overlayState;

        private Emitter() {
        }

        static {
            MutableStateFlow<OverlayModel> MutableStateFlow = StateFlowKt.MutableStateFlow(OverlayModel.INSTANCE.empty());
            _overlayState = MutableStateFlow;
            overlayState = MutableStateFlow;
            lastRelayedText = "";
            lastRelayedTimeMs = -1L;
        }

        public final StateFlow<OverlayModel> getOverlayState() {
            return overlayState;
        }

        public final void emit(long timeMs, List<SubtitleData> registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            SubtitleData matchL1 = GlobalSubtitleRelay.INSTANCE.findTranscriptMatch(timeMs);
            if (matchL1 == null) {
                if (Math.abs(timeMs - lastRelayedTimeMs) > 5000) {
                    _overlayState.setValue(OverlayModel.INSTANCE.empty());
                    return;
                }
                return;
            }
            SubtitleData matchL2L3 = GlobalSubtitleRelay.INSTANCE.findTranscriptMatch(400 + timeMs);
            if (matchL2L3 == null) {
                matchL2L3 = matchL1;
            }
            SubtitleData combinedData = assembleContextVOD(matchL1, matchL2L3, registry);
            String currentL2Text = combinedData.getTras2layer();
            if (currentL2Text == null) {
                currentL2Text = "";
            }
            if (Intrinsics.areEqual(currentL2Text, lastRelayedText) && Math.abs(combinedData.getAnchorTimeMs() - lastRelayedTimeMs) < 1200) {
                return;
            }
            lastRelayedText = currentL2Text;
            lastRelayedTimeMs = combinedData.getAnchorTimeMs();
            Log.i(GlobalSubtitleRelay.TAG, "[EMISSION-GATE] Target Pulse: " + timeMs + ", Match: " + matchL1.getAnchorTimeMs() + ", L2: " + StringsKt.take(currentL2Text, 20) + "...");
            Function1<SubtitleData, Unit> onNewData = GlobalSubtitleRelay.INSTANCE.getOnNewData();
            if (onNewData != null) {
                onNewData.invoke(combinedData);
            }
            MutableStateFlow<OverlayModel> mutableStateFlow = _overlayState;
            SubtitlePayload subtitlePayload = new SubtitlePayload(combinedData.getAnchorTimeMs(), combinedData.getOrigin1layer());
            String tras2layer = combinedData.getTras2layer();
            if (tras2layer == null) {
                tras2layer = "";
            }
            String pron3layer = combinedData.getPron3layer();
            mutableStateFlow.setValue(new OverlayModel(subtitlePayload, tras2layer, pron3layer != null ? pron3layer : ""));
        }

        private final SubtitleData assembleContextVOD(SubtitleData dataL1, SubtitleData dataL2L3, List<SubtitleData> registry) {
            String finalL2;
            List<SubtitleData> $this$filter$iv = registry;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                SubtitleData it2 = (SubtitleData) element$iv$iv;
                if (it2.getAnchorTimeMs() > dataL1.getAnchorTimeMs()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List futureRegistryL1 = (List) destination$iv$iv;
            List<SubtitleData> $this$filter$iv2 = registry;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                SubtitleData it3 = (SubtitleData) element$iv$iv2;
                SubtitleData it4 = it3.getAnchorTimeMs() > dataL2L3.getAnchorTimeMs() ? 1 : null;
                if (it4 != null) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            List futureRegistryL2L3 = (List) destination$iv$iv2;
            Iterable $this$filter$iv3 = StringsKt.split$default((CharSequence) dataL1.getOrigin1layer(), new String[]{"\n"}, false, 0, 6, (Object) null);
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                String it5 = (String) element$iv$iv3;
                if (!StringsKt.isBlank(it5)) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
            }
            List currentL1 = (List) destination$iv$iv3;
            List nextL1 = assembleContextVOD$getUniqueFuture(2, dataL1, futureRegistryL1, new Function1<SubtitleData, String>() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$Emitter$assembleContextVOD$nextL1$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(SubtitleData it6) {
                    Intrinsics.checkNotNullParameter(it6, "it");
                    return it6.getOrigin1layer();
                }
            });
            String finalL1 = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) currentL1, (Iterable) nextL1), "\n", null, null, 0, null, null, 62, null);
            String tras2layer = dataL2L3.getTras2layer();
            if (tras2layer == null) {
                tras2layer = "";
            }
            Iterable $this$filter$iv4 = StringsKt.split$default((CharSequence) tras2layer, new String[]{"\n"}, false, 0, 6, (Object) null);
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv4 : $this$filter$iv4) {
                String it6 = (String) element$iv$iv4;
                if (!StringsKt.isBlank(it6)) {
                    destination$iv$iv4.add(element$iv$iv4);
                }
            }
            List currentL2 = (List) destination$iv$iv4;
            List nextL2 = assembleContextVOD$getUniqueFuture(3, dataL2L3, futureRegistryL2L3, new Function1<SubtitleData, String>() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$Emitter$assembleContextVOD$nextL2$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(SubtitleData it7) {
                    Intrinsics.checkNotNullParameter(it7, "it");
                    String tras2layer2 = it7.getTras2layer();
                    return tras2layer2 == null ? "" : tras2layer2;
                }
            });
            if (currentL2.isEmpty() && nextL2.isEmpty()) {
                finalL2 = StringsKt.isBlank(dataL1.getOrigin1layer()) ^ true ? "[번역 대기 중...]" : "";
            } else {
                finalL2 = CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.plus((Collection) currentL2, (Iterable) nextL2), 4), "\n", null, null, 0, null, null, 62, null);
            }
            String pron3layer = dataL2L3.getPron3layer();
            String currentL3 = StringsKt.trim((CharSequence) (pron3layer != null ? pron3layer : "")).toString();
            List nextL3 = assembleContextVOD$getUniqueFuture(1, dataL2L3, futureRegistryL2L3, new Function1<SubtitleData, String>() { // from class: com.viitor.pipeline.core.GlobalSubtitleRelay$Emitter$assembleContextVOD$nextL3$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(SubtitleData it7) {
                    Intrinsics.checkNotNullParameter(it7, "it");
                    String pron3layer2 = it7.getPron3layer();
                    return pron3layer2 == null ? "" : pron3layer2;
                }
            });
            Iterable $this$filter$iv5 = CollectionsKt.listOf(currentL3);
            Collection destination$iv$iv5 = new ArrayList();
            for (Object element$iv$iv5 : $this$filter$iv5) {
                String it7 = (String) element$iv$iv5;
                if (!StringsKt.isBlank(it7)) {
                    destination$iv$iv5.add(element$iv$iv5);
                }
            }
            String finalL3 = CollectionsKt.joinToString$default(CollectionsKt.plus(destination$iv$iv5, (Iterable) nextL3), " ", null, null, 0, null, null, 62, null);
            return SubtitleData.copy$default(dataL1, null, 0L, finalL1, finalL2, finalL3, 3, null);
        }

        private static final List<String> assembleContextVOD$getUniqueFuture(int count, SubtitleData startData, List<SubtitleData> list, Function1<? super SubtitleData, String> function1) {
            Function1<? super SubtitleData, String> function12 = function1;
            List uniqueList = new ArrayList();
            Set uniqueNorms = new LinkedHashSet();
            String currentText = function12.invoke(startData);
            if (currentText == null) {
                currentText = "";
            }
            String currentNorm = StringsKt.trim((CharSequence) new Regex("[^\\p{L}\\p{N}]").replace(currentText, "")).toString();
            int i = 1;
            if (!StringsKt.isBlank(currentNorm)) {
                uniqueNorms.add(currentNorm);
            }
            for (SubtitleData entry : list) {
                String rawText = function12.invoke(entry);
                if (rawText == null) {
                    rawText = "";
                }
                String[] strArr = new String[i];
                strArr[0] = "\n";
                Iterable $this$filter$iv = StringsKt.split$default((CharSequence) rawText, strArr, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (!StringsKt.isBlank(it)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List<String> segments = (List) destination$iv$iv;
                for (String s : segments) {
                    String norm = StringsKt.trim((CharSequence) new Regex("[^\\p{L}\\p{N}]").replace(s, "")).toString();
                    if ((!StringsKt.isBlank(norm)) && !uniqueNorms.contains(norm)) {
                        uniqueList.add(StringsKt.trim((CharSequence) s).toString());
                        uniqueNorms.add(norm);
                        if (uniqueList.size() >= count) {
                            return uniqueList;
                        }
                    }
                }
                function12 = function1;
                i = 1;
            }
            return uniqueList;
        }

        public final void clear() {
            _overlayState.setValue(OverlayModel.INSTANCE.empty());
            lastRelayedText = "";
            lastRelayedTimeMs = -1L;
        }
    }

    public final void togglePlayback() {
        Function0<Unit> function0 = onTogglePlayback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void requestRepair() {
        Function0<Unit> function0 = onRepairRequested;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
