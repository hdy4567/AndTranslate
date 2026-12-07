package com.viitor.ui.tab2_script;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.ui.tab2_script.ScriptAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ScriptAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.viitor.ui.tab2_script.ScriptAdapter$ScriptViewHolder$bind$2", f = "ScriptAdapter.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
final class ScriptAdapter$ScriptViewHolder$bind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitleData $line;
    final /* synthetic */ String $originKey;
    int label;
    final /* synthetic */ ScriptAdapter this$0;
    final /* synthetic */ ScriptAdapter.ScriptViewHolder this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScriptAdapter$ScriptViewHolder$bind$2(ScriptAdapter scriptAdapter, String str, ScriptAdapter.ScriptViewHolder scriptViewHolder, SubtitleData subtitleData, Continuation<? super ScriptAdapter$ScriptViewHolder$bind$2> continuation) {
        super(2, continuation);
        this.this$0 = scriptAdapter;
        this.$originKey = str;
        this.this$1 = scriptViewHolder;
        this.$line = subtitleData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScriptAdapter$ScriptViewHolder$bind$2(this.this$0, this.$originKey, this.this$1, this.$line, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScriptAdapter$ScriptViewHolder$bind$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x00c2, Exception -> 0x00c8, TryCatch #6 {Exception -> 0x00c8, all -> 0x00c2, blocks: (B:11:0x003f, B:13:0x004e, B:15:0x0075, B:16:0x0083, B:18:0x0093, B:23:0x00aa), top: B:10:0x003f }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa A[Catch: all -> 0x00c2, Exception -> 0x00c8, TRY_LEAVE, TryCatch #6 {Exception -> 0x00c8, all -> 0x00c2, blocks: (B:11:0x003f, B:13:0x004e, B:15:0x0075, B:16:0x0083, B:18:0x0093, B:23:0x00aa), top: B:10:0x003f }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.ui.tab2_script.ScriptAdapter$ScriptViewHolder$bind$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
