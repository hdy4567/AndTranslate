package com.viitor.ui.tab2_script;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WideSubtitleAgent.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/viitor/pipeline/core/SubtitleData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab2_script.WideSubtitleAgent$aggressiveExtract$2", f = "WideSubtitleAgent.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
final class WideSubtitleAgent$aggressiveExtract$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SubtitleData>>, Object> {
    final /* synthetic */ String $videoId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WideSubtitleAgent$aggressiveExtract$2(String str, Continuation<? super WideSubtitleAgent$aggressiveExtract$2> continuation) {
        super(2, continuation);
        this.$videoId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WideSubtitleAgent$aggressiveExtract$2(this.$videoId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SubtitleData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<SubtitleData>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SubtitleData>> continuation) {
        return ((WideSubtitleAgent$aggressiveExtract$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Exception e;
        WideSubtitleAgent$aggressiveExtract$2 wideSubtitleAgent$aggressiveExtract$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    URL url = new URL("https://www.youtube.com/watch?v=" + this.$videoId);
                    URLConnection openConnection = url.openConnection();
                    Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection connection = (HttpURLConnection) openConnection;
                    connection.setRequestMethod("GET");
                    connection.setRequestProperty("User-Agent", "Mozilla/5.0");
                    connection.setConnectTimeout(8000);
                    connection.setReadTimeout(8000);
                    if (connection.getResponseCode() == 200) {
                        InputStream inputStream = connection.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            BufferedReader it = bufferedReader;
                            String htmlContent = TextStreamsKt.readText(it);
                            CloseableKt.closeFinally(bufferedReader, null);
                            Regex captionRegex = new Regex("\"captionTracks\":(\\[.*?\\])");
                            MatchResult matchResult = Regex.find$default(captionRegex, htmlContent, 0, 2, null);
                            if (matchResult != null) {
                                String tracksJson = matchResult.getGroupValues().get(1);
                                Log.d("WideSubtitleAgent", "[STREAM] Layer 2 Captured Caption Tracks Table.");
                                Regex jaTrackRegex = new Regex("\\{\"baseUrl\":\"(.*?)\".*?\"languageCode\":\"ja\"");
                                MatchResult find$default = Regex.find$default(jaTrackRegex, tracksJson, 0, 2, null);
                                if (find$default != null) {
                                    matchResult = find$default;
                                }
                                MatchResult jaMatch = matchResult;
                                String rawUrl = jaMatch.getGroupValues().get(1);
                                String cleanUrl = URLDecoder.decode(StringsKt.replace$default(rawUrl, "\\u0026", "&", false, 4, (Object) null), "UTF-8");
                                Log.i("WideSubtitleAgent", "[STREAM] Success: Japanese (ja) Track Targeted -> " + cleanUrl);
                                SubtitleParserUtil subtitleParserUtil = SubtitleParserUtil.INSTANCE;
                                Intrinsics.checkNotNull(cleanUrl);
                                this.label = 1;
                                Object parseTimedTextFormat = subtitleParserUtil.parseTimedTextFormat(cleanUrl, this);
                                if (parseTimedTextFormat == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return parseTimedTextFormat;
                            }
                            Log.w("WideSubtitleAgent", "[STREAM] Layer 2 Failed: No Caption Table Found.");
                        } finally {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    wideSubtitleAgent$aggressiveExtract$2 = this;
                    Log.e("WideSubtitleAgent", "Layer 2 Critical Failure", e);
                    return CollectionsKt.emptyList();
                }
                return CollectionsKt.emptyList();
            case 1:
                wideSubtitleAgent$aggressiveExtract$2 = this;
                try {
                    ResultKt.throwOnFailure($result);
                    return $result;
                } catch (Exception e3) {
                    e = e3;
                    Log.e("WideSubtitleAgent", "Layer 2 Critical Failure", e);
                    return CollectionsKt.emptyList();
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
