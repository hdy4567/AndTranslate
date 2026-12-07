package com.viitor.pipeline.core;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: MorphemeAgent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/viitor/pipeline/core/MorphemeAgent;", "", "()V", "SEGMENT_REGEX", "Lkotlin/text/Regex;", "tokenize", "", "", "text", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes4.dex */
public final class MorphemeAgent {
    public static final MorphemeAgent INSTANCE = new MorphemeAgent();
    private static final Regex SEGMENT_REGEX = new Regex("(?<=[一-\u9fff])(?![ 一-\u9fff])|(?<![一-\u9fff])(?=[一-\u9fff])|(?<=[\u3040-ゟ])(?![ \u3040-ゟ])|(?<![\u3040-ゟ])(?=[\u3040-ゟ])|(?<=[゠-ヿ])(?![ ゠-ヿ])|(?<![゠-ヿ])(?=[゠-ヿ])|\\s+");

    private MorphemeAgent() {
    }

    public final List<String> tokenize(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$filter$iv = SEGMENT_REGEX.split(text, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }
}
