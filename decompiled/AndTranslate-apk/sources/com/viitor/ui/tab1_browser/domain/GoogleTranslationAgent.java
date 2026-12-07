package com.viitor.ui.tab1_browser.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GoogleTranslationAgent.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J2\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0086@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\rR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent;", "", "()V", "contextCache", "Ljava/util/LinkedList;", "", "fetchFullTranslation", "Lkotlin/Pair;", "origin1layer", "futureContext", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTranslation", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GoogleTranslationAgent {
    private static final String TAG = "TranslationAgent";
    private final LinkedList<String> contextCache = new LinkedList<>();

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Pair<String, String>> translationMemoryCache = new ConcurrentHashMap<>();
    private static final List<String> ENDPOINT_POOL = CollectionsKt.listOf((Object[]) new String[]{"https://translate.googleapis.com/translate_a/single", "https://translate.google.com/translate_a/single"});
    private static final List<String> CLIENT_POOL = CollectionsKt.listOf((Object[]) new String[]{"gtx", "dict-chrome-ex"});
    private static final List<String> USER_AGENTS = CollectionsKt.listOf((Object[]) new String[]{"Mozilla/5.0 (Linux; Android 14; Pixel 8 Pro) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.6312.118 Mobile Safari/537.36", "Mozilla/5.0 (Linux; Android 14; SM-S928B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.6261.119 Mobile Safari/537.36", "Mozilla/5.0 (iPhone; CPU iPhone OS 17_4_1 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/17.4.1 Mobile/15E148 Safari/604.1", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/123.0.0.0 Safari/537.36"});
    private static final List<String> ACCEPT_LANGUAGES = CollectionsKt.listOf((Object[]) new String[]{"ko-KR,ko;q=0.9,ja;q=0.8,en;q=0.7", "ja-JP,ja;q=0.9,ko-KR;q=0.8,ko;q=0.7,en;q=0.6", "ko-KR,ko;q=0.9,en-US;q=0.8,en;q=0.7", "en-US,en;q=0.9,ja;q=0.8,ko;q=0.7"});

    /* compiled from: GoogleTranslationAgent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent$Companion;", "", "()V", "ACCEPT_LANGUAGES", "", "", "CLIENT_POOL", "ENDPOINT_POOL", "TAG", "USER_AGENTS", "translationMemoryCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "generateRandomIp", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String generateRandomIp() {
            ThreadLocalRandom r = ThreadLocalRandom.current();
            return r.nextInt(20, 220) + "." + r.nextInt(1, 254) + "." + r.nextInt(1, 254) + "." + r.nextInt(1, 254);
        }
    }

    @Deprecated(message = "Use fetchFullTranslation for better Romaji/Context support", replaceWith = @ReplaceWith(expression = "fetchFullTranslation(origin1layer).first", imports = {}))
    public final Object fetchTranslation(String origin1layer, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GoogleTranslationAgent$fetchTranslation$2(origin1layer, this, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object fetchFullTranslation$default(GoogleTranslationAgent googleTranslationAgent, String str, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return googleTranslationAgent.fetchFullTranslation(str, list, continuation);
    }

    public final Object fetchFullTranslation(String origin1layer, List<String> list, Continuation<? super Pair<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GoogleTranslationAgent$fetchFullTranslation$2(origin1layer, this, list, null), continuation);
    }
}
