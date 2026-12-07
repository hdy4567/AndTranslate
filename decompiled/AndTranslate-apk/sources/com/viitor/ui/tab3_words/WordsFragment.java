package com.viitor.ui.tab3_words;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.viitor.MainActivity;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.ui.SharedSyncViewModel;
import com.viitor.util.DictActionUtil;
import com.viitor.util.ResourceBroker;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: WordsFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J&\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\u0016\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/viitor/ui/tab3_words/WordsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "sharedViewModel", "Lcom/viitor/ui/SharedSyncViewModel;", "getSharedViewModel", "()Lcom/viitor/ui/SharedSyncViewModel;", "sharedViewModel$delegate", "Lkotlin/Lazy;", "tts", "Landroid/speech/tts/TextToSpeech;", "initTts", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "showPremiumQuiz", "words", "", "Lcom/viitor/data/local/VocabularyEntity;", "speakWord", "text", "", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class WordsFragment extends Fragment {
    private RecyclerView recyclerView;

    /* renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedViewModel;
    private TextToSpeech tts;

    public WordsFragment() {
        final WordsFragment $this$activityViewModels_u24default$iv = this;
        final Function0 extrasProducer$iv = null;
        this.sharedViewModel = FragmentViewModelLazyKt.createViewModelLazy($this$activityViewModels_u24default$iv, Reflection.getOrCreateKotlinClass(SharedSyncViewModel.class), new Function0<ViewModelStore>() { // from class: com.viitor.ui.tab3_words.WordsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.viitor.ui.tab3_words.WordsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function0 = Function0.this;
                if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = $this$activityViewModels_u24default$iv.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.viitor.ui.tab3_words.WordsFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedSyncViewModel getSharedViewModel() {
        return (SharedSyncViewModel) this.sharedViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = inflater.inflate(ResourceBroker.INSTANCE.getLayoutWords(), container, false);
        View findViewById = view.findViewById(ResourceBroker.INSTANCE.getIdWordsList());
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        this.recyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        WordsAdapter adapter = new WordsAdapter(new Function1<Integer, Unit>() { // from class: com.viitor.ui.tab3_words.WordsFragment$onCreateView$adapter$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int id) {
                SharedSyncViewModel sharedViewModel;
                sharedViewModel = WordsFragment.this.getSharedViewModel();
                sharedViewModel.deleteWord(id);
            }
        }, new Function1<String, Unit>() { // from class: com.viitor.ui.tab3_words.WordsFragment$onCreateView$adapter$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String jp) {
                Intrinsics.checkNotNullParameter(jp, "jp");
                DictActionUtil dictActionUtil = DictActionUtil.INSTANCE;
                Context requireContext = WordsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                dictActionUtil.openNaverDict(requireContext, jp);
            }
        }, new Function2<String, Long, Unit>() { // from class: com.viitor.ui.tab3_words.WordsFragment$onCreateView$adapter$3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Long l) {
                invoke(str, l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(String videoId, long timeMs) {
                SharedSyncViewModel sharedViewModel;
                sharedViewModel = WordsFragment.this.getSharedViewModel();
                sharedViewModel.warpToWord(videoId, timeMs);
                FragmentActivity activity = WordsFragment.this.getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null) {
                    mainActivity.navigateToTab(0);
                }
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(adapter);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new WordsFragment$onCreateView$1(this, adapter, view, null), 3, null);
        initTts();
        View btnQuiz = view.findViewById(ResourceBroker.INSTANCE.getIdQuizBtn());
        btnQuiz.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WordsFragment.onCreateView$lambda$0(WordsFragment.this, view2);
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(WordsFragment this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List words = this$0.getSharedViewModel().getSavedWordsList().getValue();
        if (!words.isEmpty()) {
            this$0.showPremiumQuiz(words);
        } else {
            Toast.makeText(this$0.requireContext(), "저장된 단어가 없습니다. 단어를 먼저 추가해주세요!", 0).show();
        }
    }

    private final void initTts() {
        if (this.tts == null) {
            this.tts = new TextToSpeech(requireContext().getApplicationContext(), new TextToSpeech.OnInitListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda6
                @Override // android.speech.tts.TextToSpeech.OnInitListener
                public final void onInit(int i) {
                    WordsFragment.initTts$lambda$1(WordsFragment.this, i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTts$lambda$1(WordsFragment this$0, int status) {
        TextToSpeech textToSpeech;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (status != 0 || (textToSpeech = this$0.tts) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.JAPANESE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a A[LOOP:0: B:6:0x0010->B:26:0x004a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e A[EDGE_INSN: B:27:0x004e->B:28:0x004e BREAK  A[LOOP:0: B:6:0x0010->B:26:0x004a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void speakWord(java.lang.String r11) {
        /*
            r10 = this;
            r0 = r11
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto La
            return
        La:
            r0 = r11
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 0
            r2 = 0
            r3 = r2
        L10:
            int r4 = r0.length()
            if (r3 >= r4) goto L4d
            char r4 = r0.charAt(r3)
            r5 = r4
            r6 = 0
            r7 = 12352(0x3040, float:1.7309E-41)
            r8 = 12448(0x30a0, float:1.7443E-41)
            r9 = 1
            if (r7 > r5) goto L27
            if (r5 >= r8) goto L27
            r7 = r9
            goto L28
        L27:
            r7 = r2
        L28:
            if (r7 != 0) goto L46
            if (r8 > r5) goto L32
            r7 = 12544(0x3100, float:1.7578E-41)
            if (r5 >= r7) goto L32
            r7 = r9
            goto L33
        L32:
            r7 = r2
        L33:
            if (r7 != 0) goto L46
            r7 = 19968(0x4e00, float:2.7981E-41)
            if (r7 > r5) goto L40
            r7 = 40960(0xa000, float:5.7397E-41)
            if (r5 >= r7) goto L40
            r7 = r9
            goto L41
        L40:
            r7 = r2
        L41:
            if (r7 == 0) goto L44
            goto L46
        L44:
            r5 = r2
            goto L47
        L46:
            r5 = r9
        L47:
            if (r5 == 0) goto L4a
            goto L4e
        L4a:
            int r3 = r3 + 1
            goto L10
        L4d:
            r9 = r2
        L4e:
            r0 = r9
            if (r0 == 0) goto L54
            java.util.Locale r1 = java.util.Locale.JAPANESE
            goto L56
        L54:
            java.util.Locale r1 = java.util.Locale.US
        L56:
            android.speech.tts.TextToSpeech r3 = r10.tts
            if (r3 != 0) goto L5b
            goto L5e
        L5b:
            r3.setLanguage(r1)
        L5e:
            android.speech.tts.TextToSpeech r3 = r10.tts
            if (r3 == 0) goto L6b
            r4 = r11
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5 = 0
            java.lang.String r6 = "QUIZ_WORD_TTS"
            r3.speak(r4, r2, r5, r6)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab3_words.WordsFragment.speakWord(java.lang.String):void");
    }

    private final void showPremiumQuiz(List<VocabularyEntity> words) {
        View btnClear;
        final HandwritingCanvasView canvas;
        Button btnNext;
        Dialog dialog = new Dialog(requireContext(), R.style.Theme.Black.NoTitleBar.Fullscreen);
        View quizView = LayoutInflater.from(requireContext()).inflate(ResourceBroker.INSTANCE.getLayoutPremiumQuiz(), (ViewGroup) null);
        dialog.setContentView(quizView);
        final TextView tvWord = (TextView) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizWord());
        ImageView btnTts = (ImageView) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizTts());
        final TextView tvContext = (TextView) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizContext());
        final TextView tvMeaning = (TextView) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizMeaning());
        HandwritingCanvasView canvas2 = (HandwritingCanvasView) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizCanvas());
        Button btnNext2 = (Button) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizNext());
        View btnClear2 = quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizClearCanvas());
        View cardRoot = quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizRoot());
        final View layoutGrade = quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizGradeLayout());
        Button btnKnow = (Button) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizKnow());
        Button btnRetry = (Button) quizView.findViewById(ResourceBroker.INSTANCE.getIdQuizRetry());
        final long now = System.currentTimeMillis();
        final Comparator comparator = new Comparator() { // from class: com.viitor.ui.tab3_words.WordsFragment$showPremiumQuiz$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                VocabularyEntity it = (VocabularyEntity) t;
                Integer num = it.getNextReviewAt() <= now ? (Comparable) 0 : (Comparable) 1;
                VocabularyEntity it2 = (VocabularyEntity) t2;
                return ComparisonsKt.compareValues(num, it2.getNextReviewAt() <= now ? (Comparable) 0 : (Comparable) 1);
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.viitor.ui.tab3_words.WordsFragment$showPremiumQuiz$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                VocabularyEntity it = (VocabularyEntity) t;
                Long valueOf = Long.valueOf(it.getNextReviewAt());
                VocabularyEntity it2 = (VocabularyEntity) t2;
                return ComparisonsKt.compareValues(valueOf, Long.valueOf(it2.getNextReviewAt()));
            }
        };
        final List sortedWords = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(words, new Comparator() { // from class: com.viitor.ui.tab3_words.WordsFragment$showPremiumQuiz$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator2.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                VocabularyEntity it = (VocabularyEntity) t2;
                Integer valueOf = Integer.valueOf(it.getWrongCount());
                VocabularyEntity it2 = (VocabularyEntity) t;
                return ComparisonsKt.compareValues(valueOf, Integer.valueOf(it2.getWrongCount()));
            }
        }));
        final Ref.IntRef currentIndex = new Ref.IntRef();
        final Ref.BooleanRef isRevealed = new Ref.BooleanRef();
        showPremiumQuiz$loadWord(sortedWords, tvWord, tvContext, tvMeaning, layoutGrade, canvas2, this, currentIndex.element);
        if (btnTts != null) {
            btnTts.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsFragment.showPremiumQuiz$lambda$6(sortedWords, currentIndex, this, view);
                }
            });
        }
        cardRoot.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsFragment.showPremiumQuiz$lambda$7(sortedWords, currentIndex, isRevealed, tvMeaning, layoutGrade, view);
            }
        });
        if (btnKnow != null) {
            btnClear = btnClear2;
            canvas = canvas2;
            btnNext = btnKnow;
            btnNext.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsFragment.showPremiumQuiz$lambda$8(sortedWords, currentIndex, this, isRevealed, tvWord, tvContext, tvMeaning, layoutGrade, canvas, view);
                }
            });
        } else {
            btnClear = btnClear2;
            canvas = canvas2;
            btnNext = btnKnow;
        }
        if (btnRetry != null) {
            final HandwritingCanvasView handwritingCanvasView = canvas;
            btnRetry.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsFragment.showPremiumQuiz$lambda$9(sortedWords, currentIndex, this, isRevealed, tvWord, tvContext, tvMeaning, layoutGrade, handwritingCanvasView, view);
                }
            });
        }
        final HandwritingCanvasView handwritingCanvasView2 = canvas;
        btnNext2.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsFragment.showPremiumQuiz$lambda$10(Ref.BooleanRef.this, currentIndex, sortedWords, tvWord, tvContext, tvMeaning, layoutGrade, handwritingCanvasView2, this, view);
            }
        });
        final HandwritingCanvasView canvas3 = canvas;
        btnClear.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HandwritingCanvasView.this.clear();
            }
        });
        dialog.show();
    }

    private static final void showPremiumQuiz$loadWord(List<VocabularyEntity> list, TextView tvWord, TextView tvContext, TextView tvMeaning, View layoutGrade, HandwritingCanvasView canvas, WordsFragment this$0, int idx) {
        VocabularyEntity word = list.get(idx);
        tvWord.setText(word.getWord());
        String origin1layer = word.getOrigin1layer();
        if (origin1layer == null) {
            origin1layer = "이 단어가 포함된 문맥이 없습니다.";
        }
        tvContext.setText(origin1layer);
        tvMeaning.setText("[ ??? ]");
        tvMeaning.setTextColor(Color.parseColor("#44FFFFFF"));
        if (layoutGrade != null) {
            layoutGrade.setVisibility(8);
        }
        canvas.clear();
        this$0.speakWord(word.getWord());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPremiumQuiz$lambda$6(List sortedWords, Ref.IntRef currentIndex, WordsFragment this$0, View it) {
        Intrinsics.checkNotNullParameter(sortedWords, "$sortedWords");
        Intrinsics.checkNotNullParameter(currentIndex, "$currentIndex");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VocabularyEntity word = (VocabularyEntity) sortedWords.get(currentIndex.element);
        this$0.speakWord(word.getWord());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPremiumQuiz$lambda$7(List sortedWords, Ref.IntRef currentIndex, Ref.BooleanRef isRevealed, TextView $tvMeaning, View $layoutGrade, View it) {
        Intrinsics.checkNotNullParameter(sortedWords, "$sortedWords");
        Intrinsics.checkNotNullParameter(currentIndex, "$currentIndex");
        Intrinsics.checkNotNullParameter(isRevealed, "$isRevealed");
        VocabularyEntity word = (VocabularyEntity) sortedWords.get(currentIndex.element);
        isRevealed.element = !isRevealed.element;
        if (isRevealed.element) {
            String tras2layer = word.getTras2layer();
            if (tras2layer == null) {
                tras2layer = "의미 없음";
            }
            $tvMeaning.setText(tras2layer);
            $tvMeaning.setTextColor(-1);
            if ($layoutGrade == null) {
                return;
            }
            $layoutGrade.setVisibility(0);
            return;
        }
        $tvMeaning.setText("[ ??? ]");
        $tvMeaning.setTextColor(Color.parseColor("#44FFFFFF"));
        if ($layoutGrade == null) {
            return;
        }
        $layoutGrade.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPremiumQuiz$lambda$8(List sortedWords, Ref.IntRef currentIndex, WordsFragment this$0, Ref.BooleanRef isRevealed, TextView $tvWord, TextView $tvContext, TextView $tvMeaning, View $layoutGrade, HandwritingCanvasView $canvas, View it) {
        Intrinsics.checkNotNullParameter(sortedWords, "$sortedWords");
        Intrinsics.checkNotNullParameter(currentIndex, "$currentIndex");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(isRevealed, "$isRevealed");
        VocabularyEntity word = (VocabularyEntity) sortedWords.get(currentIndex.element);
        this$0.getSharedViewModel().recordReviewResult(word, true);
        isRevealed.element = false;
        currentIndex.element = (currentIndex.element + 1) % sortedWords.size();
        showPremiumQuiz$loadWord(sortedWords, $tvWord, $tvContext, $tvMeaning, $layoutGrade, $canvas, this$0, currentIndex.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPremiumQuiz$lambda$9(List sortedWords, Ref.IntRef currentIndex, WordsFragment this$0, Ref.BooleanRef isRevealed, TextView $tvWord, TextView $tvContext, TextView $tvMeaning, View $layoutGrade, HandwritingCanvasView $canvas, View it) {
        Intrinsics.checkNotNullParameter(sortedWords, "$sortedWords");
        Intrinsics.checkNotNullParameter(currentIndex, "$currentIndex");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(isRevealed, "$isRevealed");
        VocabularyEntity word = (VocabularyEntity) sortedWords.get(currentIndex.element);
        this$0.getSharedViewModel().recordReviewResult(word, false);
        isRevealed.element = false;
        currentIndex.element = (currentIndex.element + 1) % sortedWords.size();
        showPremiumQuiz$loadWord(sortedWords, $tvWord, $tvContext, $tvMeaning, $layoutGrade, $canvas, this$0, currentIndex.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPremiumQuiz$lambda$10(Ref.BooleanRef isRevealed, Ref.IntRef currentIndex, List sortedWords, TextView $tvWord, TextView $tvContext, TextView $tvMeaning, View $layoutGrade, HandwritingCanvasView $canvas, WordsFragment this$0, View it) {
        Intrinsics.checkNotNullParameter(isRevealed, "$isRevealed");
        Intrinsics.checkNotNullParameter(currentIndex, "$currentIndex");
        Intrinsics.checkNotNullParameter(sortedWords, "$sortedWords");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        isRevealed.element = false;
        currentIndex.element = (currentIndex.element + 1) % sortedWords.size();
        showPremiumQuiz$loadWord(sortedWords, $tvWord, $tvContext, $tvMeaning, $layoutGrade, $canvas, this$0, currentIndex.element);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        TextToSpeech textToSpeech = this.tts;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        TextToSpeech textToSpeech2 = this.tts;
        if (textToSpeech2 != null) {
            textToSpeech2.shutdown();
        }
        this.tts = null;
        super.onDestroyView();
    }
}
