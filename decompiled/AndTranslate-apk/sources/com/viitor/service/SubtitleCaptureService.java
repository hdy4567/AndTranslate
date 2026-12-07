package com.viitor.service;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.PipelineEngine;
import com.viitor.pipeline.core.SmartSubtitleAgent;
import com.viitor.service.overlay.OverlayViewManager;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* compiled from: SubtitleCaptureService.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\"\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/viitor/service/SubtitleCaptureService;", "Landroid/app/Service;", "()V", "agent", "Lcom/viitor/pipeline/core/SmartSubtitleAgent;", "engine", "Lcom/viitor/pipeline/core/PipelineEngine;", "mainHandler", "Landroid/os/Handler;", "overlayViewManager", "Lcom/viitor/service/overlay/OverlayViewManager;", "serviceJob", "Lkotlinx/coroutines/CompletableJob;", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "buildNotification", "Landroid/app/Notification;", "createNotificationChannel", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes6.dex */
public final class SubtitleCaptureService extends Service {
    private static final String CHANNEL_ID = "AndTrans_Capture_Channel";
    private static final int NOTIFICATION_ID = 1010;
    private static final String TAG = "SubtitleCaptureService";
    private final SmartSubtitleAgent agent;
    private final PipelineEngine engine;
    private final Handler mainHandler;
    private OverlayViewManager overlayViewManager;
    private final CompletableJob serviceJob;
    private final CoroutineScope serviceScope;

    public SubtitleCaptureService() {
        CompletableJob Job$default;
        SmartSubtitleAgent smartSubtitleAgent = new SmartSubtitleAgent();
        this.agent = smartSubtitleAgent;
        this.engine = new PipelineEngine(smartSubtitleAgent);
        this.mainHandler = new Handler(Looper.getMainLooper());
        Job$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.serviceJob = Job$default;
        this.serviceScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(Job$default));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        startForeground(1010, buildNotification());
        OverlayViewManager $this$onCreate_u24lambda_u240 = new OverlayViewManager(this);
        $this$onCreate_u24lambda_u240.initOverlay();
        this.overlayViewManager = $this$onCreate_u24lambda_u240;
        Function1 streamListener = new SubtitleCaptureService$onCreate$streamListener$1(this);
        GlobalSubtitleRelay.INSTANCE.setOnNewData(streamListener);
        this.agent.setOnSubtitleResult(streamListener);
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new SubtitleCaptureService$onCreate$2(this, null), 3, null);
        this.engine.ignite();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String videoId;
        Log.i(TAG, "🟢 Service Start Command Received");
        if (intent != null && (videoId = intent.getStringExtra("videoId")) != null) {
            this.agent.processSource(videoId);
            return 1;
        }
        return 1;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    private final Notification buildNotification() {
        Notification build = new NotificationCompat.Builder(this, CHANNEL_ID).setContentTitle("AndTranslate Active").setContentText("Real-time subtitle hijacking and translation enabled.").setSmallIcon(R.drawable.ic_btn_speak_now).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Subtitle Capture Service", 2);
        NotificationManager manager = (NotificationManager) getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Job.DefaultImpls.cancel$default((Job) this.serviceJob, (CancellationException) null, 1, (Object) null);
        OverlayViewManager overlayViewManager = this.overlayViewManager;
        if (overlayViewManager != null) {
            overlayViewManager.destroy();
        }
        this.overlayViewManager = null;
        this.engine.shutdown();
        super.onDestroy();
    }
}
