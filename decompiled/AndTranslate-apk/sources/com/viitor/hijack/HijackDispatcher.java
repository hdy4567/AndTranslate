package com.viitor.hijack;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: HijackDispatcher.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/viitor/hijack/HijackDispatcher;", "", "()V", "TAG", "", "engines", "", "Lcom/viitor/hijack/IHijackEngine;", "resolve", ImagesContract.URL, "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class HijackDispatcher {
    private static final String TAG = "HijackDispatcher";
    public static final HijackDispatcher INSTANCE = new HijackDispatcher();
    private static final List<IHijackEngine> engines = CollectionsKt.listOf((Object[]) new IHijackEngine[]{YoutubeHijackEngine.INSTANCE, YoutubeLiveHijackEngine.INSTANCE, YoutubeHijackEngine.INSTANCE, TwitchHijackEngine.INSTANCE});

    private HijackDispatcher() {
    }

    public final IHijackEngine resolve(String url) {
        String str = url;
        Object obj = null;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        Iterable $this$firstOrNull$iv = engines;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv = it.next();
            IHijackEngine it2 = (IHijackEngine) element$iv;
            if (it2.getUrlPattern().containsMatchIn(url)) {
                obj = element$iv;
                break;
            }
        }
        IHijackEngine matched = (IHijackEngine) obj;
        if (matched != null) {
            Log.i(TAG, "🎯 [ENGINE-MATCH] Engine Selection: " + Reflection.getOrCreateKotlinClass(matched.getClass()).getSimpleName() + " for URL: " + url);
        } else {
            Log.w(TAG, "⚠️ [ENGINE-MISS] No engine matched for URL: " + url);
        }
        return matched;
    }
}
