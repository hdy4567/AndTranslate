package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: YoutubeLiveSubtitleAgent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0015J\b\u0010\u0018\u001a\u00020\u0015H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/YoutubeLiveSubtitleAgent;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "translationAgent", "Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent;)V", "JP_REGEX", "Lkotlin/text/Regex;", "batchJob", "Lkotlinx/coroutines/Job;", "bufferMutex", "Lkotlinx/coroutines/sync/Mutex;", "isAlive", "", "lastBatchText", "", "subtitleBuffer", "", "Lcom/viitor/ui/tab1_browser/domain/SubtitlePayload;", "feed", "", "payload", "shutdown", "startBatchLoop", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class YoutubeLiveSubtitleAgent {
    private final Regex JP_REGEX;
    private Job batchJob;
    private final Mutex bufferMutex;
    private boolean isAlive;
    private String lastBatchText;
    private final CoroutineScope scope;
    private final List<SubtitlePayload> subtitleBuffer;
    private final GoogleTranslationAgent translationAgent;

    public YoutubeLiveSubtitleAgent(CoroutineScope scope, GoogleTranslationAgent translationAgent) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(translationAgent, "translationAgent");
        this.scope = scope;
        this.translationAgent = translationAgent;
        this.subtitleBuffer = new ArrayList();
        this.bufferMutex = MutexKt.Mutex$default(false, 1, null);
        this.isAlive = true;
        this.lastBatchText = "";
        this.JP_REGEX = new Regex("[\u3040-ゟ゠-ヿ一-\u9fff]");
    }

    public final void feed(SubtitlePayload payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.isAlive) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new YoutubeLiveSubtitleAgent$feed$1(this, payload, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startBatchLoop() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new YoutubeLiveSubtitleAgent$startBatchLoop$1(this, null), 2, null);
        this.batchJob = launch$default;
    }

    public final void shutdown() {
        this.isAlive = false;
        Job job = this.batchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }
}
