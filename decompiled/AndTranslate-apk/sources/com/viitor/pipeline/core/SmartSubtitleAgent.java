package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: SmartSubtitleAgent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/viitor/pipeline/core/SmartSubtitleAgent;", "", "()V", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "isRunning", "", "onSubtitleResult", "Lkotlin/Function1;", "Lcom/viitor/pipeline/core/SubtitleData;", "", "getOnSubtitleResult", "()Lkotlin/jvm/functions/Function1;", "setOnSubtitleResult", "(Lkotlin/jvm/functions/Function1;)V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "isActive", "processSource", "sourceId", "", "start", "stop", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class SmartSubtitleAgent {
    private static final String TAG = "SmartSubtitleAgent";
    private final CoroutineExceptionHandler exceptionHandler;
    private boolean isRunning;
    private Function1<? super SubtitleData, Unit> onSubtitleResult;
    private final CoroutineScope scope;

    public SmartSubtitleAgent() {
        SmartSubtitleAgent$special$$inlined$CoroutineExceptionHandler$1 smartSubtitleAgent$special$$inlined$CoroutineExceptionHandler$1 = new SmartSubtitleAgent$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
        this.exceptionHandler = smartSubtitleAgent$special$$inlined$CoroutineExceptionHandler$1;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(smartSubtitleAgent$special$$inlined$CoroutineExceptionHandler$1));
    }

    public final Function1<SubtitleData, Unit> getOnSubtitleResult() {
        return this.onSubtitleResult;
    }

    public final void setOnSubtitleResult(Function1<? super SubtitleData, Unit> function1) {
        this.onSubtitleResult = function1;
    }

    public final void start() {
        Log.i(TAG, "🟢 SmartSubtitleAgent Igniting...");
        this.isRunning = true;
    }

    public final void stop() {
        Log.i(TAG, "🛑 SmartSubtitleAgent Halting...");
        this.isRunning = false;
    }

    public final void processSource(String sourceId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        if (this.isRunning) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new SmartSubtitleAgent$processSource$1(sourceId, this, null), 3, null);
        }
    }

    /* renamed from: isActive, reason: from getter */
    public final boolean getIsRunning() {
        return this.isRunning;
    }
}
