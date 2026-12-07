package com.viitor.ui.tab1_browser.memory;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Tab1MemoryManager.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/viitor/ui/tab1_browser/memory/Tab1MemoryManager;", "Lcom/viitor/ui/tab1_browser/memory/IMemoryManager;", "onDestroyCallback", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "IDLE_TIMEOUT_MS", "", "handler", "Landroid/os/Handler;", "idleStateRunnable", "Ljava/lang/Runnable;", "clearMemoryAndStopService", "resetIdleTimer", "startIdleTimer", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public final class Tab1MemoryManager implements IMemoryManager {
    private final long IDLE_TIMEOUT_MS;
    private final Handler handler;
    private final Runnable idleStateRunnable;
    private final Function0<Unit> onDestroyCallback;

    public Tab1MemoryManager(Function0<Unit> onDestroyCallback) {
        Intrinsics.checkNotNullParameter(onDestroyCallback, "onDestroyCallback");
        this.onDestroyCallback = onDestroyCallback;
        this.handler = new Handler(Looper.getMainLooper());
        this.IDLE_TIMEOUT_MS = 1800000L;
        this.idleStateRunnable = new Runnable() { // from class: com.viitor.ui.tab1_browser.memory.Tab1MemoryManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Tab1MemoryManager.idleStateRunnable$lambda$0(Tab1MemoryManager.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void idleStateRunnable$lambda$0(Tab1MemoryManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i("Tab1MemoryManager", "30遺꾧컙 ?ъ슜 ?대젰 ?놁쓬. ?먯쑀??0%瑜?鍮꾩슦湲??꾪빐 ?뚭눼 ?쒖옉.");
        this$0.clearMemoryAndStopService();
    }

    @Override // com.viitor.ui.tab1_browser.memory.IMemoryManager
    public void startIdleTimer() {
        this.handler.removeCallbacks(this.idleStateRunnable);
        this.handler.postDelayed(this.idleStateRunnable, this.IDLE_TIMEOUT_MS);
    }

    @Override // com.viitor.ui.tab1_browser.memory.IMemoryManager
    public void resetIdleTimer() {
        startIdleTimer();
    }

    @Override // com.viitor.ui.tab1_browser.memory.IMemoryManager
    public void clearMemoryAndStopService() {
        this.handler.removeCallbacks(this.idleStateRunnable);
        this.onDestroyCallback.invoke();
    }
}
