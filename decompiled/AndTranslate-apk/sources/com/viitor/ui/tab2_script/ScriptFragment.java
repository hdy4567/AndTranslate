package com.viitor.ui.tab2_script;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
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
import com.google.android.material.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.viitor.MainActivity;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import com.viitor.ui.SharedSyncViewModel;
import com.viitor.util.ResourceBroker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: ScriptFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J&\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/viitor/ui/tab2_script/ScriptFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapter", "Lcom/viitor/ui/tab2_script/ScriptAdapter;", "pbLoading", "Landroid/widget/ProgressBar;", "rvScript", "Landroidx/recyclerview/widget/RecyclerView;", "scriptFetchJob", "Lkotlinx/coroutines/Job;", "sharedViewModel", "Lcom/viitor/ui/SharedSyncViewModel;", "getSharedViewModel", "()Lcom/viitor/ui/SharedSyncViewModel;", "sharedViewModel$delegate", "Lkotlin/Lazy;", "tvEmptyInfo", "Landroid/view/View;", "observeSharedStreams", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "showAbLoopDialog", "selectedLine", "Lcom/viitor/pipeline/core/SubtitleData;", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes13.dex */
public final class ScriptFragment extends Fragment {
    private ScriptAdapter adapter;
    private ProgressBar pbLoading;
    private RecyclerView rvScript;
    private Job scriptFetchJob;

