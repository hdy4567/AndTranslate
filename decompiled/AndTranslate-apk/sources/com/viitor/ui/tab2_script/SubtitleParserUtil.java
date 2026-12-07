package com.viitor.ui.tab2_script;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SubtitleParserUtil.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/viitor/ui/tab2_script/SubtitleParserUtil;", "", "()V", "parseJson3Content", "", "Lcom/viitor/pipeline/core/SubtitleData;", "jsonStr", "", "parseTimedTextFormat", "timedTextUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public final class SubtitleParserUtil {
    public static final SubtitleParserUtil INSTANCE = new SubtitleParserUtil();

    private SubtitleParserUtil() {
    }

    public final Object parseTimedTextFormat(String timedTextUrl, Continuation<? super List<SubtitleData>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new SubtitleParserUtil$parseTimedTextFormat$2(timedTextUrl, null), continuation);
    }

    public final List<SubtitleData> parseJson3Content(String jsonStr) {
        JSONObject jsonResponse;
        JSONArray eventsArray;
        String str;
        JSONObject jsonResponse2;
        JSONArray eventsArray2;
        int i;
        String str2;
        String finalLine;
        List segments;
        Iterable $this$forEachIndexed$iv;
        JSONObject jsonResponse3;
        JSONArray eventsArray3;
        int i2;
        String str3 = "||";
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        List resultList = new ArrayList();
        try {
            jsonResponse = new JSONObject(jsonStr);
            eventsArray = jsonResponse.optJSONArray("events");
        } catch (Exception e) {
            Log.e("SubtitleParserUtil", "JSON3 Parse Error", e);
        }
        if (eventsArray == null) {
            return CollectionsKt.emptyList();
        }
        int i3 = 0;
        int length = eventsArray.length();
        while (i3 < length) {
            JSONObject eventObj = eventsArray.getJSONObject(i3);
            long startTimeMs = eventObj.optLong("tStartMs", 0L);
            JSONArray segsArray = eventObj.optJSONArray("segs");
            if (segsArray == null) {
                str = str3;
                jsonResponse2 = jsonResponse;
                eventsArray2 = eventsArray;
                i = length;
            } else {
                StringBuilder segBuilder = new StringBuilder();
                int j = 0;
                int length2 = segsArray.length();
                while (j < length2) {
                    JSONObject segObj = segsArray.getJSONObject(j);
                    String textChunk = segObj.optString("utf8", "");
                    if (Intrinsics.areEqual(textChunk, "\n")) {
                        segBuilder.append(" || ");
                        jsonResponse3 = jsonResponse;
                        eventsArray3 = eventsArray;
                        i2 = length;
                    } else {
                        Intrinsics.checkNotNull(textChunk);
                        if (!StringsKt.isBlank(textChunk)) {
                            jsonResponse3 = jsonResponse;
                            eventsArray3 = eventsArray;
                            i2 = length;
                            if (!StringsKt.contains$default((CharSequence) textChunk, (CharSequence) "♪", false, 2, (Object) null)) {
                                segBuilder.append(textChunk);
                            }
                        } else {
                            jsonResponse3 = jsonResponse;
                            eventsArray3 = eventsArray;
                            i2 = length;
                        }
                    }
                    j++;
                    jsonResponse = jsonResponse3;
                    eventsArray = eventsArray3;
                    length = i2;
                }
                jsonResponse2 = jsonResponse;
                eventsArray2 = eventsArray;
                i = length;
                String sb = segBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
                String finalLine2 = StringsKt.trim((CharSequence) sb).toString();
                if (!(!StringsKt.isBlank(finalLine2))) {
                    str = str3;
                } else {
                    List segments2 = StringsKt.contains$default((CharSequence) finalLine2, (CharSequence) str3, false, 2, (Object) null) ? StringsKt.split$default((CharSequence) finalLine2, new String[]{str3}, false, 0, 6, (Object) null) : CollectionsKt.listOf(finalLine2);
                    List $this$forEachIndexed$iv2 = segments2;
                    int index = 0;
                    for (Object item$iv : $this$forEachIndexed$iv2) {
                        int index$iv = index + 1;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String s = (String) item$iv;
                        String cleanS = StringsKt.trim((CharSequence) s).toString();
                        if (!(!StringsKt.isBlank(cleanS))) {
                            str2 = str3;
                            finalLine = finalLine2;
                            segments = segments2;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        } else {
                            str2 = str3;
                            finalLine = finalLine2;
                            segments = segments2;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            resultList.add(new SubtitleData("BULK_FETCH", startTimeMs + (index * 50), cleanS, null, null, 24, null));
                        }
                        index = index$iv;
                        str3 = str2;
                        finalLine2 = finalLine;
                        segments2 = segments;
                        $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    }
                    str = str3;
                }
            }
            i3++;
            jsonResponse = jsonResponse2;
            eventsArray = eventsArray2;
            length = i;
            str3 = str;
        }
        return resultList;
    }
}
