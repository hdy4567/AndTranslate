package com.viitor.ui.tab1_browser.bridge;

import android.webkit.JavascriptInterface;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;

/* compiled from: IYoutubeJsBridge.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH'J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H'J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H'J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H'J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH'J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H'J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0005H'¨\u0006\u0017"}, d2 = {"Lcom/viitor/ui/tab1_browser/bridge/IYoutubeJsBridge;", "", "onFullTranscriptCaptured", "", "jsonContent", "", "onFullTranscriptCapturedChunked", "chunk", "index", "", "total", "onLog", NotificationCompat.CATEGORY_MESSAGE, "onSubtitleCaptured", "text", "onSubtitleExtracted", "jsonPayload", "onSubtitleExtractedChunked", "onTimeUpdate", "timeMs", "", "onVideoDetected", "videoId", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public interface IYoutubeJsBridge {
    @JavascriptInterface
    void onFullTranscriptCaptured(String jsonContent);

    @JavascriptInterface
    void onFullTranscriptCapturedChunked(String chunk, int index, int total);

    @JavascriptInterface
    void onLog(String msg);

    @JavascriptInterface
    void onSubtitleCaptured(String text);

    @JavascriptInterface
    void onSubtitleExtracted(String jsonPayload);

    @JavascriptInterface
    void onSubtitleExtractedChunked(String chunk, int index, int total);

    @JavascriptInterface
    void onTimeUpdate(long timeMs);

    @JavascriptInterface
    void onVideoDetected(String videoId);
}
