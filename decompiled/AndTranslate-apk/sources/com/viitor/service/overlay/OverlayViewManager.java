package com.viitor.service.overlay;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import com.viitor.data.local.VocabularyEntity;
import com.viitor.pipeline.core.GlobalSubtitleRelay;
import com.viitor.pipeline.core.SubtitleData;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: OverlayViewManager.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001cH\u0002J\u0006\u0010#\u001a\u00020\u0015J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aH\u0002J\u0006\u0010'\u001a\u00020\u0015J\u0018\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\tR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/viitor/service/overlay/OverlayViewManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alphaSliderContainer", "Landroid/widget/LinearLayout;", "containerView", "lastData", "Lcom/viitor/pipeline/core/SubtitleData;", "origin1layerView", "Landroid/widget/TextView;", "pron3layerView", "settingsContainer", "subtitleContainer", "tras2layerView", "windowManager", "Landroid/view/WindowManager;", "buildAlphaSliderPanel", "buildDashboard", "buildSettingsContent", "", "parent", "createMiniButton", "Landroid/widget/Button;", "txt", "", TypedValues.Custom.S_COLOR, "", "onClick", "Lkotlin/Function0;", "createSubtitleTextView", "sz", "", "clr", "destroy", "highlightVocabWords", "", "text", "initOverlay", "setupTouchAndPinchZoom", "view", "Landroid/view/View;", "params", "Landroid/view/WindowManager$LayoutParams;", "updateSubtitles", "data", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes5.dex */
public final class OverlayViewManager {
    private static final String TAG = "OverlayViewManager";
    private LinearLayout alphaSliderContainer;
    private LinearLayout containerView;
    private final Context context;
    private SubtitleData lastData;
    private TextView origin1layerView;
    private TextView pron3layerView;
    private LinearLayout settingsContainer;
    private LinearLayout subtitleContainer;
    private TextView tras2layerView;
    private WindowManager windowManager;

