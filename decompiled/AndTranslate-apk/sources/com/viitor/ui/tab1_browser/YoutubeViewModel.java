package com.viitor.ui.tab1_browser;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent;
import com.viitor.ui.tab1_browser.domain.OverlayModel;
import com.viitor.ui.tab1_browser.domain.SubtitlePayload;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: YoutubeViewModel.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020\u001bJ\u0006\u00106\u001a\u00020!J\u000e\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u001bJ\u000e\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020\u001bJ\u000e\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u000201J\u0006\u0010=\u001a\u00020!J\u0006\u0010>\u001a\u00020!J\u001c\u0010?\u001a\u00020!2\b\b\u0002\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020\u0007H\u0002J\u000e\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0007J\u0014\u0010E\u001a\u00020!2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00120GR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000fR\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/viitor/ui/tab1_browser/YoutubeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "JP_REGEX", "Lkotlin/text/Regex;", "_currentTimeMs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "batchJob", "Lkotlinx/coroutines/Job;", "bufferMutex", "Lkotlinx/coroutines/sync/Mutex;", "currentTimeMs", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentTimeMs", "()Lkotlinx/coroutines/flow/StateFlow;", "fullTranslationCache", "", "Lcom/viitor/pipeline/core/SubtitleData;", "isEngineAlive", "", "isPron3LayerEnabled", "()Z", "setPron3LayerEnabled", "(Z)V", "lastAnchorTime", "lastOrigin1L", "", "lastProcessedVideoId", "lastRelayedText", "lastRelayedTimeMs", "onLiveFallbackListener", "Lkotlin/Function0;", "", "getOnLiveFallbackListener", "()Lkotlin/jvm/functions/Function0;", "setOnLiveFallbackListener", "(Lkotlin/jvm/functions/Function0;)V", "onVideoDetected", "Lkotlin/Function1;", "getOnVideoDetected", "()Lkotlin/jvm/functions/Function1;", "setOnVideoDetected", "(Lkotlin/jvm/functions/Function1;)V", "overlayState", "Lcom/viitor/ui/tab1_browser/domain/OverlayModel;", "getOverlayState", "subtitleBuffer", "", "Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;", "translationAgent", "Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent;", "onFullTranscriptCaptured", "data", "onRequestLiveFallback", "onSubtitleCaptured", "text", "onVideoChanged", "videoId", "processExtractedSubtitle", "payload", "reviveEngine", "shutdownEngine", "startBatchLoop", "targetSentenceParity", "", "targetApiCycleMs", "updateCurrentTime", "timeMs", "updateManualTranscript", "list", "", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class YoutubeViewModel extends ViewModel {
    private final Regex JP_REGEX;
    private final MutableStateFlow<Long> _currentTimeMs;
    private Job batchJob;
    private final Mutex bufferMutex;
    private final StateFlow<Long> currentTimeMs;
    private final Map<Long, SubtitleData> fullTranslationCache;
    private boolean isEngineAlive;
    private boolean isPron3LayerEnabled;
    private long lastAnchorTime;
    private String lastOrigin1L;
    private String lastProcessedVideoId;
    private String lastRelayedText;
    private long lastRelayedTimeMs;
    private Function0<Unit> onLiveFallbackListener;
    private Function1<? super String, Unit> onVideoDetected;
    private final StateFlow<OverlayModel> overlayState;
    private final List<SubtitlePayload> subtitleBuffer;
    private final GoogleTranslationAgent translationAgent;

    public YoutubeViewModel() {
        MutableStateFlow<Long> MutableStateFlow = StateFlowKt.MutableStateFlow(0L);
        this._currentTimeMs = MutableStateFlow;
        this.currentTimeMs = MutableStateFlow;
        this.overlayState = GlobalSubtitleRelay.Emitter.INSTANCE.getOverlayState();
        this.translationAgent = new GoogleTranslationAgent();
        this.JP_REGEX = new Regex("[\u3040-ゟ゠-ヿ一-\u9fff]");
        this.isEngineAlive = true;
        this.subtitleBuffer = new ArrayList();
        this.bufferMutex = MutexKt.Mutex$default(false, 1, null);
        this.lastOrigin1L = "";
        this.fullTranslationCache = new LinkedHashMap();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        this.lastRelayedText = "";
        this.lastRelayedTimeMs = -1L;
    }

    public final StateFlow<Long> getCurrentTimeMs() {
        return this.currentTimeMs;
    }

    public final StateFlow<OverlayModel> getOverlayState() {
        return this.overlayState;
    }

    /* renamed from: isPron3LayerEnabled, reason: from getter */
    public final boolean getIsPron3LayerEnabled() {
        return this.isPron3LayerEnabled;
    }

    public final void setPron3LayerEnabled(boolean z) {
        this.isPron3LayerEnabled = z;
    }

    public final Function1<String, Unit> getOnVideoDetected() {
        return this.onVideoDetected;
    }

    public final void setOnVideoDetected(Function1<? super String, Unit> function1) {
        this.onVideoDetected = function1;
    }

    public final Function0<Unit> getOnLiveFallbackListener() {
        return this.onLiveFallbackListener;
    }

    public final void setOnLiveFallbackListener(Function0<Unit> function0) {
        this.onLiveFallbackListener = function0;
    }

    /* compiled from: YoutubeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$1", f = "YoutubeViewModel.kt", i = {}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.viitor.ui.tab1_browser.YoutubeViewModel$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return YoutubeViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.combine(YoutubeViewModel.this._currentTimeMs, GlobalSubtitleRelay.INSTANCE.getTranscriptFlow(), new C00111(null)).collect(new FlowCollector() { // from class: com.viitor.ui.tab1_browser.YoutubeViewModel.1.2
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Unit) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Unit it, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    }, this) != coroutine_suspended) {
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

        /* compiled from: YoutubeViewModel.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u008a@"}, d2 = {"<anonymous>", "", "time", "", "registry", "", "Lcom/viitor/pipeline/core/SubtitleData;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.viitor.ui.tab1_browser.YoutubeViewModel$1$1", f = "YoutubeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.viitor.ui.tab1_browser.YoutubeViewModel$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00111 extends SuspendLambda implements Function3<Long, List<? extends SubtitleData>, Continuation<? super Unit>, Object> {
            /* synthetic */ long J$0;
            /* synthetic */ Object L$0;
            int label;

            C00111(Continuation<? super C00111> continuation) {
                super(3, continuation);
            }

            public final Object invoke(long j, List<SubtitleData> list, Continuation<? super Unit> continuation) {
                C00111 c00111 = new C00111(continuation);
                c00111.J$0 = j;
                c00111.L$0 = list;
                return c00111.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Long l, List<? extends SubtitleData> list, Continuation<? super Unit> continuation) {
                return invoke(l.longValue(), (List<SubtitleData>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        long time = this.J$0;
                        List registry = (List) this.L$0;
                        GlobalSubtitleRelay.Emitter.INSTANCE.emit(time, registry);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void processExtractedSubtitle(SubtitlePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.isEngineAlive) {
            String cleanedRaw = StringsKt.trim((CharSequence) StringsKt.replace$default(payload.getOrigin1layer(), "||", " ", false, 4, (Object) null)).toString();
            if (StringsKt.contains$default((CharSequence) cleanedRaw, (CharSequence) "(자동 생성됨)", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) cleanedRaw, (CharSequence) "(auto-generated)", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) cleanedRaw, (CharSequence) "하려면을 클릭하세요", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) cleanedRaw, (CharSequence) "하려면을 클릭", false, 2, (Object) null)) {
                return;
            }
            SubtitlePayload payloadCleaned = SubtitlePayload.copy$default(payload, 0L, cleanedRaw, 1, null);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new YoutubeViewModel$processExtractedSubtitle$1(this, payloadCleaned, cleanedRaw, null), 2, null);
        }
    }

    static /* synthetic */ void startBatchLoop$default(YoutubeViewModel youtubeViewModel, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 7;
        }
        if ((i2 & 2) != 0) {
            j = 2500;
        }
        youtubeViewModel.startBatchLoop(i, j);
    }

    private final void startBatchLoop(int targetSentenceParity, long targetApiCycleMs) {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new YoutubeViewModel$startBatchLoop$1(this, targetSentenceParity, targetApiCycleMs, null), 2, null);
        this.batchJob = launch$default;
    }

    public final void updateCurrentTime(long timeMs) {
        this._currentTimeMs.setValue(Long.valueOf(timeMs));
    }

    public final void shutdownEngine() {
        this.isEngineAlive = false;
        Job job = this.batchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        GlobalSubtitleRelay.Emitter.INSTANCE.clear();
        this.lastOrigin1L = "";
    }

    public final void reviveEngine() {
        this.isEngineAlive = true;
        this.lastOrigin1L = "";
    }

    public final void updateManualTranscript(List<SubtitleData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        int i = 0;
        for (SubtitleData it : list) {
            i += it.getOrigin1layer().length();
        }
        int totalChars = i;
        if (list.size() > 50) {
            Log.i("YoutubeViewModel", "🔥 [REGISTRY-SSOT] Bulk Script Mode Active: " + list.size() + " lines, " + totalChars + " chars loaded.");
        } else {
            Log.i("YoutubeViewModel", "[REGISTRY-SSOT] Partial Transcript Received: " + list.size() + " lines.");
        }
        GlobalSubtitleRelay.INSTANCE.updateTranscript(list);
        Job job = this.batchJob;
        if (job != null) {
            Intrinsics.checkNotNull(job);
            if (job.isActive()) {
                return;
            }
        }
        startBatchLoop$default(this, 0, 0L, 3, null);
    }

    public final void onFullTranscriptCaptured(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new YoutubeViewModel$onFullTranscriptCaptured$1(data, this, null), 2, null);
    }

    public final void onSubtitleCaptured(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        Log.i("YoutubeViewModel", "🌊 [LIVE-STREAM] Ingress: " + text);
        long virtualAnchor = this.currentTimeMs.getValue().longValue();
        processExtractedSubtitle(new SubtitlePayload(virtualAnchor, text));
    }

    public final void onVideoChanged(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        if (Intrinsics.areEqual(this.lastProcessedVideoId, videoId)) {
            return;
        }
        this.lastProcessedVideoId = videoId;
        this.lastRelayedTimeMs = -1L;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new YoutubeViewModel$onVideoChanged$1(this, videoId, null), 3, null);
    }

    public final void onRequestLiveFallback() {
        Function0<Unit> function0 = this.onLiveFallbackListener;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
