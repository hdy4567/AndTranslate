package com.viitor;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.viitor.service.SubtitleCaptureService;
import com.viitor.ui.tab1_browser.BrowserFragment;
import com.viitor.ui.tab2_script.ScriptFragment;
import com.viitor.ui.tab3_words.WordsFragment;
import com.viitor.ui.tab4_lens.LensFragment;
import com.viitor.util.ResourceBroker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0016H\u0014J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/viitor/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "activeFragment", "Landroidx/fragment/app/Fragment;", "browserFragment", "Lcom/viitor/ui/tab1_browser/BrowserFragment;", "lensFragment", "Lcom/viitor/ui/tab4_lens/LensFragment;", "scriptFragment", "Lcom/viitor/ui/tab2_script/ScriptFragment;", "wordsFragment", "Lcom/viitor/ui/tab3_words/WordsFragment;", "checkAndRequestPermissions", "", "checkOverlayPermission", "navigateToTab", "index", "", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "startCoreService", "switchFragment", "nextFragment", "Companion", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes8.dex */
public final class MainActivity extends AppCompatActivity {
    private static final int PERMISSION_REQUEST_CODE = 2000;
    private Fragment activeFragment;
    private BrowserFragment browserFragment;
    private LensFragment lensFragment;
    private ScriptFragment scriptFragment;
    private WordsFragment wordsFragment;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        checkAndRequestPermissions();
        setContentView(ResourceBroker.INSTANCE.getLayoutMain());
        startCoreService();
        BottomNavigationView bottomNav = (BottomNavigationView) findViewById(ResourceBroker.INSTANCE.getIdBottomNav());
        Fragment findFragmentByTag = getSupportFragmentManager().findFragmentByTag("BROWSER");
        BrowserFragment browserFragment = null;
        BrowserFragment browserFragment2 = findFragmentByTag instanceof BrowserFragment ? (BrowserFragment) findFragmentByTag : null;
        if (browserFragment2 == null) {
            browserFragment2 = new BrowserFragment();
        }
        this.browserFragment = browserFragment2;
        Fragment findFragmentByTag2 = getSupportFragmentManager().findFragmentByTag("SCRIPT");
        ScriptFragment scriptFragment = findFragmentByTag2 instanceof ScriptFragment ? (ScriptFragment) findFragmentByTag2 : null;
        if (scriptFragment == null) {
            scriptFragment = new ScriptFragment();
        }
        this.scriptFragment = scriptFragment;
        Fragment findFragmentByTag3 = getSupportFragmentManager().findFragmentByTag("WORDS");
        WordsFragment wordsFragment = findFragmentByTag3 instanceof WordsFragment ? (WordsFragment) findFragmentByTag3 : null;
        if (wordsFragment == null) {
            wordsFragment = new WordsFragment();
        }
        this.wordsFragment = wordsFragment;
        Fragment findFragmentByTag4 = getSupportFragmentManager().findFragmentByTag("LENS");
        LensFragment lensFragment = findFragmentByTag4 instanceof LensFragment ? (LensFragment) findFragmentByTag4 : null;
        if (lensFragment == null) {
            lensFragment = new LensFragment();
        }
        this.lensFragment = lensFragment;
        if (savedInstanceState == null) {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            int idMainContainer = ResourceBroker.INSTANCE.getIdMainContainer();
            BrowserFragment browserFragment3 = this.browserFragment;
            if (browserFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("browserFragment");
                browserFragment3 = null;
            }
            beginTransaction.add(idMainContainer, browserFragment3, "BROWSER").commit();
            BrowserFragment browserFragment4 = this.browserFragment;
            if (browserFragment4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("browserFragment");
            } else {
                browserFragment = browserFragment4;
            }
            this.activeFragment = browserFragment;
        } else {
            String activeTag = savedInstanceState.getString("ACTIVE_TAG", "BROWSER");
            this.activeFragment = getSupportFragmentManager().findFragmentByTag(activeTag);
        }
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.viitor.MainActivity$$ExternalSyntheticLambda0
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                boolean onCreate$lambda$0;
                onCreate$lambda$0 = MainActivity.onCreate$lambda$0(MainActivity.this, menuItem);
                return onCreate$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0(MainActivity this$0, MenuItem item) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        Fragment fragment2 = null;
        if (itemId == ResourceBroker.INSTANCE.getNavBrowser()) {
            BrowserFragment browserFragment = this$0.browserFragment;
            if (browserFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("browserFragment");
            } else {
                fragment2 = browserFragment;
            }
            fragment = fragment2;
        } else if (itemId == ResourceBroker.INSTANCE.getNavScript()) {
            ScriptFragment scriptFragment = this$0.scriptFragment;
            if (scriptFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scriptFragment");
            } else {
                fragment2 = scriptFragment;
            }
            fragment = fragment2;
        } else if (itemId == ResourceBroker.INSTANCE.getNavWords()) {
            WordsFragment wordsFragment = this$0.wordsFragment;
            if (wordsFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wordsFragment");
            } else {
                fragment2 = wordsFragment;
            }
            fragment = fragment2;
        } else if (itemId == ResourceBroker.INSTANCE.getNavLens()) {
            LensFragment lensFragment = this$0.lensFragment;
            if (lensFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lensFragment");
            } else {
                fragment2 = lensFragment;
            }
            fragment = fragment2;
        } else {
            BrowserFragment browserFragment2 = this$0.browserFragment;
            if (browserFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("browserFragment");
            } else {
                fragment2 = browserFragment2;
            }
            fragment = fragment2;
        }
        Fragment nextFragment = fragment;
        this$0.switchFragment(nextFragment);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r0.canGoBack() == true) goto L14;
     */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBackPressed() {
        /*
            r5 = this;
            androidx.fragment.app.Fragment r0 = r5.activeFragment
            boolean r1 = r0 instanceof com.viitor.ui.tab1_browser.BrowserFragment
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L2f
            if (r0 == 0) goto L1d
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L1d
            com.viitor.util.ResourceBroker r1 = com.viitor.util.ResourceBroker.INSTANCE
            int r1 = r1.getIdWebView()
            android.view.View r0 = r0.findViewById(r1)
            android.webkit.WebView r0 = (android.webkit.WebView) r0
            goto L1e
        L1d:
            r0 = r2
        L1e:
            if (r0 == 0) goto L28
            boolean r1 = r0.canGoBack()
            r4 = 1
            if (r1 != r4) goto L28
            goto L29
        L28:
            r4 = r3
        L29:
            if (r4 == 0) goto L2f
            r0.goBack()
            return
        L2f:
            androidx.fragment.app.Fragment r0 = r5.activeFragment
            com.viitor.ui.tab1_browser.BrowserFragment r1 = r5.browserFragment
            if (r1 != 0) goto L3b
            java.lang.String r1 = "browserFragment"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L3c
        L3b:
            r2 = r1
        L3c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L46
            r5.navigateToTab(r3)
            return
        L46:
            super.onBackPressed()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.viitor.MainActivity.onBackPressed():void");
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Fragment fragment = this.activeFragment;
        String str = "BROWSER";
        if (!(fragment instanceof BrowserFragment)) {
            if (fragment instanceof ScriptFragment) {
                str = "SCRIPT";
            } else if (fragment instanceof WordsFragment) {
                str = "WORDS";
            } else if (fragment instanceof LensFragment) {
                str = "LENS";
            }
        }
        String tag = str;
        outState.putString("ACTIVE_TAG", tag);
    }

    public final void navigateToTab(int index) {
        int menuId;
        BottomNavigationView bottomNav = (BottomNavigationView) findViewById(ResourceBroker.INSTANCE.getIdBottomNav());
        switch (index) {
            case 0:
                menuId = ResourceBroker.INSTANCE.getNavBrowser();
                break;
            case 1:
                menuId = ResourceBroker.INSTANCE.getNavScript();
                break;
            case 2:
                menuId = ResourceBroker.INSTANCE.getNavWords();
                break;
            case 3:
                menuId = ResourceBroker.INSTANCE.getNavLens();
                break;
            default:
                menuId = ResourceBroker.INSTANCE.getNavBrowser();
                break;
        }
        bottomNav.setSelectedItemId(menuId);
    }

    private final void switchFragment(Fragment nextFragment) {
        String tag;
        if (Intrinsics.areEqual(this.activeFragment, nextFragment)) {
            return;
        }
        FragmentTransaction $this$switchFragment_u24lambda_u242 = getSupportFragmentManager().beginTransaction();
        Fragment it = this.activeFragment;
        if (it != null) {
            $this$switchFragment_u24lambda_u242.hide(it);
        }
        if (!nextFragment.isAdded()) {
            if (nextFragment instanceof BrowserFragment) {
                tag = "BROWSER";
            } else if (nextFragment instanceof ScriptFragment) {
                tag = "SCRIPT";
            } else if (nextFragment instanceof WordsFragment) {
                tag = "WORDS";
            } else {
                tag = nextFragment instanceof LensFragment ? "LENS" : null;
            }
            $this$switchFragment_u24lambda_u242.add(ResourceBroker.INSTANCE.getIdMainContainer(), nextFragment, tag);
        }
        $this$switchFragment_u24lambda_u242.show(nextFragment);
        $this$switchFragment_u24lambda_u242.commit();
        this.activeFragment = nextFragment;
    }

    private final void startCoreService() {
        Intent intent = new Intent(this, (Class<?>) SubtitleCaptureService.class);
        startForegroundService(intent);
    }

    private final void checkAndRequestPermissions() {
        List permissionsNeeded = new ArrayList();
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            permissionsNeeded.add("android.permission.CAMERA");
        }
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            permissionsNeeded.add("android.permission.POST_NOTIFICATIONS");
        }
        if (!permissionsNeeded.isEmpty()) {
            List $this$toTypedArray$iv = permissionsNeeded;
            ActivityCompat.requestPermissions(this, (String[]) $this$toTypedArray$iv.toArray(new String[0]), PERMISSION_REQUEST_CODE);
        }
        checkOverlayPermission();
    }

    private final void checkOverlayPermission() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "오버레이 권한이 필요합니다.", 1).show();
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        }
    }
}