    public OverlayViewManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void initOverlay() {
        Object systemService = this.context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        WindowManager.LayoutParams params = new WindowManager.LayoutParams((int) (displayMetrics.widthPixels * 0.9d), -2, 2038, 40, -3);
        params.gravity = 8388659;
        params.x = 50;
        params.y = 500;
        LinearLayout root = new LinearLayout(this.context);
        root.setOrientation(1);
        root.setBackgroundColor(Color.parseColor("#E62C2C2C"));
        root.setPadding(30, 20, 30, 20);
        root.setElevation(20.0f);
        this.containerView = root;
        setupTouchAndPinchZoom(root, params);
        LinearLayout dashboard = buildDashboard();
        this.alphaSliderContainer = buildAlphaSliderPanel();
        LinearLayout $this$initOverlay_u24lambda_u241 = new LinearLayout(this.context);
        $this$initOverlay_u24lambda_u241.setOrientation(1);
        this.subtitleContainer = $this$initOverlay_u24lambda_u241;
        LinearLayout $this$initOverlay_u24lambda_u242 = new LinearLayout(this.context);
        $this$initOverlay_u24lambda_u242.setOrientation(1);
        $this$initOverlay_u24lambda_u242.setVisibility(8);
        $this$initOverlay_u24lambda_u242.setPadding(20, 20, 20, 20);
        this.settingsContainer = $this$initOverlay_u24lambda_u242;
        final TextView $this$initOverlay_u24lambda_u245 = createSubtitleTextView(18.0f, -1);
        $this$initOverlay_u24lambda_u245.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        $this$initOverlay_u24lambda_u245.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.service.overlay.OverlayViewManager$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OverlayViewManager.initOverlay$lambda$5$lambda$4($this$initOverlay_u24lambda_u245, view);
            }
        });
        this.origin1layerView = $this$initOverlay_u24lambda_u245;
        TextView $this$initOverlay_u24lambda_u246 = createSubtitleTextView(18.0f, Color.parseColor("#FF4081"));
        $this$initOverlay_u24lambda_u246.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        $this$initOverlay_u24lambda_u246.setMaxLines(4);
        $this$initOverlay_u24lambda_u246.setEllipsize(TextUtils.TruncateAt.END);
        this.tras2layerView = $this$initOverlay_u24lambda_u246;
        TextView $this$initOverlay_u24lambda_u247 = createSubtitleTextView(16.0f, Color.parseColor("#FFD54F"));
        $this$initOverlay_u24lambda_u247.setMaxLines(2);
        $this$initOverlay_u24lambda_u247.setEllipsize(TextUtils.TruncateAt.END);
        this.pron3layerView = $this$initOverlay_u24lambda_u247;
        LinearLayout linearLayout = this.subtitleContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            linearLayout = null;
        }
        TextView textView = this.origin1layerView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("origin1layerView");
            textView = null;
        }
        linearLayout.addView(textView);
        LinearLayout linearLayout3 = this.subtitleContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            linearLayout3 = null;
        }
        TextView textView2 = this.tras2layerView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tras2layerView");
            textView2 = null;
        }
        linearLayout3.addView(textView2);
        LinearLayout linearLayout4 = this.subtitleContainer;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            linearLayout4 = null;
        }
        TextView textView3 = this.pron3layerView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pron3layerView");
            textView3 = null;
        }
        linearLayout4.addView(textView3);
        LinearLayout linearLayout5 = this.settingsContainer;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsContainer");
            linearLayout5 = null;
        }
        buildSettingsContent(linearLayout5);
        root.setAlpha(0.9f);
        root.addView(dashboard);
        LinearLayout linearLayout6 = this.alphaSliderContainer;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("alphaSliderContainer");
            linearLayout6 = null;
        }
        root.addView(linearLayout6);
        LinearLayout linearLayout7 = this.subtitleContainer;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
            linearLayout7 = null;
        }
        root.addView(linearLayout7);
        LinearLayout linearLayout8 = this.settingsContainer;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsContainer");
        } else {
            linearLayout2 = linearLayout8;
        }
        root.addView(linearLayout2);
        GlobalSubtitleRelay.INSTANCE.setOnVocabUpdated(new OverlayViewManager$initOverlay$6(this));
        try {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(root, params);
            }
            Log.i(TAG, "[STREAM] Premium Unified Overlay Dashboard Deployed");
        } catch (Exception e) {
            Log.e(TAG, "Fail overlay deploy", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initOverlay$lambda$5$lambda$4(TextView this_apply, View it) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        CharSequence text = this_apply.getText();
        Object obj = null;
        String currentText = text != null ? text.toString() : null;
        if (currentText == null) {
            currentText = "";
        }
        Iterable $this$firstOrNull$iv = GlobalSubtitleRelay.INSTANCE.getSavedVocabList();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            VocabularyEntity vocab = (VocabularyEntity) element$iv;
            if ((StringsKt.isBlank(vocab.getWord()) ^ true) && StringsKt.contains((CharSequence) currentText, (CharSequence) vocab.getWord(), true)) {
                obj = element$iv;
                break;
            }
        }
        VocabularyEntity matched = (VocabularyEntity) obj;
        if (matched != null) {
            Context context = this_apply.getContext();
            String word = matched.getWord();
            String tras2layer = matched.getTras2layer();
            if (tras2layer == null) {
                tras2layer = "의미 없음";
            }
            String origin1layer = matched.getOrigin1layer();
            if (origin1layer == null) {
                origin1layer = "문맥 없음";
            }
            Toast.makeText(context, "★ [보관 단어] " + word + " : " + tras2layer + "\n문맥: " + origin1layer, 1).show();
        }
    }

    private final CharSequence highlightVocabWords(String text) {
        if (!GlobalSubtitleRelay.INSTANCE.isVocabHighlightEnabled()) {
            return text;
        }
        Set savedWords = GlobalSubtitleRelay.INSTANCE.getSavedVocabWords();
        if (savedWords.isEmpty() || StringsKt.isBlank(text)) {
            return text;
        }
        SpannableString spannable = new SpannableString(text);
        for (String word : savedWords) {
            if (word.length() < 2) {
                String $this$any$iv = word;
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= $this$any$iv.length()) {
                        break;
                    }
                    char element$iv = $this$any$iv.charAt(i);
                    if (Character.isLetter(element$iv)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                }
            }
            int startIndex = StringsKt.indexOf$default((CharSequence) text, word, 0, true, 2, (Object) null);
            while (startIndex >= 0) {
                int endIndex = word.length() + startIndex;
                spannable.setSpan(new BackgroundColorSpan(Color.parseColor("#FFE57F")), startIndex, endIndex, 33);
                spannable.setSpan(new ForegroundColorSpan(Color.parseColor("#1B1B1B")), startIndex, endIndex, 33);
                spannable.setSpan(new StyleSpan(1), startIndex, endIndex, 33);
                startIndex = StringsKt.indexOf((CharSequence) text, word, endIndex, true);
            }
        }
        return spannable;
    }

    public final void updateSubtitles(SubtitleData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.lastData = data;
        TextView textView = this.origin1layerView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("origin1layerView");
            textView = null;
        }
        textView.setText(highlightVocabWords(data.getOrigin1layer()));
        TextView textView3 = this.tras2layerView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tras2layerView");
            textView3 = null;
        }
        textView3.setText(data.getTras2layer());
        TextView textView4 = this.pron3layerView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pron3layerView");
        } else {
            textView2 = textView4;
        }
        textView2.setText(data.getPron3layer());
        Log.d(TAG, "[OVERLAY] UI updated: origin=" + StringsKt.take(data.getOrigin1layer(), 20));
    }

    public final void destroy() {
        GlobalSubtitleRelay.INSTANCE.setOnVocabUpdated(null);
        LinearLayout it = this.containerView;
        if (it != null) {
            try {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(it);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                Integer.valueOf(Log.w(TAG, "Failed to remove overlay view", e));
            }
        }
        this.containerView = null;
    }

    private final void setupTouchAndPinchZoom(View view, final WindowManager.LayoutParams params) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.viitor.service.overlay.OverlayViewManager$setupTouchAndPinchZoom$1
            private float initialDistX;
            private float initialDistY;
            private int initialHeight;
            private float initialTouchX;
            private float initialTouchY;
            private int initialWidth;
            private int initialX;
            private int initialY;
            private boolean isScaling;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                WindowManager windowManager;
                LinearLayout linearLayout;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                switch (event.getActionMasked()) {
                    case 0:
                        this.initialX = params.x;
                        this.initialY = params.y;
                        this.initialTouchX = event.getRawX();
                        this.initialTouchY = event.getRawY();
                        this.isScaling = false;
                        return true;
                    case 1:
                    case 6:
                        this.isScaling = false;
                        return true;
                    case 2:
                        if (this.isScaling && event.getPointerCount() == 2) {
                            float currentDistX = Math.abs(event.getX(0) - event.getX(1));
                            float currentDistY = Math.abs(event.getY(0) - event.getY(1));
                            float f = this.initialDistX;
                            if (f > 10.0f) {
                                params.width = RangesKt.coerceIn((int) (this.initialWidth * (currentDistX / f)), 300, 2500);
                            }
                            float f2 = this.initialDistY;
                            if (f2 > 10.0f) {
                                params.height = RangesKt.coerceIn((int) (this.initialHeight * (currentDistY / f2)), 100, 2000);
                            }
                        } else if (!this.isScaling) {
                            params.x = this.initialX + ((int) (event.getRawX() - this.initialTouchX));
                            params.y = this.initialY + ((int) (event.getRawY() - this.initialTouchY));
                        }
                        windowManager = this.windowManager;
                        if (windowManager != null) {
                            linearLayout = this.containerView;
                            windowManager.updateViewLayout(linearLayout, params);
                        }
                        return true;
                    case 3:
                    case 4:
                    default:
                        return false;
                    case 5:
                        if (event.getPointerCount() == 2) {
                            this.initialWidth = params.width;
                            this.initialHeight = params.height > 0 ? params.height : v.getHeight();
                            this.initialDistX = Math.abs(event.getX(0) - event.getX(1));
                            this.initialDistY = Math.abs(event.getY(0) - event.getY(1));
                            this.isScaling = true;
                        }
                        return true;
                }
            }
        });
    }

    private final LinearLayout buildDashboard() {
        LinearLayout dashboard = new LinearLayout(this.context);
        dashboard.setOrientation(0);
        dashboard.setGravity(16);
        dashboard.setPadding(0, 0, 0, 10);
        LinearLayout leftGroup = new LinearLayout(this.context);
        leftGroup.setOrientation(0);
        leftGroup.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        leftGroup.setGravity(GravityCompat.START);
        LinearLayout rightGroup = new LinearLayout(this.context);
        rightGroup.setOrientation(0);
        rightGroup.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        rightGroup.setGravity(GravityCompat.END);
        Button $this$buildDashboard_u24lambda_u2413 = createMiniButton("H", Color.parseColor("#A0A0A0"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnHide$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                linearLayout = OverlayViewManager.this.alphaSliderContainer;
                LinearLayout linearLayout3 = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alphaSliderContainer");
                    linearLayout = null;
                }
                boolean isSliderVisible = linearLayout.getVisibility() == 0;
                linearLayout2 = OverlayViewManager.this.alphaSliderContainer;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("alphaSliderContainer");
                } else {
                    linearLayout3 = linearLayout2;
                }
                linearLayout3.setVisibility(isSliderVisible ? 8 : 0);
            }
        });
        $this$buildDashboard_u24lambda_u2413.setAlpha(0.6f);
        Button btnTrans = createMiniButton(ExifInterface.GPS_DIRECTION_TRUE, Color.parseColor("#FFD54F"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnTrans$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView;
                boolean newState = !GlobalSubtitleRelay.INSTANCE.isPron3LayerEnabled();
                GlobalSubtitleRelay.INSTANCE.setPron3LayerEnabled(newState);
                textView = OverlayViewManager.this.pron3layerView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pron3layerView");
                    textView = null;
                }
                textView.setVisibility(newState ? 0 : 8);
                Log.i("OverlayViewManager", "[SYNC] Pronunciation Enabled: " + newState);
            }
        });
        Button btnRepair = createMiniButton("🛠", Color.parseColor("#64B5F6"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnRepair$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GlobalSubtitleRelay.INSTANCE.requestRepair();
            }
        });
        Button btnPlayToggle = createMiniButton("⏯", Color.parseColor("#81C784"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnPlayToggle$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GlobalSubtitleRelay.INSTANCE.togglePlayback();
            }
        });
        Button btnSettings = createMiniButton("⚙", -1, new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnSettings$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LinearLayout linearLayout;
                LinearLayout linearLayout2;
                LinearLayout linearLayout3;
                LinearLayout linearLayout4;
                LinearLayout linearLayout5;
                LinearLayout linearLayout6;
                linearLayout = OverlayViewManager.this.settingsContainer;
                LinearLayout linearLayout7 = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsContainer");
                    linearLayout = null;
                }
                boolean isSettingsVisible = linearLayout.getVisibility() == 0;
                if (isSettingsVisible) {
                    linearLayout5 = OverlayViewManager.this.settingsContainer;
                    if (linearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsContainer");
                        linearLayout5 = null;
                    }
                    linearLayout5.setVisibility(8);
                    linearLayout6 = OverlayViewManager.this.subtitleContainer;
                    if (linearLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
                    } else {
                        linearLayout7 = linearLayout6;
                    }
                    linearLayout7.setVisibility(0);
                } else {
                    linearLayout2 = OverlayViewManager.this.settingsContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsContainer");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(0);
                    linearLayout3 = OverlayViewManager.this.subtitleContainer;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subtitleContainer");
                    } else {
                        linearLayout7 = linearLayout3;
                    }
                    linearLayout7.setVisibility(8);
                }
                linearLayout4 = OverlayViewManager.this.containerView;
                if (linearLayout4 != null) {
                    linearLayout4.requestLayout();
                }
            }
        });
        Button btnClose = createMiniButton("✕", Color.parseColor("#FF5252"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildDashboard$btnClose$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LinearLayout linearLayout;
                linearLayout = OverlayViewManager.this.containerView;
                if (linearLayout == null) {
                    return;
                }
                linearLayout.setVisibility(8);
            }
        });
        leftGroup.addView($this$buildDashboard_u24lambda_u2413);
        leftGroup.addView(btnTrans);
        rightGroup.addView(btnRepair);
        rightGroup.addView(btnPlayToggle);
        rightGroup.addView(btnSettings);
        rightGroup.addView(btnClose);
        dashboard.addView(leftGroup);
        dashboard.addView(rightGroup);
        return dashboard;
    }

    private final LinearLayout buildAlphaSliderPanel() {
        LinearLayout sliderContainer = new LinearLayout(this.context);
        sliderContainer.setOrientation(0);
        sliderContainer.setVisibility(8);
        sliderContainer.setGravity(16);
        sliderContainer.setPadding(10, 8, 10, 8);
        sliderContainer.setBackgroundColor(Color.parseColor("#33000000"));
        TextView $this$buildAlphaSliderPanel_u24lambda_u2415 = new TextView(this.context);
        $this$buildAlphaSliderPanel_u24lambda_u2415.setText("투명도");
        $this$buildAlphaSliderPanel_u24lambda_u2415.setTextColor(Color.parseColor("#A0A0A0"));
        $this$buildAlphaSliderPanel_u24lambda_u2415.setTextSize(11.0f);
        SeekBar $this$buildAlphaSliderPanel_u24lambda_u2416 = new SeekBar(this.context);
        $this$buildAlphaSliderPanel_u24lambda_u2416.setMax(100);
        $this$buildAlphaSliderPanel_u24lambda_u2416.setProgress(90);
        $this$buildAlphaSliderPanel_u24lambda_u2416.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        $this$buildAlphaSliderPanel_u24lambda_u2416.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.viitor.service.overlay.OverlayViewManager$buildAlphaSliderPanel$seekBar$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                LinearLayout linearLayout;
                Intrinsics.checkNotNullParameter(sb, "sb");
                if (fromUser) {
                    linearLayout = OverlayViewManager.this.containerView;
                    if (linearLayout != null) {
                        linearLayout.setAlpha(progress / 100.0f);
                    }
                    Log.d("OverlayViewManager", "[OVERLAY] Alpha set to " + progress + "%");
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb) {
                Intrinsics.checkNotNullParameter(sb, "sb");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb) {
                Intrinsics.checkNotNullParameter(sb, "sb");
            }
        });
        sliderContainer.addView($this$buildAlphaSliderPanel_u24lambda_u2415);
        sliderContainer.addView($this$buildAlphaSliderPanel_u24lambda_u2416);
        return sliderContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r12v7, types: [T, android.widget.Button] */
    private final void buildSettingsContent(LinearLayout parent) {
        Button button;
        final SharedPreferences prefs = this.context.getSharedPreferences("viitor_overlay_prefs", 0);
        String string = prefs.getString("translation_mode_code", "JA_KO");
        String savedModeCode = string != null ? string : "JA_KO";
        GlobalSubtitleRelay.TranslationMode initialMode = GlobalSubtitleRelay.TranslationMode.INSTANCE.fromCode(savedModeCode);
        GlobalSubtitleRelay.INSTANCE.setTranslationMode(initialMode);
        TextView $this$buildSettingsContent_u24lambda_u2417 = new TextView(this.context);
        $this$buildSettingsContent_u24lambda_u2417.setText("번역 모드 설정 (Translation Mode)");
        $this$buildSettingsContent_u24lambda_u2417.setTextColor(-1);
        $this$buildSettingsContent_u24lambda_u2417.setTextSize(13.0f);
        $this$buildSettingsContent_u24lambda_u2417.setTypeface(Typeface.DEFAULT_BOLD);
        $this$buildSettingsContent_u24lambda_u2417.setPadding(0, 0, 0, 10);
        LinearLayout modeLayout = new LinearLayout(this.context);
        modeLayout.setOrientation(1);
        modeLayout.setPadding(0, 0, 0, 16);
        final Ref.ObjectRef btnJaKo = new Ref.ObjectRef();
        final Ref.ObjectRef btnEnKo = new Ref.ObjectRef();
        ?? createMiniButton = createMiniButton("🇯🇵 일본어 ➔ 🇰🇷 한국어 (JA ➔ KO)", -1, new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildSettingsContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GlobalSubtitleRelay.INSTANCE.setTranslationMode(GlobalSubtitleRelay.TranslationMode.JA_TO_KO);
                prefs.edit().putString("translation_mode_code", "JA_KO").apply();
                OverlayViewManager.buildSettingsContent$updateModeButtons(btnJaKo, btnEnKo, GlobalSubtitleRelay.TranslationMode.JA_TO_KO);
                GlobalSubtitleRelay.INSTANCE.requestRepair();
                Log.i("OverlayViewManager", "[MODE] Set Translation Mode to JA -> KO");
            }
        });
        createMiniButton.setGravity(8388627);
        createMiniButton.setPadding(25, 12, 25, 12);
        btnJaKo.element = createMiniButton;
        ?? createMiniButton2 = createMiniButton("🇺🇸 영어 ➔ 🇰🇷 한국어 (EN ➔ KO)", -1, new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildSettingsContent$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GlobalSubtitleRelay.INSTANCE.setTranslationMode(GlobalSubtitleRelay.TranslationMode.EN_TO_KO);
                prefs.edit().putString("translation_mode_code", "EN_KO").apply();
                OverlayViewManager.buildSettingsContent$updateModeButtons(btnJaKo, btnEnKo, GlobalSubtitleRelay.TranslationMode.EN_TO_KO);
                GlobalSubtitleRelay.INSTANCE.requestRepair();
                Log.i("OverlayViewManager", "[MODE] Set Translation Mode to EN -> KO");
            }
        });
        createMiniButton2.setGravity(8388627);
        createMiniButton2.setPadding(25, 12, 25, 12);
        btnEnKo.element = createMiniButton2;
        buildSettingsContent$updateModeButtons(btnJaKo, btnEnKo, initialMode);
        Button button2 = null;
        if (btnJaKo.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("btnJaKo");
            button = null;
        } else {
            button = (Button) btnJaKo.element;
        }
        modeLayout.addView(button);
        if (btnEnKo.element == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("btnEnKo");
        } else {
            button2 = (Button) btnEnKo.element;
        }
        modeLayout.addView(button2);
        Switch $this$buildSettingsContent_u24lambda_u2422 = new Switch(this.context);
        $this$buildSettingsContent_u24lambda_u2422.setText("한국식 발음 표시");
        $this$buildSettingsContent_u24lambda_u2422.setTextColor(-1);
        $this$buildSettingsContent_u24lambda_u2422.setChecked(GlobalSubtitleRelay.INSTANCE.isPron3LayerEnabled());
        $this$buildSettingsContent_u24lambda_u2422.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.viitor.service.overlay.OverlayViewManager$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                OverlayViewManager.buildSettingsContent$lambda$22$lambda$21(OverlayViewManager.this, compoundButton, z);
            }
        });
        LinearLayout colorLayout = new LinearLayout(this.context);
        colorLayout.setOrientation(0);
        colorLayout.setPadding(0, 10, 0, 10);
        Button btnColorPnk = createMiniButton("COLOR-PINK", Color.parseColor("#FF4081"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildSettingsContent$btnColorPnk$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView;
                int color = Color.parseColor("#FF4081");
                textView = OverlayViewManager.this.tras2layerView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tras2layerView");
                    textView = null;
                }
                textView.setTextColor(color);
                GlobalSubtitleRelay.INSTANCE.setCurrentTras2LayerColor(color);
            }
        });
        Button btnColorWht = createMiniButton("COLOR-WHITE", -1, new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildSettingsContent$btnColorWht$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView;
                textView = OverlayViewManager.this.tras2layerView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tras2layerView");
                    textView = null;
                }
                textView.setTextColor(-1);
                GlobalSubtitleRelay.INSTANCE.setCurrentTras2LayerColor(-1);
            }
        });
        Button btnColorPnk2 = createMiniButton("ff4081", Color.parseColor("#FF4081"), new Function0<Unit>() { // from class: com.viitor.service.overlay.OverlayViewManager$buildSettingsContent$btnColorPnk2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                TextView textView;
                int color = Color.parseColor("#FF4081");
                textView = OverlayViewManager.this.tras2layerView;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tras2layerView");
                    textView = null;
                }
                textView.setTextColor(color);
                GlobalSubtitleRelay.INSTANCE.setCurrentTras2LayerColor(color);
            }
        });
        colorLayout.addView(btnColorPnk);
        colorLayout.addView(btnColorWht);
        colorLayout.addView(btnColorPnk2);
        boolean savedShadowPause = prefs.getBoolean("shadow_pause_enabled", false);
        if (savedShadowPause != GlobalSubtitleRelay.INSTANCE.getLoopConfig().getValue().getShadowPauseEnabled()) {
            GlobalSubtitleRelay.INSTANCE.toggleShadowPause();
        }
        Switch $this$buildSettingsContent_u24lambda_u2425 = new Switch(this.context);
        $this$buildSettingsContent_u24lambda_u2425.setText("섀도잉 1.5초 따라 말하기 일시정지");
        $this$buildSettingsContent_u24lambda_u2425.setTextColor(-1);
        $this$buildSettingsContent_u24lambda_u2425.setChecked(GlobalSubtitleRelay.INSTANCE.getLoopConfig().getValue().getShadowPauseEnabled());
        $this$buildSettingsContent_u24lambda_u2425.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.viitor.service.overlay.OverlayViewManager$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                OverlayViewManager.buildSettingsContent$lambda$25$lambda$24(prefs, compoundButton, z);
            }
        });
        parent.addView($this$buildSettingsContent_u24lambda_u2417);
        parent.addView(modeLayout);
        parent.addView($this$buildSettingsContent_u24lambda_u2422);
        parent.addView($this$buildSettingsContent_u24lambda_u2425);
        parent.addView(colorLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSettingsContent$updateModeButtons(Ref.ObjectRef<Button> objectRef, Ref.ObjectRef<Button> objectRef2, GlobalSubtitleRelay.TranslationMode currentMode) {
        Button button;
        Button button2;
        Button button3;
        Button button4;
        Button button5;
        Button button6;
        Button button7 = null;
        if (currentMode == GlobalSubtitleRelay.TranslationMode.JA_TO_KO) {
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnJaKo");
                button4 = null;
            } else {
                button4 = objectRef.element;
            }
            button4.setTextColor(Color.parseColor("#FF4081"));
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnJaKo");
                button5 = null;
            } else {
                button5 = objectRef.element;
            }
            button5.setBackgroundColor(Color.parseColor("#44FF4081"));
            if (objectRef2.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnEnKo");
                button6 = null;
            } else {
                button6 = objectRef2.element;
            }
            button6.setTextColor(Color.parseColor("#888888"));
            if (objectRef2.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnEnKo");
            } else {
                button7 = objectRef2.element;
            }
            button7.setBackgroundColor(Color.parseColor("#22FFFFFF"));
            return;
        }
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnJaKo");
            button = null;
        } else {
            button = objectRef.element;
        }
        button.setTextColor(Color.parseColor("#888888"));
        if (objectRef.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnJaKo");
            button2 = null;
        } else {
            button2 = objectRef.element;
        }
        button2.setBackgroundColor(Color.parseColor("#22FFFFFF"));
        if (objectRef2.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnEnKo");
            button3 = null;
        } else {
            button3 = objectRef2.element;
        }
        button3.setTextColor(Color.parseColor("#FF4081"));
        if (objectRef2.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnEnKo");
        } else {
            button7 = objectRef2.element;
        }
        button7.setBackgroundColor(Color.parseColor("#44FF4081"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSettingsContent$lambda$22$lambda$21(OverlayViewManager this$0, CompoundButton compoundButton, boolean isChecked) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.pron3layerView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pron3layerView");
            textView = null;
        }
        textView.setVisibility(isChecked ? 0 : 8);
        GlobalSubtitleRelay.INSTANCE.setPron3LayerEnabled(isChecked);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSettingsContent$lambda$25$lambda$24(SharedPreferences $prefs, CompoundButton compoundButton, boolean isChecked) {
        GlobalSubtitleRelay.LoopConfig cur = GlobalSubtitleRelay.INSTANCE.getLoopConfig().getValue();
        if (cur.getShadowPauseEnabled() != isChecked) {
            GlobalSubtitleRelay.INSTANCE.toggleShadowPause();
        }
        $prefs.edit().putBoolean("shadow_pause_enabled", isChecked).apply();
        Log.i(TAG, "[SHADOW-PAUSE] Toggled to " + isChecked);
    }

    private final Button createMiniButton(String txt, int color, final Function0<Unit> onClick) {
        Button $this$createMiniButton_u24lambda_u2428 = new Button(this.context);
        $this$createMiniButton_u24lambda_u2428.setText(txt);
        $this$createMiniButton_u24lambda_u2428.setTextColor(color);
        $this$createMiniButton_u24lambda_u2428.setTextSize(14.0f);
        $this$createMiniButton_u24lambda_u2428.setMinWidth(0);
        $this$createMiniButton_u24lambda_u2428.setMinHeight(0);
        $this$createMiniButton_u24lambda_u2428.setBackgroundColor(0);
        $this$createMiniButton_u24lambda_u2428.setPadding(15, 5, 15, 5);
        LinearLayout.LayoutParams $this$createMiniButton_u24lambda_u2428_u24lambda_u2426 = new LinearLayout.LayoutParams(-2, -2);
        $this$createMiniButton_u24lambda_u2428_u24lambda_u2426.setMarginStart(15);
        $this$createMiniButton_u24lambda_u2428.setLayoutParams($this$createMiniButton_u24lambda_u2428_u24lambda_u2426);
        $this$createMiniButton_u24lambda_u2428.setOnClickListener(new View.OnClickListener() { // from class: com.viitor.service.overlay.OverlayViewManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OverlayViewManager.createMiniButton$lambda$28$lambda$27(Function0.this, view);
            }
        });
        return $this$createMiniButton_u24lambda_u2428;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createMiniButton$lambda$28$lambda$27(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    private final TextView createSubtitleTextView(float sz, int clr) {
        TextView $this$createSubtitleTextView_u24lambda_u2429 = new TextView(this.context);
        $this$createSubtitleTextView_u24lambda_u2429.setTextSize(sz);
        $this$createSubtitleTextView_u24lambda_u2429.setTextColor(clr);
        $this$createSubtitleTextView_u24lambda_u2429.setPadding(0, 5, 0, 5);
        $this$createSubtitleTextView_u24lambda_u2429.setText("---");
        $this$createSubtitleTextView_u24lambda_u2429.setSingleLine(false);
        $this$createSubtitleTextView_u24lambda_u2429.setMaxLines(10);
        $this$createSubtitleTextView_u24lambda_u2429.setHorizontallyScrolling(false);
        return $this$createSubtitleTextView_u24lambda_u2429;
    }
}
