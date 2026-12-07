package com.viitor.data.local;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: VocabularyDao.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH'J\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/viitor/data/local/VocabularyDao;", "", "deleteWord", "", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllWords", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/viitor/data/local/VocabularyEntity;", "getWordsForReview", "insertWord", "entity", "(Lcom/viitor/data/local/VocabularyEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReviewProgress", "nextReviewAt", "", "wrongCount", "intervalDays", "(IJIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public interface VocabularyDao {
    Object deleteWord(int i, Continuation<? super Unit> continuation);

    Flow<List<VocabularyEntity>> getAllWords();

    Flow<List<VocabularyEntity>> getWordsForReview();

    Object insertWord(VocabularyEntity vocabularyEntity, Continuation<? super Unit> continuation);

    Object updateReviewProgress(int i, long j, int i2, int i3, Continuation<? super Unit> continuation);
}
