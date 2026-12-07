package com.viitor.util;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.data.local.ViitorLocalDatabase;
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

/* compiled from: DictActionUtil.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.util.DictActionUtil$saveToVault$1", f = "DictActionUtil.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class DictActionUtil$saveToVault$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $anchorTimeMs;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $origin1layer;
    final /* synthetic */ String $source;
    final /* synthetic */ String $tras2layer;
    final /* synthetic */ String $videoId;
    final /* synthetic */ String $word;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictActionUtil$saveToVault$1(Context context, String str, String str2, String str3, long j, String str4, String str5, Continuation<? super DictActionUtil$saveToVault$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$word = str;
        this.$tras2layer = str2;
        this.$origin1layer = str3;
        this.$anchorTimeMs = j;
        this.$videoId = str4;
        this.$source = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DictActionUtil$saveToVault$1(this.$context, this.$word, this.$tras2layer, this.$origin1layer, this.$anchorTimeMs, this.$videoId, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DictActionUtil$saveToVault$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        DictActionUtil$saveToVault$1 dictActionUtil$saveToVault$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    dictActionUtil$saveToVault$1 = this;
                    ViitorLocalDatabase db = ViitorLocalDatabase.INSTANCE.getDatabase(dictActionUtil$saveToVault$1.$context);
                    VocabularyEntity entity = new VocabularyEntity(0, dictActionUtil$saveToVault$1.$word, dictActionUtil$saveToVault$1.$tras2layer, dictActionUtil$saveToVault$1.$origin1layer, dictActionUtil$saveToVault$1.$anchorTimeMs, dictActionUtil$saveToVault$1.$videoId, 0L, dictActionUtil$saveToVault$1.$source, 0L, 0, 0, 1857, null);
                    dictActionUtil$saveToVault$1.label = 1;
                    if (db.vocabularyDao().insertWord(entity, dictActionUtil$saveToVault$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    dictActionUtil$saveToVault$1 = this;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Log.i("DictActionUtil", "Successfully saved to Database: " + dictActionUtil$saveToVault$1.$word + " | VideoId: " + dictActionUtil$saveToVault$1.$videoId);
        } catch (Exception e) {
            Log.e("DictActionUtil", "Database Save Failed", e);
        }
        return Unit.INSTANCE;
    }
}