    /* renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedViewModel;
    private View tvEmptyInfo;

    public ScriptFragment() {
        final ScriptFragment $this$activityViewModels_u24default$iv = this;
        final Function0 extrasProducer$iv = null;
        this.sharedViewModel = FragmentViewModelLazyKt.createViewModelLazy($this$activityViewModels_u24default$iv, Reflection.getOrCreateKotlinClass(SharedSyncViewModel.class), new Function0<ViewModelStore>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$special$$inlined$activityViewModels$default$1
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
        }, new Function0<CreationExtras>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$special$$inlined$activityViewModels$default$2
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$special$$inlined$activityViewModels$default$3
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
        return inflater.inflate(ResourceBroker.INSTANCE.getLayoutScript(), container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View findViewById = view.findViewById(ResourceBroker.INSTANCE.getIdScriptList());
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.rvScript = (RecyclerView) findViewById;
        View findViewById2 = view.findViewById(ResourceBroker.INSTANCE.getIdScriptLoading());
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.pbLoading = (ProgressBar) findViewById2;
        View findViewById3 = view.findViewById(ResourceBroker.INSTANCE.getIdScriptEmpty());
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.tvEmptyInfo = findViewById3;
        MaterialSwitch switchAutoScroll = (MaterialSwitch) view.findViewById(ResourceBroker.INSTANCE.getIdScriptAutoScrollSwitch());
        final SharedPreferences prefs = requireContext().getSharedPreferences("viitor_script_prefs", 0);
        boolean isAutoScrollOn = prefs.getBoolean("script_auto_scroll", true);
        GlobalSubtitleRelay.INSTANCE.setScriptAutoScrollEnabled(isAutoScrollOn);
        if (switchAutoScroll != null) {
            switchAutoScroll.setChecked(isAutoScrollOn);
        }
        if (switchAutoScroll != null) {
            switchAutoScroll.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.viitor.ui.tab2_script.ScriptFragment$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ScriptFragment.onViewCreated$lambda$0(prefs, this, compoundButton, z);
                }
            });
        }
        this.adapter = new ScriptAdapter(new Function1<Long, Unit>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                invoke(l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long anchorTimeMs) {
                SharedSyncViewModel sharedViewModel;
                sharedViewModel = ScriptFragment.this.getSharedViewModel();
                sharedViewModel.commandJumpToTime(anchorTimeMs);
                Toast.makeText(ScriptFragment.this.requireContext(), "영상 시간을 동기화합니다.", 0).show();
            }
        }, new Function1<SubtitleData, Unit>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SubtitleData subtitleData) {
                invoke2(subtitleData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SubtitleData line) {
                Intrinsics.checkNotNullParameter(line, "line");
                ScriptFragment.this.showAbLoopDialog(line);
            }
        }, new Function2<String, Long, Unit>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$4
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
                sharedViewModel = ScriptFragment.this.getSharedViewModel();
                sharedViewModel.warpToWord(videoId, timeMs);
                FragmentActivity activity = ScriptFragment.this.getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null) {
                    mainActivity.navigateToTab(0);
                }
                Toast.makeText(ScriptFragment.this.requireContext(), "단어 저장 문맥으로 이동합니다.", 0).show();
            }
        });
        RecyclerView recyclerView = this.rvScript;
        ScriptAdapter scriptAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvScript");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.rvScript;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvScript");
            recyclerView2 = null;
        }
        ScriptAdapter scriptAdapter2 = this.adapter;
        if (scriptAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            scriptAdapter = scriptAdapter2;
        }
        recyclerView2.setAdapter(scriptAdapter);
        GlobalSubtitleRelay.INSTANCE.setOnColorChanged(new Function1<Integer, Unit>() { // from class: com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$5
            {
                super(1);
            }

            /* compiled from: ScriptFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$5$1", f = "ScriptFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.viitor.ui.tab2_script.ScriptFragment$onViewCreated$5$1, reason: invalid class name */
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ScriptFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(ScriptFragment scriptFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = scriptFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ScriptAdapter scriptAdapter;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            scriptAdapter = this.this$0.adapter;
                            if (scriptAdapter == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                scriptAdapter = null;
                            }
                            scriptAdapter.notifyDataSetChanged();
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                LifecycleOwner viewLifecycleOwner = ScriptFragment.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass1(ScriptFragment.this, null), 3, null);
            }
        });
        observeSharedStreams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(SharedPreferences $prefs, ScriptFragment this$0, CompoundButton compoundButton, boolean isChecked) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        GlobalSubtitleRelay.INSTANCE.setScriptAutoScrollEnabled(isChecked);
        $prefs.edit().putBoolean("script_auto_scroll", isChecked).apply();
        String msg = isChecked ? "자동 스크롤 켜짐 (재생 위치 추적)" : "자동 스크롤 꺼짐 (스크롤 고정)";
        Toast.makeText(this$0.requireContext(), msg, 0).show();
    }

    private final void observeSharedStreams() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ScriptFragment$observeSharedStreams$1(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new ScriptFragment$observeSharedStreams$2(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new ScriptFragment$observeSharedStreams$3(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new ScriptFragment$observeSharedStreams$4(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner5), null, null, new ScriptFragment$observeSharedStreams$5(this, null), 3, null);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner6), null, null, new ScriptFragment$observeSharedStreams$6(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAbLoopDialog(final SubtitleData selectedLine) {
        GlobalSubtitleRelay.LoopConfig currentLoop = GlobalSubtitleRelay.INSTANCE.getLoopConfig().getValue();
        final List itemsList = new ArrayList();
        itemsList.add("🔁 이 문장 구간 반복 (A-B 루프)");
        if (currentLoop.getEnabled()) {
            String pauseStateStr = currentLoop.getShadowPauseEnabled() ? "ON (1.5초)" : "OFF";
            itemsList.add("⏸ 따라 말하기 섀도잉 대기: " + pauseStateStr + " (토글)");
            itemsList.add("❌ 구간 반복 해제");
        }
        List $this$toTypedArray$iv = itemsList;
        new AlertDialog.Builder(requireContext(), R.style.Theme_Material3_Dark_Dialog_Alert).setTitle("섀도잉 A-B 구간 반복 설정").setItems((CharSequence[]) $this$toTypedArray$iv.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.viitor.ui.tab2_script.ScriptFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ScriptFragment.showAbLoopDialog$lambda$2(itemsList, this, selectedLine, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAbLoopDialog$lambda$2(List itemsList, ScriptFragment this$0, SubtitleData selectedLine, DialogInterface dialogInterface, int which) {
        long nextTime;
        Intrinsics.checkNotNullParameter(itemsList, "$itemsList");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(selectedLine, "$selectedLine");
        String selectedItem = (String) itemsList.get(which);
        ScriptAdapter scriptAdapter = null;
        if (StringsKt.startsWith$default(selectedItem, "🔁", false, 2, (Object) null)) {
            ScriptAdapter scriptAdapter2 = this$0.adapter;
            if (scriptAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                scriptAdapter2 = null;
            }
            List currentList = scriptAdapter2.getItems();
            int index$iv = 0;
            Iterator<SubtitleData> it = currentList.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object item$iv = it.next();
                    SubtitleData it2 = (SubtitleData) item$iv;
                    if (it2.getAnchorTimeMs() == selectedLine.getAnchorTimeMs()) {
                        break;
                    } else {
                        index$iv++;
                    }
                } else {
                    index$iv = -1;
                    break;
                }
            }
            int idx = index$iv;
            if (idx != -1 && idx + 1 < currentList.size()) {
                nextTime = currentList.get(idx + 1).getAnchorTimeMs();
            } else {
                nextTime = selectedLine.getAnchorTimeMs() + 4000;
            }
            this$0.getSharedViewModel().setAbLoop(selectedLine.getAnchorTimeMs(), nextTime);
            ScriptAdapter scriptAdapter3 = this$0.adapter;
            if (scriptAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                scriptAdapter = scriptAdapter3;
            }
            scriptAdapter.notifyDataSetChanged();
            Toast.makeText(this$0.requireContext(), "🔁 A-B 구간 반복 활성화: " + StringsKt.take(selectedLine.getOrigin1layer(), 15) + "...", 0).show();
            return;
        }
        if (StringsKt.startsWith$default(selectedItem, "⏸", false, 2, (Object) null)) {
            this$0.getSharedViewModel().toggleShadowPause();
            boolean newPause = GlobalSubtitleRelay.INSTANCE.getLoopConfig().getValue().getShadowPauseEnabled();
            Toast.makeText(this$0.requireContext(), "섀도잉 따라말하기 대기: " + (newPause ? "ON (1.5초)" : "OFF"), 0).show();
        } else if (StringsKt.startsWith$default(selectedItem, "❌", false, 2, (Object) null)) {
            this$0.getSharedViewModel().clearAbLoop();
            ScriptAdapter scriptAdapter4 = this$0.adapter;
            if (scriptAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                scriptAdapter = scriptAdapter4;
            }
            scriptAdapter.notifyDataSetChanged();
            Toast.makeText(this$0.requireContext(), "A-B 구간 반복이 해제되었습니다.", 0).show();
        }
    }
}
