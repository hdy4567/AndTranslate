package com.viitor.ui.tab3_words;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* compiled from: WordStorage.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/viitor/ui/tab3_words/WordStorage;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "loadWords", "", "", "saveWords", "", "words", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class WordStorage {
    private final SharedPreferences prefs;

    public WordStorage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("andtrans_words_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    public final void saveWords(List<String> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        JSONArray jsonArray = new JSONArray();
        List<String> $this$forEach$iv = words;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            jsonArray.put(it);
        }
        this.prefs.edit().putString("saved_words_json", jsonArray.toString()).apply();
    }

    public final List<String> loadWords() {
        String string = this.prefs.getString("saved_words_json", "[]");
        String json = string != null ? string : "[]";
        JSONArray jsonArray = new JSONArray(json);
        List list = new ArrayList();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            String string2 = jsonArray.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            list.add(string2);
        }
        return list;
    }
}
