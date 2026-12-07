package com.viitor.ui;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.data.local.VocabularyDao;
import com.viitor.data.local.VocabularyEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedSyncViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.SharedSyncViewModel$recordReviewResult$1", f = "SharedSyncViewModel.kt", i = {}, l = {62, ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SharedSyncViewModel$recordReviewResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VocabularyEntity $entity;
    final /* synthetic */ boolean $isKnown;
    int label;
    final /* synthetic */ SharedSyncViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedSyncViewModel$recordReviewResult$1(boolean z, VocabularyEntity vocabularyEntity, SharedSyncViewModel sharedSyncViewModel, Continuation<? super SharedSyncViewModel$recordReviewResult$1> continuation) {
        super(2, continuation);
        this.$isKnown = z;
        this.$entity = vocabularyEntity;
        this.this$0 = sharedSyncViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedSyncViewModel$recordReviewResult$1(this.$isKnown, this.$entity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SharedSyncViewModel$recordReviewResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        VocabularyDao vocabularyDao;
        VocabularyDao vocabularyDao2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long now = System.currentTimeMillis();
                if (this.$isKnown) {
                    int nextInterval = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.$entity.getReviewIntervalDays() * 2, 60), 2);
                    long nextReview = now + (nextInterval * 86400000);
                    vocabularyDao2 = this.this$0.vocabularyDao;
                    this.label = 1;
                    if (vocabularyDao2.updateReviewProgress(this.$entity.getId(), nextReview, this.$entity.getWrongCount(), nextInterval, this) != coroutine_suspended) {
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                } else {
                    int nextWrong = this.$entity.getWrongCount() + 1;
                    long nextReview2 = now + 86400000;
                    vocabularyDao = this.this$0.vocabularyDao;
                    this.label = 2;
                    if (vocabularyDao.updateReviewProgress(this.$entity.getId(), nextReview2, nextWrong, 1, this) != coroutine_suspended) {
                        break;
                    } else {
                        return coroutine_suspended;
                    }
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
