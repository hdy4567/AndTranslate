package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PipelineEngine.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/viitor/pipeline/core/PipelineEngine;", "", "agent", "Lcom/viitor/pipeline/core/SmartSubtitleAgent;", "(Lcom/viitor/pipeline/core/SmartSubtitleAgent;)V", "isPowerSavingMode", "", "checkSyncPrecision", "targetMs", "", "currentMs", "ignite", "", "shutdown", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class PipelineEngine {
    private static final String TAG = "PipelineEngine";
    private final SmartSubtitleAgent agent;
    private boolean isPowerSavingMode;

    public PipelineEngine(SmartSubtitleAgent agent) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        this.agent = agent;
    }

    public final void ignite() {
        Log.i(TAG, "🔥 Engine Igniting: Connecting All Tabs...");
        this.agent.start();
        this.isPowerSavingMode = false;
    }

    public final void shutdown() {
        Log.w(TAG, "🛑 Engine Shutting Down: Memory Cleanup...");
        this.agent.stop();
        this.isPowerSavingMode = true;
    }

    public final boolean checkSyncPrecision(long targetMs, long currentMs) {
        return Math.abs(targetMs - currentMs) <= 500;
    }
}
