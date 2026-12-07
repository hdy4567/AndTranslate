package com.viitor.pipeline.core;

import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: JapanesePronunciationAgent.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/viitor/pipeline/core/JapanesePronunciationAgent;", "", "()V", "romajiToHangulMap", "", "", "convertRomajiToHangul", "romaji", "refineHangul", "text", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class JapanesePronunciationAgent {
    public static final JapanesePronunciationAgent INSTANCE = new JapanesePronunciationAgent();
    private static final Map<String, String> romajiToHangulMap = MapsKt.mapOf(TuplesKt.to("a", "아"), TuplesKt.to("i", "이"), TuplesKt.to("u", "우"), TuplesKt.to("e", "에"), TuplesKt.to("o", "오"), TuplesKt.to("ka", "카"), TuplesKt.to("ki", "키"), TuplesKt.to("ku", "쿠"), TuplesKt.to("ke", "케"), TuplesKt.to("ko", "코"), TuplesKt.to("sa", "사"), TuplesKt.to("shi", "시"), TuplesKt.to("si", "시"), TuplesKt.to("su", "스"), TuplesKt.to("se", "세"), TuplesKt.to("so", "소"), TuplesKt.to("ta", "타"), TuplesKt.to("chi", "치"), TuplesKt.to("ti", "티"), TuplesKt.to("tsu", "츠"), TuplesKt.to("tu", "츠"), TuplesKt.to("te", "테"), TuplesKt.to(TypedValues.TransitionType.S_TO, "토"), TuplesKt.to("na", "나"), TuplesKt.to("ni", "니"), TuplesKt.to("nu", "누"), TuplesKt.to("ne", "네"), TuplesKt.to("no", "노"), TuplesKt.to("ha", "하"), TuplesKt.to("hi", "히"), TuplesKt.to("fu", "후"), TuplesKt.to("hu", "후"), TuplesKt.to("he", "헤"), TuplesKt.to("ho", "호"), TuplesKt.to("ma", "마"), TuplesKt.to("mi", "미"), TuplesKt.to("mu", "무"), TuplesKt.to("me", "메"), TuplesKt.to("mo", "모"), TuplesKt.to("ya", "야"), TuplesKt.to("yu", "유"), TuplesKt.to("yo", "요"), TuplesKt.to("ra", "라"), TuplesKt.to("ri", "리"), TuplesKt.to("ru", "루"), TuplesKt.to("re", "레"), TuplesKt.to("ro", "로"), TuplesKt.to("wa", "와"), TuplesKt.to("wo", "오"), TuplesKt.to("n", "ㄴ"), TuplesKt.to("ga", "가"), TuplesKt.to("gi", "기"), TuplesKt.to("gu", "구"), TuplesKt.to("ge", "게"), TuplesKt.to("go", "고"), TuplesKt.to("za", "자"), TuplesKt.to("ji", "지"), TuplesKt.to("zi", "지"), TuplesKt.to("zu", "즈"), TuplesKt.to("ze", "제"), TuplesKt.to("zo", "조"), TuplesKt.to("da", "다"), TuplesKt.to("di", "디"), TuplesKt.to("du", "즈"), TuplesKt.to("de", "데"), TuplesKt.to("do", "도"), TuplesKt.to("ba", "바"), TuplesKt.to("bi", "비"), TuplesKt.to("bu", "부"), TuplesKt.to("be", "베"), TuplesKt.to("bo", "보"), TuplesKt.to("pa", "파"), TuplesKt.to("pi", "피"), TuplesKt.to("pu", "푸"), TuplesKt.to("pe", "페"), TuplesKt.to("po", "포"), TuplesKt.to("kya", "캬"), TuplesKt.to("kyu", "큐"), TuplesKt.to("kyo", "쿄"), TuplesKt.to("sha", "샤"), TuplesKt.to("shu", "슈"), TuplesKt.to("sho", "쇼"), TuplesKt.to("sya", "샤"), TuplesKt.to("syu", "슈"), TuplesKt.to("syo", "쇼"), TuplesKt.to("cha", "챠"), TuplesKt.to("chu", "츄"), TuplesKt.to("cho", "쵸"), TuplesKt.to("tya", "챠"), TuplesKt.to("tyu", "츄"), TuplesKt.to("tyo", "쵸"), TuplesKt.to("nya", "냐"), TuplesKt.to("nyu", "뉴"), TuplesKt.to("nyo", "뇨"), TuplesKt.to("hya", "햐"), TuplesKt.to("hyu", "휴"), TuplesKt.to("hyo", "효"), TuplesKt.to("mya", "먀"), TuplesKt.to("myu", "뮤"), TuplesKt.to("myo", "묘"), TuplesKt.to("rya", "랴"), TuplesKt.to("ryu", "류"), TuplesKt.to("ryo", "료"), TuplesKt.to("gya", "갸"), TuplesKt.to("gyu", "규"), TuplesKt.to("gyo", "교"), TuplesKt.to("ja", "쟈"), TuplesKt.to("ju", "쥬"), TuplesKt.to("jo", "죠"), TuplesKt.to("zya", "쟈"), TuplesKt.to("zyu", "쥬"), TuplesKt.to("zyo", "죠"), TuplesKt.to("bya", "뱌"), TuplesKt.to("byu", "뷰"), TuplesKt.to("byo", "뵤"), TuplesKt.to("pya", "퍄"), TuplesKt.to("pyu", "퓨"), TuplesKt.to("pyo", "표"), TuplesKt.to("wi", "위"), TuplesKt.to("we", "웨"), TuplesKt.to("vi", "비"), TuplesKt.to("vu", "부"), TuplesKt.to("she", "쉐"), TuplesKt.to("je", "제"), TuplesKt.to("che", "체"), TuplesKt.to("fa", "파"), TuplesKt.to("fi", "피"), TuplesKt.to("fe", "페"), TuplesKt.to("fo", "포"));

    private JapanesePronunciationAgent() {
    }

    public final String convertRomajiToHangul(String romaji) {
        Intrinsics.checkNotNullParameter(romaji, "romaji");
        if (StringsKt.isBlank(romaji)) {
            return "";
        }
        String input = romaji.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(input, "toLowerCase(...)");
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            if (i + 1 < input.length()) {
                char current = input.charAt(i);
                char next = input.charAt(i + 1);
                if (current == next && StringsKt.contains$default((CharSequence) "stkpbcjrg", current, false, 2, (Object) null)) {
                    String str = "ㄱ";
                    if (current != 'k') {
                        if (current == 'p') {
                            str = "ㅂ";
                        } else if (current != 'g') {
                            str = "ㅅ";
                        }
                    }
                    String batchim = str;
                    result.append(batchim);
                    i++;
                }
            }
            char current2 = 0;
            int len = 3;
            while (true) {
                if (len <= 0) {
                    break;
                }
                if (i + len <= input.length()) {
                    String sub = input.substring(i, i + len);
                    Intrinsics.checkNotNullExpressionValue(sub, "substring(...)");
                    Map<String, String> map = romajiToHangulMap;
                    if (map.containsKey(sub)) {
                        result.append(map.get(sub));
                        i += len;
                        current2 = 1;
                        break;
                    }
                }
                len--;
            }
            if (current2 == 0) {
                result.append(input.charAt(i));
                i++;
            }
        }
        String sb = result.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        String finalHangul = refineHangul(sb);
        Log.i("PronunciationAgent", "[LOGCAT-PROB] Romaji: '" + romaji + "' -> Hangul: '" + finalHangul + "'");
        return finalHangul;
    }

    private final String refineHangul(String text) {
        return StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(text, "ㄴ아", "나", false, 4, (Object) null), "ㄴ이", "니", false, 4, (Object) null), "ㄴ우", "누", false, 4, (Object) null), "ㄴ에", "네", false, 4, (Object) null), "ㄴ오", "노", false, 4, (Object) null), "ㅅ타", "스타", false, 4, (Object) null), "ㅅ시", "시", false, 4, (Object) null), "ㅅ스", "스", false, 4, (Object) null), "  ", " ", false, 4, (Object) null)).toString();
    }
}
