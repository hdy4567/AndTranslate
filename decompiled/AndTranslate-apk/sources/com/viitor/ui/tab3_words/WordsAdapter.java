package com.viitor.ui.tab3_words;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.viitor.R;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.ui.tab3_words.WordsAdapter;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsAdapter.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cBI\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\u0010\fJ\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u001c\u0010\u0013\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\u001c\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J\u0014\u0010\u001a\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/viitor/ui/tab3_words/WordsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/viitor/ui/tab3_words/WordsAdapter$WordViewHolder;", "onDelete", "Lkotlin/Function1;", "", "", "onDict", "", "onWarp", "Lkotlin/Function2;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "expandedPositions", "", "words", "", "Lcom/viitor/data/local/VocabularyEntity;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "submitList", "newList", "WordViewHolder", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class WordsAdapter extends RecyclerView.Adapter<WordViewHolder> {
    private final Set<Integer> expandedPositions;
    private final Function1<Integer, Unit> onDelete;
    private final Function1<String, Unit> onDict;
    private final Function2<String, Long, Unit> onWarp;
    private List<VocabularyEntity> words;

    /* JADX WARN: Multi-variable type inference failed */
    public WordsAdapter(Function1<? super Integer, Unit> onDelete, Function1<? super String, Unit> onDict, Function2<? super String, ? super Long, Unit> onWarp) {
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(onDict, "onDict");
        Intrinsics.checkNotNullParameter(onWarp, "onWarp");
        this.onDelete = onDelete;
        this.onDict = onDict;
        this.onWarp = onWarp;
        this.words = CollectionsKt.emptyList();
        this.expandedPositions = new LinkedHashSet();
    }

    public final void submitList(List<VocabularyEntity> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.words = newList;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WordViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_word_container, parent, false);
        Intrinsics.checkNotNull(view);
        return new WordViewHolder(this, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(WordViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.words.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.words.size();
    }

    /* compiled from: WordsAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/viitor/ui/tab3_words/WordsAdapter$WordViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/viitor/ui/tab3_words/WordsAdapter;Landroid/view/View;)V", "containerContext", "ivChevron", "Landroid/widget/ImageView;", "ivDelete", "ivDict", "ivWarp", "llToggle", "tvContext", "Landroid/widget/TextView;", "tvMeaning", "tvWord", "bind", "", "entity", "Lcom/viitor/data/local/VocabularyEntity;", "position", "", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public final class WordViewHolder extends RecyclerView.ViewHolder {
        private final View containerContext;
        private final ImageView ivChevron;
        private final View ivDelete;
        private final View ivDict;
        private final View ivWarp;
        private final View llToggle;
        final /* synthetic */ WordsAdapter this$0;
        private final TextView tvContext;
        private final TextView tvMeaning;
        private final TextView tvWord;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordViewHolder(WordsAdapter this$0, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = this$0;
            View findViewById = view.findViewById(R.id.tv_word_main);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.tvWord = (TextView) findViewById;
            View findViewById2 = view.findViewById(R.id.tv_word_meaning);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvMeaning = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tv_word_context);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvContext = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R.id.container_context);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.containerContext = findViewById4;
            View findViewById5 = view.findViewById(R.id.ll_context_toggle);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.llToggle = findViewById5;
            View findViewById6 = view.findViewById(R.id.iv_context_chevron);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.ivChevron = (ImageView) findViewById6;
            View findViewById7 = view.findViewById(R.id.iv_warp_word);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.ivWarp = findViewById7;
            View findViewById8 = view.findViewById(R.id.iv_dict_word);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            this.ivDict = findViewById8;
            View findViewById9 = view.findViewById(R.id.iv_delete_word);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
            this.ivDelete = findViewById9;
        }

        public final void bind(final VocabularyEntity entity, final int position) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            this.tvWord.setText(entity.getWord());
            TextView textView = this.tvMeaning;
            String tras2layer = entity.getTras2layer();
            if (tras2layer == null) {
                tras2layer = "의미를 확인하려면 클릭하세요";
            }
            textView.setText(tras2layer);
            String origin1layer = entity.getOrigin1layer();
            boolean hasContext = !(origin1layer == null || origin1layer.length() == 0);
            this.llToggle.setVisibility(hasContext ? 0 : 8);
            boolean isExpanded = this.this$0.expandedPositions.contains(Integer.valueOf(position));
            this.containerContext.setVisibility((isExpanded && hasContext) ? 0 : 8);
            this.ivChevron.setRotation(isExpanded ? 180.0f : 0.0f);
            if (hasContext) {
                this.tvContext.setText(entity.getOrigin1layer());
                View view = this.llToggle;
                final WordsAdapter wordsAdapter = this.this$0;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsAdapter$WordViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WordsAdapter.WordViewHolder.bind$lambda$0(WordsAdapter.this, position, view2);
                    }
                });
                View view2 = this.containerContext;
                final WordsAdapter wordsAdapter2 = this.this$0;
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsAdapter$WordViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        WordsAdapter.WordViewHolder.bind$lambda$1(WordsAdapter.this, entity, view3);
                    }
                });
            }
            View view3 = this.ivWarp;
            final WordsAdapter wordsAdapter3 = this.this$0;
            view3.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsAdapter$WordViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    WordsAdapter.WordViewHolder.bind$lambda$2(WordsAdapter.this, entity, view4);
                }
            });
            View view4 = this.ivDict;
            final WordsAdapter wordsAdapter4 = this.this$0;
            view4.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsAdapter$WordViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    WordsAdapter.WordViewHolder.bind$lambda$3(WordsAdapter.this, entity, view5);
                }
            });
            View view5 = this.ivDelete;
            final WordsAdapter wordsAdapter5 = this.this$0;
            view5.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.ui.tab3_words.WordsAdapter$WordViewHolder$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    WordsAdapter.WordViewHolder.bind$lambda$4(WordsAdapter.this, entity, view6);
                }
            });
            View findViewById = this.itemView.findViewById(R.id.ll_word_group);
            if (findViewById != null) {
                findViewById.setOnClickListener(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WordsAdapter this$0, int $position, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.expandedPositions.contains(Integer.valueOf($position))) {
                this$0.expandedPositions.remove(Integer.valueOf($position));
            } else {
                this$0.expandedPositions.add(Integer.valueOf($position));
            }
            this$0.notifyItemChanged($position);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(WordsAdapter this$0, VocabularyEntity entity, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entity, "$entity");
            this$0.onWarp.invoke(entity.getVideoId(), Long.valueOf(entity.getAnchorTimeMs()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(WordsAdapter this$0, VocabularyEntity entity, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entity, "$entity");
            this$0.onWarp.invoke(entity.getVideoId(), Long.valueOf(entity.getAnchorTimeMs()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3(WordsAdapter this$0, VocabularyEntity entity, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entity, "$entity");
            this$0.onDict.invoke(entity.getWord());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$4(WordsAdapter this$0, VocabularyEntity entity, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entity, "$entity");
            this$0.onDelete.invoke(Integer.valueOf(entity.getId()));
        }
    }
}
