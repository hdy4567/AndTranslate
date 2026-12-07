package com.viitor.ui.tab1_browser.bridge;

import android.util.Log;
import android.webkit.JavascriptInterface;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.viitor.ui.tab1_browser.YoutubeViewModel;
import com.viitor.ui.tab1_browser.domain.SubtitlePayload;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: YoutubeJsBridgeImpl.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0017J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000eH\u0017J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000eH\u0017J\u0010\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000eH\u0017J \u0010\u001b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0017J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000eH\u0017J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\u0006j\u0002`\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/viitor/ui/tab1_browser/bridge/YoutubeJsBridgeImpl;", "Lcom/viitor/ui/tab1_browser/bridge/IYoutubeJsBridge;", "viewModel", "Lcom/viitor/ui/tab1_browser/YoutubeViewModel;", "(Lcom/viitor/ui/tab1_browser/YoutubeViewModel;)V", "chunkBuffer", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "chunkBuffers", "", "", "handleFullTranscript", "", "data", "", "onFullTranscriptCaptured", "fullTranscript", "onFullTranscriptCapturedChunked", "chunk", "index", "total", "onLog", NotificationCompat.CATEGORY_MESSAGE, "onSubtitleCaptured", "text", "onSubtitleExtracted", "jsonPayload", "onSubtitleExtractedChunked", "onTimeUpdate", "timeMs", "", "onVideoDetected", "videoId", "processPayload", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public final class YoutubeJsBridgeImpl implements IYoutubeJsBridge {
    private final StringBuilder chunkBuffer;
    private final Map<Integer, StringBuilder> chunkBuffers;
    private final YoutubeViewModel viewModel;

    public YoutubeJsBridgeImpl(YoutubeViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.chunkBuffer = new StringBuilder();
        this.chunkBuffers = new LinkedHashMap();
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onSubtitleExtracted(String jsonPayload) {
        Intrinsics.checkNotNullParameter(jsonPayload, "jsonPayload");
        processPayload(jsonPayload);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onSubtitleExtractedChunked(String chunk, int index, int total) {
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        if (index == 0) {
            StringsKt.clear(this.chunkBuffer);
        }
        this.chunkBuffer.append(chunk);
        if (index == total - 1) {
            String sb = this.chunkBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
            processPayload(sb);
            StringsKt.clear(this.chunkBuffer);
        }
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onTimeUpdate(long timeMs) {
        this.viewModel.updateCurrentTime(timeMs);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onVideoDetected(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Log.i("YoutubeJsBridge", "[JS-BRIDGE] Video Detected: " + videoId);
        this.viewModel.onVideoChanged(videoId);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onFullTranscriptCaptured(String fullTranscript) {
        Intrinsics.checkNotNullParameter(fullTranscript, "fullTranscript");
        Log.i("YoutubeJsBridge", "[JS-NETWORK-SNIFF] Single Packet: " + StringsKt.take(fullTranscript, 50) + "...");
        handleFullTranscript(fullTranscript);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onFullTranscriptCapturedChunked(String chunk, int index, int total) {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        Map $this$getOrPut$iv = this.chunkBuffers;
        Integer valueOf = Integer.valueOf(total);
        StringBuilder sb2 = $this$getOrPut$iv.get(valueOf);
        if (sb2 == null) {
            sb = new StringBuilder();
            $this$getOrPut$iv.put(valueOf, sb);
        } else {
            sb = sb2;
        }
        StringBuilder buffer = sb;
        buffer.append(chunk);
        if (index == total - 1) {
            String fullTranscript = buffer.toString();
            Intrinsics.checkNotNullExpressionValue(fullTranscript, "toString(...)");
            Log.w("YoutubeJsBridge", "[JS-NETWORK-SNIFF] Reassembled Packet: " + fullTranscript.length() + " bytes");
            handleFullTranscript(fullTranscript);
            this.chunkBuffers.remove(Integer.valueOf(total));
        }
    }

    private final void handleFullTranscript(String data) {
        boolean isLiveQueue = StringsKt.contains$default((CharSequence) data, (CharSequence) "actions", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) data, (CharSequence) "continuation", false, 2, (Object) null);
        boolean isJson3 = StringsKt.contains$default((CharSequence) data, (CharSequence) "events", false, 2, (Object) null);
        if (isLiveQueue) {
            Log.e("YoutubeJsBridge", "🎯🎯🎯 [LIVE-RADAR-HIT] 🎯🎯🎯 Size: " + data.length() + " | Preview: " + StringsKt.take(data, 100));
        } else if (isJson3) {
            Log.i("YoutubeJsBridge", "💎 [VOD-SCRIPT-HIT] Captured JSON3 Packet. Size: " + data.length());
        } else {
            Log.d("YoutubeJsBridge", "📡 [RADAR-SIGNAL] Packet Received (Other). Size: " + data.length() + " | Preview: " + StringsKt.take(data, 50));
        }
        this.viewModel.onFullTranscriptCaptured(data);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onSubtitleCaptured(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Log.i("YoutubeJsBridge", "🔥 [STT-QUEUE-HIT] " + text);
        this.viewModel.onSubtitleCaptured(text);
    }

    @Override // com.viitor.ui.tab1_browser.bridge.IYoutubeJsBridge
    @JavascriptInterface
    public void onLog(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.d("YoutubeJsBridge", "[JS-CONSOLE] " + msg);
    }

    private final void processPayload(String jsonPayload) {
        try {
            JSONObject json = new JSONObject(jsonPayload);
            long anchorTimeMs = json.optLong("anchorTimeMs", 0L);
            String origin1layer = json.optString("origin1layer", "");
            Intrinsics.checkNotNull(origin1layer);
            if (!StringsKt.isBlank(origin1layer)) {
                Log.d("YoutubeJsBridge", "[JS-BRIDGE] Captured Subtitle Stream: " + origin1layer);
                SubtitlePayload payload = new SubtitlePayload(anchorTimeMs, origin1layer);
                this.viewModel.processExtractedSubtitle(payload);
            }
        } catch (Exception e) {
            Log.e("YoutubeJsBridge", "JSON Parse Error", e);
        }
    }
}
