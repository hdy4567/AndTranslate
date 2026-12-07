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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedSyncViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.SharedSyncViewModel$saveWord$1", f = "SharedSyncViewModel.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SharedSyncViewModel$saveWord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $anchorTimeMs;
    final /* synthetic */ String $tras2layer;
    final /* synthetic */ String $word;
    int label;
    final /* synthetic */ SharedSyncViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedSyncViewModel$saveWord$1(SharedSyncViewModel sharedSyncViewModel, String str, String str2, long j, Continuation<? super SharedSyncViewModel$saveWord$1> continuation) {
        super(2, continuation);
        this.this$0 = sharedSyncViewModel;
        this.$word = str;
        this.$tras2layer = str2;
        this.$anchorTimeMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedSyncViewModel$saveWord$1(this.this$0, this.$word, this.$tras2layer, this.$anchorTimeMs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SharedSyncViewModel$saveWord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        VocabularyDao vocabularyDao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                vocabularyDao = this.this$0.vocabularyDao;
                this.label = 1;
                if (vocabularyDao.insertWord(new VocabularyEntity(0, this.$word, this.$tras2layer, null, this.$anchorTimeMs, null, 0L, null, 0L, 0, 0, 2017, null), this) != coroutine_suspended) {
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
