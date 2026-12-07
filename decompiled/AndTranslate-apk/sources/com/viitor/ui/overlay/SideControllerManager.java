package com.viitor.ui.overlay;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SideControllerManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/viitor/ui/overlay/SideControllerManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isExpanded", "", "hide", "", "show", "toggleMenu", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes7.dex */
public final class SideControllerManager {
    private static final String TAG = "SideControllerManager";
    private final Context context;
    private boolean isExpanded;

    public SideControllerManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void show() {
        Log.i(TAG, "🎭 Showing Side Controller Bubble");
    }

    public final void hide() {
        Log.i(TAG, "🎭 Hiding Side Controller");
    }

    public final void toggleMenu() {
        boolean z = !this.isExpanded;
        this.isExpanded = z;
        Log.d(TAG, "Menu Expanded: " + z);
    }
}
