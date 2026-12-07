package com.viitor.ui;

import android.app.Application;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.viitor.data.local.ViitorLocalDatabase;
import com.viitor.data.local.VocabularyDao;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SharedSyncViewModel.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u000eJ\u000e\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\u0007J\u000e\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\tJ\u0006\u00100\u001a\u00020*J\u0006\u00101\u001a\u00020*J\u000e\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\u0007J\u000e\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020\u0010J\u0016\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020!2\u0006\u00108\u001a\u000209J$\u0010:\u001a\u00020*2\u0006\u0010;\u001a\u00020\t2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010=\u001a\u00020\u0007J\u0016\u0010>\u001a\u00020*2\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u0007J\u0006\u0010A\u001a\u00020*J\u000e\u0010B\u001a\u00020*2\u0006\u0010C\u001a\u00020\u0010J\u000e\u0010D\u001a\u00020*2\u0006\u0010;\u001a\u00020\tJ\u0018\u0010D\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010\t2\u0006\u00103\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\r0\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/viitor/ui/SharedSyncViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_currentPlayTimeMs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_currentVideoId", "", "_jumpCommandEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_liveScriptList", "", "Lcom/viitor/pipeline/core/SubtitleData;", "_translationColor", "", "currentPlayTimeMs", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentPlayTimeMs", "()Lkotlinx/coroutines/flow/StateFlow;", "currentVideoId", "getCurrentVideoId", "jumpCommandEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getJumpCommandEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "liveScriptList", "getLiveScriptList", "loopConfig", "Lcom/viitor/pipeline/core/GlobalSubtitleRelay$LoopConfig;", "getLoopConfig", "reviewWordsList", "Lcom/viitor/data/local/VocabularyEntity;", "getReviewWordsList", "savedWordsList", "getSavedWordsList", "translationColor", "getTranslationColor", "vocabularyDao", "Lcom/viitor/data/local/VocabularyDao;", "appendScript", "", "data", "broadcastRealtimeSync", "timeMs", "broadcastVideoId", "videoId", "clearAbLoop", "clearScript", "commandJumpToTime", "targetTimeMs", "deleteWord", "id", "recordReviewResult", "entity", "isKnown", "", "saveWord", "word", "tras2layer", "anchorTimeMs", "setAbLoop", "startMs", "endMs", "toggleShadowPause", "updateTranslationColor", TypedValues.Custom.S_COLOR, "warpToWord", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SharedSyncViewModel extends AndroidViewModel {
    private final MutableStateFlow<Long> _currentPlayTimeMs;
    private final MutableStateFlow<String> _currentVideoId;
    private final MutableSharedFlow<Long> _jumpCommandEvent;
    private final MutableStateFlow<List<SubtitleData>> _liveScriptList;
    private final MutableStateFlow<Integer> _translationColor;
    private final StateFlow<Long> currentPlayTimeMs;
    private final StateFlow<String> currentVideoId;
    private final SharedFlow<Long> jumpCommandEvent;
    private final StateFlow<List<SubtitleData>> liveScriptList;
    private final StateFlow<GlobalSubtitleRelay.LoopConfig> loopConfig;
    private final StateFlow<List<VocabularyEntity>> reviewWordsList;
    private final StateFlow<List<VocabularyEntity>> savedWordsList;
    private final StateFlow<Integer> translationColor;
    private final VocabularyDao vocabularyDao;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSyncViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        VocabularyDao vocabularyDao = ViitorLocalDatabase.INSTANCE.getDatabase(application).vocabularyDao();
        this.vocabularyDao = vocabularyDao;
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._currentVideoId = MutableStateFlow;
        this.currentVideoId = MutableStateFlow;
        MutableStateFlow<Long> MutableStateFlow2 = StateFlowKt.MutableStateFlow(0L);
        this._currentPlayTimeMs = MutableStateFlow2;
        this.currentPlayTimeMs = MutableStateFlow2;
        MutableStateFlow<List<SubtitleData>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._liveScriptList = MutableStateFlow3;
        this.liveScriptList = MutableStateFlow3;
        this.savedWordsList = FlowKt.stateIn(vocabularyDao.getAllWords(), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), CollectionsKt.emptyList());
        this.reviewWordsList = FlowKt.stateIn(vocabularyDao.getWordsForReview(), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), CollectionsKt.emptyList());
        this.loopConfig = GlobalSubtitleRelay.INSTANCE.getLoopConfig();
        MutableSharedFlow<Long> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this._jumpCommandEvent = MutableSharedFlow$default;
        this.jumpCommandEvent = MutableSharedFlow$default;
        MutableStateFlow<Integer> MutableStateFlow4 = StateFlowKt.MutableStateFlow(-1);
        this._translationColor = MutableStateFlow4;
        this.translationColor = MutableStateFlow4;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final StateFlow<String> getCurrentVideoId() {
        return this.currentVideoId;
    }

    public final StateFlow<Long> getCurrentPlayTimeMs() {
        return this.currentPlayTimeMs;
    }

    public final StateFlow<List<SubtitleData>> getLiveScriptList() {
        return this.liveScriptList;
    }

    public final StateFlow<List<VocabularyEntity>> getSavedWordsList() {
        return this.savedWordsList;
    }

    public final StateFlow<List<VocabularyEntity>> getReviewWordsList() {
        return this.reviewWordsList;
    }

    public final StateFlow<GlobalSubtitleRelay.LoopConfig> getLoopConfig() {
        return this.loopConfig;
    }

    public final SharedFlow<Long> getJumpCommandEvent() {
        return this.jumpCommandEvent;
    }

    public final StateFlow<Integer> getTranslationColor() {
        return this.translationColor;
    }

    /* compiled from: SharedSyncViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.SharedSyncViewModel$1", f = "SharedSyncViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.viitor.ui.SharedSyncViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedSyncViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: SharedSyncViewModel.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "list", "", "Lcom/viitor/data/local/VocabularyEntity;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.viitor.ui.SharedSyncViewModel$1$1", f = "SharedSyncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.viitor.ui.SharedSyncViewModel$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00101 extends SuspendLambda implements Function2<List<? extends VocabularyEntity>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00101(Continuation<? super C00101> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00101 c00101 = new C00101(continuation);
                c00101.L$0 = obj;
                return c00101;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(List<? extends VocabularyEntity> list, Continuation<? super Unit> continuation) {
                return invoke2((List<VocabularyEntity>) list, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(List<VocabularyEntity> list, Continuation<? super Unit> continuation) {
                return ((C00101) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        List list = (List) this.L$0;
                        GlobalSubtitleRelay.INSTANCE.updateSavedVocab(list);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(SharedSyncViewModel.this.getSavedWordsList(), new C00101(null), this) != coroutine_suspended) {
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void recordReviewResult(VocabularyEntity entity, boolean isKnown) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SharedSyncViewModel$recordReviewResult$1(isKnown, entity, this, null), 3, null);
    }

    public final void setAbLoop(long startMs, long endMs) {
        GlobalSubtitleRelay.setAbLoop$default(GlobalSubtitleRelay.INSTANCE, startMs, endMs, false, 4, null);
        commandJumpToTime(startMs);
    }

    public final void clearAbLoop() {
        GlobalSubtitleRelay.INSTANCE.clearAbLoop();
    }

    public final void toggleShadowPause() {
        GlobalSubtitleRelay.INSTANCE.toggleShadowPause();
    }

    public final void updateTranslationColor(int color) {
        this._translationColor.setValue(Integer.valueOf(color));
        GlobalSubtitleRelay.INSTANCE.setCurrentTras2LayerColor(color);
    }

    public final void appendScript(SubtitleData data) {
        List incomingTranslatedLines;
        List incomingLines;
        String lineText;
        List incomingLines2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (StringsKt.isBlank(data.getOrigin1layer())) {
            return;
        }
        List current = CollectionsKt.toMutableList((Collection) this._liveScriptList.getValue());
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) data.getOrigin1layer(), new String[]{"\n"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List incomingLines3 = (List) destination$iv$iv;
        String tras2layer = data.getTras2layer();
        if (tras2layer == null || (incomingTranslatedLines = StringsKt.split$default((CharSequence) tras2layer, new String[]{"\n"}, false, 0, 6, (Object) null)) == null) {
            incomingTranslatedLines = CollectionsKt.emptyList();
        }
        boolean modified = false;
        List $this$forEachIndexed$iv = incomingLines3;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String lineText2 = (String) item$iv;
            if (current.isEmpty()) {
                current.add(new SubtitleData(null, data.getAnchorTimeMs(), lineText2, (String) CollectionsKt.getOrNull(incomingTranslatedLines, index$iv), null, 1, null));
                modified = true;
                incomingLines = incomingLines3;
            } else {
                SubtitleData last = (SubtitleData) CollectionsKt.last(current);
                if (Intrinsics.areEqual(lineText2, last.getOrigin1layer())) {
                    incomingLines = incomingLines3;
                } else {
                    if (StringsKt.startsWith$default(lineText2, last.getOrigin1layer(), false, 2, (Object) null)) {
                        incomingLines = incomingLines3;
                        lineText = lineText2;
                    } else {
                        if (last.getOrigin1layer().length() > 3) {
                            incomingLines = incomingLines3;
                            incomingLines2 = null;
                            if (StringsKt.contains$default((CharSequence) lineText2, (CharSequence) last.getOrigin1layer(), false, 2, (Object) null)) {
                                lineText = lineText2;
                            }
                        } else {
                            incomingLines = incomingLines3;
                            incomingLines2 = null;
                        }
                        if (!StringsKt.startsWith$default(last.getOrigin1layer(), lineText2, false, 2, (Object) incomingLines2)) {
                            current.add(new SubtitleData(null, data.getAnchorTimeMs(), lineText2, (String) CollectionsKt.getOrNull(incomingTranslatedLines, index$iv), null, 1, null));
                            modified = true;
                        }
                    }
                    int size = current.size() - 1;
                    String str = (String) CollectionsKt.getOrNull(incomingTranslatedLines, index$iv);
                    if (str == null) {
                        str = last.getTras2layer();
                    }
                    current.set(size, SubtitleData.copy$default(last, null, 0L, lineText, str, null, 19, null));
                    modified = true;
                }
            }
            index$iv = index$iv2;
            incomingLines3 = incomingLines;
        }
        if (modified) {
            this._liveScriptList.setValue(current);
        }
    }

    public static /* synthetic */ void saveWord$default(SharedSyncViewModel sharedSyncViewModel, String str, String str2, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        sharedSyncViewModel.saveWord(str, str2, j);
    }

    public final void saveWord(String word, String tras2layer, long anchorTimeMs) {
        Intrinsics.checkNotNullParameter(word, "word");
        if (StringsKt.isBlank(word)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SharedSyncViewModel$saveWord$1(this, word, tras2layer, anchorTimeMs, null), 3, null);
    }

    public final void deleteWord(int id) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SharedSyncViewModel$deleteWord$1(this, id, null), 3, null);
    }

    public final void warpToWord(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        List parts = StringsKt.split$default((CharSequence) word, new String[]{" : "}, false, 0, 6, (Object) null);
        if (parts.size() >= 3) {
            Long longOrNull = StringsKt.toLongOrNull((String) parts.get(2));
            commandJumpToTime(longOrNull != null ? longOrNull.longValue() : 0L);
        }
    }

    public final void clearScript() {
        this._liveScriptList.setValue(CollectionsKt.emptyList());
    }

    public final void broadcastVideoId(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (!Intrinsics.areEqual(this._currentVideoId.getValue(), videoId)) {
            this._currentVideoId.setValue(videoId);
            clearScript();
            GlobalSubtitleRelay.INSTANCE.flush();
            Log.i("SharedSyncViewModel", "[URL-FLUSH] New Video Detected: " + videoId + ".");
        }
    }

    public final void broadcastRealtimeSync(long timeMs) {
        this._currentPlayTimeMs.setValue(Long.valueOf(timeMs));
    }

    public final void warpToWord(String videoId, long targetTimeMs) {
        if (videoId != null && !Intrinsics.areEqual(this._currentVideoId.getValue(), videoId)) {
            broadcastVideoId(videoId);
        }
        commandJumpToTime(targetTimeMs);
    }

    public final void commandJumpToTime(long targetTimeMs) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SharedSyncViewModel$commandJumpToTime$1(this, targetTimeMs, null), 3, null);
    }
}
