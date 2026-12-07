package com.viitor.ui.tab2_script;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.viitor.R;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.ui.tab1_browser.domain.GoogleTranslationAgent;
import com.viitor.ui.tab2_script.ScriptAdapter;
import com.viitor.util.DictActionUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: ScriptAdapter.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010#\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001/BQ\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u001e\b\u0002\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u000eH\u0016J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0017J\u001c\u0010 \u001a\u00020\u00062\n\u0010!\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\"\u001a\u00020\u000eH\u0016J\u001c\u0010#\u001a\u00060\u0002R\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000eH\u0016J\u0014\u0010'\u001a\u00020\u00062\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00190\u0017J\u0014\u0010)\u001a\u00020\u00062\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0017J\u001a\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/viitor/ui/tab2_script/ScriptAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/viitor/ui/tab2_script/ScriptAdapter$ScriptViewHolder;", "onLineClicked", "Lkotlin/Function1;", "", "", "onLineLongClicked", "Lcom/viitor/pipeline/core/SubtitleData;", "onWarpToVocabContext", "Lkotlin/Function2;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "currentActiveIndex", "", "currentVideoId", "getCurrentVideoId", "()Ljava/lang/String;", "setCurrentVideoId", "(Ljava/lang/String;)V", "inFlightTranslations", "", "items", "", "savedVocabList", "Lcom/viitor/data/local/VocabularyEntity;", "savedVocabWords", "", "translationAgent", "Lcom/viitor/ui/tab1_browser/domain/GoogleTranslationAgent;", "getItemCount", "getItems", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setSavedWords", "list", "submitList", "newList", "updateSyncTime", "timeMs", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "ScriptViewHolder", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public final class ScriptAdapter extends RecyclerView.Adapter<ScriptViewHolder> {
    private int currentActiveIndex;
    private String currentVideoId;
    private final Set<String> inFlightTranslations;
    private List<SubtitleData> items;
    private final Function1<Long, Unit> onLineClicked;
    private final Function1<SubtitleData, Unit> onLineLongClicked;
    private final Function2<String, Long, Unit> onWarpToVocabContext;
    private List<VocabularyEntity> savedVocabList;
    private Set<String> savedVocabWords;
    private final GoogleTranslationAgent translationAgent;

    public /* synthetic */ ScriptAdapter(Function1 function1, Function1 function12, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i & 2) != 0 ? null : function12, (i & 4) != 0 ? null : function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScriptAdapter(Function1<? super Long, Unit> onLineClicked, Function1<? super SubtitleData, Unit> function1, Function2<? super String, ? super Long, Unit> function2) {
        Intrinsics.checkNotNullParameter(onLineClicked, "onLineClicked");
        this.onLineClicked = onLineClicked;
        this.onLineLongClicked = function1;
        this.onWarpToVocabContext = function2;
        this.items = CollectionsKt.emptyList();
        this.translationAgent = new GoogleTranslationAgent();
        this.inFlightTranslations = new LinkedHashSet();
        this.savedVocabList = CollectionsKt.emptyList();
        this.savedVocabWords = SetsKt.emptySet();
        this.currentActiveIndex = -1;
    }

    public final String getCurrentVideoId() {
        return this.currentVideoId;
    }

    public final void setCurrentVideoId(String str) {
        this.currentVideoId = str;
    }

    public final List<SubtitleData> getItems() {
        return this.items;
    }

    public final void submitList(List<SubtitleData> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.items = newList;
        this.currentActiveIndex = -1;
        notifyDataSetChanged();
    }

    public final void setSavedWords(List<VocabularyEntity> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.savedVocabList = list;
        List<VocabularyEntity> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            VocabularyEntity it = (VocabularyEntity) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it.getWord()).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            if (!StringsKt.isBlank(it2)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        this.savedVocabWords = CollectionsKt.toSet((List) destination$iv$iv2);
        notifyDataSetChanged();
    }

    public static /* synthetic */ void updateSyncTime$default(ScriptAdapter scriptAdapter, long j, LinearLayoutManager linearLayoutManager, int i, Object obj) {
        if ((i & 2) != 0) {
            linearLayoutManager = null;
        }
        scriptAdapter.updateSyncTime(j, linearLayoutManager);
    }

    public final void updateSyncTime(long timeMs, LinearLayoutManager layoutManager) {
        if (this.items.isEmpty()) {
            return;
        }
        int newIndex = -1;
        int i = 0;
        int size = this.items.size();
        while (true) {
            if (i >= size) {
                break;
            }
            boolean z = true;
            if (i < this.items.size() - 1) {
                long anchorTimeMs = this.items.get(i).getAnchorTimeMs();
                if (timeMs >= this.items.get(i + 1).getAnchorTimeMs() || anchorTimeMs > timeMs) {
                    z = false;
                }
            } else if (timeMs < this.items.get(i).getAnchorTimeMs()) {
                z = false;
            }
            boolean isCurrent = z;
            if (!isCurrent) {
                i++;
            } else {
                newIndex = i;
                break;
            }
        }
        if (newIndex != -1 && newIndex != this.currentActiveIndex) {
            int oldIndex = this.currentActiveIndex;
            this.currentActiveIndex = newIndex;
            if (oldIndex != -1) {
                notifyItemChanged(oldIndex);
            }
            notifyItemChanged(this.currentActiveIndex);
            if (!GlobalSubtitleRelay.INSTANCE.isScriptAutoScrollEnabled() || layoutManager == null) {
                return;
            }
            layoutManager.scrollToPositionWithOffset(this.currentActiveIndex, 200);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ScriptViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_script_line, parent, false);
        Intrinsics.checkNotNull(view);
        return new ScriptViewHolder(this, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ScriptViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SubtitleData line = this.items.get(position);
        boolean isCurrentLine = position == this.currentActiveIndex;
        holder.bind(line, isCurrentLine);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* compiled from: ScriptAdapter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J*\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/viitor/ui/tab2_script/ScriptAdapter$ScriptViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/viitor/ui/tab2_script/ScriptAdapter;Landroid/view/View;)V", "flexJp", "Lcom/google/android/flexbox/FlexboxLayout;", "tvKo", "Landroid/widget/TextView;", "tvPron", "tvTime", "bind", "", "line", "Lcom/viitor/pipeline/core/SubtitleData;", "isCurrent", "", "formatTime", "", "ms", "", "showWordActionDialog", "token", "origin1layer", "tras2layer", "anchorTimeMs", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public final class ScriptViewHolder extends RecyclerView.ViewHolder {
        private final FlexboxLayout flexJp;
        final /* synthetic */ ScriptAdapter this$0;
        private final TextView tvKo;
        private final TextView tvPron;
        private final TextView tvTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScriptViewHolder(ScriptAdapter this$0, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = this$0;
            View findViewById = view.findViewById(R.id.flex_item_jp);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.flexJp = (FlexboxLayout) findViewById;
            View findViewById2 = view.findViewById(R.id.tv_item_ko);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvKo = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tv_item_pronunciation);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvPron = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R.id.tv_item_time);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.tvTime = (TextView) findViewById4;
        }

        private final String formatTime(long ms) {
            long totalSec = ms / 1000;
            long j = 60;
            long min = totalSec / j;
            long sec = totalSec % j;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(min), Long.valueOf(sec)}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x00a4, code lost:
        
            if (r10 != false) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009e A[LOOP:1: B:27:0x006a->B:35:0x009e, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void bind(final com.viitor.pipeline.core.SubtitleData r22, boolean r23) {
            /*
                Method dump skipped, instructions count: 548
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab2_script.ScriptAdapter.ScriptViewHolder.bind(com.viitor.pipeline.core.SubtitleData, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2$lambda$1(ScriptViewHolder this$0, String token, SubtitleData line, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(token, "$token");
            Intrinsics.checkNotNullParameter(line, "$line");
            this$0.showWordActionDialog(token, line.getOrigin1layer(), line.getTras2layer(), line.getAnchorTimeMs());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$4(ScriptAdapter this$0, SubtitleData line, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(line, "$line");
            this$0.onLineClicked.invoke(Long.valueOf(line.getAnchorTimeMs()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$5(ScriptAdapter this$0, SubtitleData line, View it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(line, "$line");
            Function1 function1 = this$0.onLineLongClicked;
            if (function1 != null) {
                function1.invoke(line);
                return true;
            }
            return true;
        }

        private final void showWordActionDialog(final String token, final String origin1layer, final String tras2layer, final long anchorTimeMs) {
            Object obj;
            final Context ctx = this.itemView.getContext();
            AlertDialog.Builder builder = new AlertDialog.Builder(ctx, com.google.android.material.R.style.Theme_Material3_Dark_Dialog_Alert);
            String trimmed = StringsKt.trim((CharSequence) token).toString();
            Iterator it = this.this$0.savedVocabList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                VocabularyEntity it2 = (VocabularyEntity) obj;
                boolean z = true;
                if (!StringsKt.equals(it2.getWord(), trimmed, true) && !StringsKt.contains((CharSequence) trimmed, (CharSequence) it2.getWord(), true)) {
                    z = false;
                }
                if (z) {
                    break;
                }
            }
            final VocabularyEntity matchedEntity = (VocabularyEntity) obj;
            if (matchedEntity != null) {
                builder.setTitle("★ [보관된 단어] " + token);
                String str = tras2layer != null ? tras2layer : "번역 없음";
                String origin1layer2 = matchedEntity.getOrigin1layer();
                if (origin1layer2 == null) {
                    origin1layer2 = "저장된 문맥이 없습니다.";
                }
                String tras2layer2 = matchedEntity.getTras2layer();
                if (tras2layer2 == null) {
                    tras2layer2 = "해석 없음";
                }
                builder.setMessage("현재 번역: " + str + "\n\n📌 [단어장 저장 당시 문맥]\n" + origin1layer2 + "\n\n📌 [단어장 저장 당시 번역]\n" + tras2layer2);
                if (matchedEntity.getAnchorTimeMs() > 0) {
                    String str2 = "저장 문맥으로 이동 (" + formatTime(matchedEntity.getAnchorTimeMs()) + ")";
                    final ScriptAdapter scriptAdapter = this.this$0;
                    builder.setNeutralButton(str2, new DialogInterface.OnClickListener() { // from class: com.viitor.ui.tab2_script.ScriptAdapter$ScriptViewHolder$$ExternalSyntheticLambda3
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            ScriptAdapter.ScriptViewHolder.showWordActionDialog$lambda$7(ScriptAdapter.this, matchedEntity, dialogInterface, i);
                        }
                    });
                } else {
                    builder.setNeutralButton("닫기", (DialogInterface.OnClickListener) null);
                }
            } else {
                builder.setTitle(token);
                builder.setMessage("문맥: " + (tras2layer != null ? tras2layer : "번역 없음") + "\n\n이 단어를 단어장에 보관하시겠습니까?");
                builder.setNeutralButton("닫기", (DialogInterface.OnClickListener) null);
            }
            builder.setPositiveButton("네이버 사전", new DialogInterface.OnClickListener() { // from class: com.viitor.ui.tab2_script.ScriptAdapter$ScriptViewHolder$$ExternalSyntheticLambda4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ScriptAdapter.ScriptViewHolder.showWordActionDialog$lambda$8(ctx, token, dialogInterface, i);
                }
            });
            String str3 = matchedEntity != null ? "단어장 갱신" : "단어장에 저장";
            final ScriptAdapter scriptAdapter2 = this.this$0;
            builder.setNegativeButton(str3, new DialogInterface.OnClickListener() { // from class: com.viitor.ui.tab2_script.ScriptAdapter$ScriptViewHolder$$ExternalSyntheticLambda5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ScriptAdapter.ScriptViewHolder.showWordActionDialog$lambda$9(ctx, token, tras2layer, origin1layer, anchorTimeMs, scriptAdapter2, dialogInterface, i);
                }
            });
            AlertDialog dialog = builder.create();
            Intrinsics.checkNotNullExpressionValue(dialog, "create(...)");
            dialog.show();
            dialog.getButton(-1).setTextColor(Color.parseColor("#64B5F6"));
            dialog.getButton(-2).setTextColor(Color.parseColor("#FF4081"));
            dialog.getButton(-3).setTextColor(Color.parseColor("#FFD54F"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showWordActionDialog$lambda$7(ScriptAdapter this$0, VocabularyEntity $matchedEntity, DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Function2 function2 = this$0.onWarpToVocabContext;
            if (function2 != null) {
                function2.invoke($matchedEntity.getVideoId(), Long.valueOf($matchedEntity.getAnchorTimeMs()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showWordActionDialog$lambda$8(Context $ctx, String token, DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(token, "$token");
            DictActionUtil dictActionUtil = DictActionUtil.INSTANCE;
            Intrinsics.checkNotNull($ctx);
            dictActionUtil.openNaverDict($ctx, token);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showWordActionDialog$lambda$9(Context $ctx, String token, String $tras2layer, String origin1layer, long $anchorTimeMs, ScriptAdapter this$0, DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(token, "$token");
            Intrinsics.checkNotNullParameter(origin1layer, "$origin1layer");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            DictActionUtil dictActionUtil = DictActionUtil.INSTANCE;
            Intrinsics.checkNotNull($ctx);
            dictActionUtil.saveToVault($ctx, token, $tras2layer, origin1layer, $anchorTimeMs, "Tab2_Script", this$0.getCurrentVideoId());
            Toast.makeText($ctx, "단어장에 저장되었습니다.", 0).show();
        }
    }
}
