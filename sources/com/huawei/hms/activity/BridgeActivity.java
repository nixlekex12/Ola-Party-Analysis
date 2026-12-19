package com.huawei.hms.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.ui.SafeIntent;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.UIUtil;
import java.lang.reflect.InvocationTargetException;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class BridgeActivity extends Activity {
    public static final String EXTRA_DELEGATE_CLASS_NAME = "intent.extra.DELEGATE_CLASS_OBJECT";
    public static final String EXTRA_DELEGATE_UPDATE_INFO = "intent.extra.update.info";
    public static final String EXTRA_INTENT = "intent.extra.intent";
    public static final String EXTRA_IS_FULLSCREEN = "intent.extra.isfullscreen";
    public static final String EXTRA_RESULT = "intent.extra.RESULT";
    public static final int b = 0;
    public IBridgeActivityDelegate a;

    public class a implements View.OnApplyWindowInsetsListener {
        public final /* synthetic */ ViewGroup a;

        public a(BridgeActivity r1, ViewGroup r2) {
            this.a = r2;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View r8, WindowInsets r9) {
        L18:
            e = move-exception;
            HMSLog.e("BridgeActivity", "An exception occurred while reading: onApplyWindowInsets" + e.getMessage());
        L25:
            return r8.onApplyWindowInsets(r9);
        L5:
            Object r1 = Class.forName("com.huawei.android.view.WindowManagerEx$LayoutParamsEx").getMethod("getDisplaySideRegion", new Class[]{WindowInsets.class}).invoke(null, new Object[]{r9});     // Catch: IllegalAccessException -> L16 Throwable -> L18 ClassNotFoundException -> L20 InvocationTargetException -> L22
            if (r1 != null) goto L12;
            HMSLog.i("BridgeActivity", "sideRegion is null");     // Catch: IllegalAccessException -> L16 Throwable -> L18 ClassNotFoundException -> L20 InvocationTargetException -> L22
        L26:
            goto L25
        L12:
            Rect r2 = (Rect) Class.forName("com.huawei.android.view.DisplaySideRegionEx").getMethod("getSafeInsets", new Class[0]).invoke(r1, new Object[0]);     // Catch: IllegalAccessException -> L16 Throwable -> L18 ClassNotFoundException -> L20 InvocationTargetException -> L22
            ViewGroup r3 = this.a;     // Catch: IllegalAccessException -> L16 Throwable -> L18 ClassNotFoundException -> L20 InvocationTargetException -> L22
            if (r3 == null) goto L26;
            r3.setPadding(r2.left, 0, r2.right, 0);     // Catch: IllegalAccessException -> L16 Throwable -> L18 ClassNotFoundException -> L20 InvocationTargetException -> L22
            goto L26
        }
    }

    static {
        b = a("ro.build.hw_emui_api_level", 0);
    }

    public BridgeActivity() {
    }

    public static int a(String r7, int r8) {
        Class<?> r0 = Class.forName("android.os.SystemProperties");     // Catch: Throwable -> L7
        return ((Integer) r0.getDeclaredMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke(r0, new Object[]{r7, Integer.valueOf(r8)})).intValue();
    L7:
        HMSLog.e("BridgeActivity", "An exception occurred while reading: EMUI_SDK_INT");
        return r8;
    }

    public static void a(Window r6, boolean r7) {
    L10:
        e = move-exception;
        HMSLog.e("BridgeActivity", "In setHwFloating, Failed to call Window.setHwFloating()." + e.getMessage());
        return;
    L4:
        r6.getClass().getMethod("setHwFloating", new Class[]{Boolean.TYPE}).invoke(r6, new Object[]{Boolean.valueOf(r7)});     // Catch: InvocationTargetException -> L6 IllegalArgumentException -> L8 Throwable -> L10 NoSuchMethodException -> L12
    }

    public static Intent getIntentStartBridgeActivity(Activity r2, String r3) {
        Intent r0 = new Intent(r2, BridgeActivity.class);
        r0.putExtra(EXTRA_DELEGATE_CLASS_NAME, r3);
        r0.putExtra(EXTRA_IS_FULLSCREEN, UIUtil.isActivityFullscreen(r2));
        return r0;
    }

    public static Intent getIntentStartBridgeActivity(Context r2, String r3) {
        Intent r0 = new Intent(r2, BridgeActivity.class);
        r0.putExtra(EXTRA_DELEGATE_CLASS_NAME, r3);
        r0.putExtra(EXTRA_IS_FULLSCREEN, false);
        return r0;
    }

    public static void setFullScreenWindowLayoutInDisplayCutout(Window r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L7;
        WindowManager.LayoutParams r0 = r6.getAttributes();
        r0.layoutInDisplayCutoutMode = 1;
        r6.setAttributes(r0);
        r6.getDecorView().setSystemUiVisibility(1280);
        return;
    L7:
        WindowManager.LayoutParams r7 = r6.getAttributes();
        Class<?> r1 = Class.forName("com.huawei.android.view.LayoutParamsEx");     // Catch: Throwable -> L12
        Object r8 = r1.getConstructor(new Class[]{WindowManager.LayoutParams.class}).newInstance(new Object[]{r7});     // Catch: Throwable -> L12
        r1.getMethod("addHwFlags", new Class[]{Integer.TYPE}).invoke(r8, new Object[]{65536});     // Catch: Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12 Throwable -> L12
        return;
    L12:
        HMSLog.e("BridgeActivity", "com.huawei.android.view.LayoutParamsEx fail");
    }

    public final void a() {
        View r0 = getWindow().findViewById(R.id.content);
        if (r0 != null) goto L5;
    L26:
        HMSLog.e("BridgeActivity", "rootView is null or not ViewGroup");
        return;
    L5:
        if ((r0 instanceof ViewGroup) == false) goto L26;
        ViewGroup r1 = (ViewGroup) r0;
        WindowManager.LayoutParams r2 = getWindow().getAttributes();
        Class<?> r3 = Class.forName("com.huawei.android.view.WindowManagerEx$LayoutParamsEx");     // Catch: Throwable -> L12 InstantiationException -> L14 ClassCastException -> L16 InvocationTargetException -> L18 IllegalAccessException -> L20 NoSuchMethodException -> L22
        r3.getMethod("setDisplaySideMode", new Class[]{Integer.TYPE}).invoke(r3.getDeclaredConstructor(new Class[]{WindowManager.LayoutParams.class}).newInstance(new Object[]{r2}), new Object[]{1});     // Catch: Throwable -> L12 InstantiationException -> L14 ClassCastException -> L16 InvocationTargetException -> L18 IllegalAccessException -> L20 NoSuchMethodException -> L22
    L24:
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new a(this, r1));
        return;
    L12:
        e = move-exception;
        HMSLog.e("BridgeActivity", "An exception occurred while reading: setDisplaySideMode" + e.getMessage());
        goto L24
    }

    public final boolean b() {
        Intent r0 = getIntent();
        if (r0 != null) goto L8;
        String r1 = "In initialize, Must not pass in a null intent.";
    L5:
        HMSLog.e("BridgeActivity", r1);
        return false;
    L8:
        if (r0.getBooleanExtra(EXTRA_IS_FULLSCREEN, false) == false) goto L10;
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
    L10:
        String r2 = r0.getStringExtra(EXTRA_DELEGATE_CLASS_NAME);
        if (r2 != null) goto L30;
        r1 = "In initialize, Must not pass in a null or non class object.";
        goto L5
    L30:
        IBridgeActivityDelegate r3 = (IBridgeActivityDelegate) Class.forName(r2).asSubclass(IBridgeActivityDelegate.class).newInstance();     // Catch: ClassNotFoundException -> L20 IllegalAccessException -> L22 Throwable -> L24 ClassCastException -> L26
        this.a = r3;     // Catch: ClassNotFoundException -> L20 IllegalAccessException -> L22 Throwable -> L24 ClassCastException -> L26
        r3.onBridgeActivityCreate(this);     // Catch: RuntimeException -> L17
        return true;
    L17:
        e = e;
        StringBuilder r4 = new StringBuilder();
        String r5 = "Run time Exception.";
    L19:
        r4.append(r5);
        r4.append(e.getMessage());
        r1 = r4.toString();
    L24:
        e = e;
        r4 = new StringBuilder();
        r5 = "In initialize, Failed to create 'IUpdateWizard' instance.";
        goto L19
    }

    public final void c() {
        requestWindowFeature(1);     // Catch: Exception -> L5
    L7:
        Window r1 = getWindow();
        if (b < 9) goto L10;
        r1.addFlags(67108864);
        a(r1, true);
    L10:
        r1.getDecorView().setSystemUiVisibility(0);
        return;
    L5:
        e = move-exception;
        HMSLog.w("BridgeActivity", "requestWindowFeature " + e.getMessage());
        goto L7
    }

    @Override // android.app.Activity
    public void finish() {
        HMSLog.i("BridgeActivity", "Enter finish.");
        super.finish();
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent r0 = super.getIntent();
        if (r0 != null) goto L5;
        return r0;
    L5:
        return new SafeIntent(r0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int r2, int r3, Intent r4) {
        SafeIntent r0 = new SafeIntent(r4);
        super.onActivityResult(r2, r3, r0);
        IBridgeActivityDelegate r5 = this.a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.onBridgeActivityResult(r2, r3, r0) == false) goto L7;
        return;
    L7:
        if (isFinishing() == true) goto L12;
        setResult(r3, r0);
        finish();
        return;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r1) {
        super.onConfigurationChanged(r1);
        IBridgeActivityDelegate r2 = this.a;
        if (r2 == null) goto L6;
        r2.onBridgeConfigurationChanged();
        return;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r2) {
        super.onCreate(r2);
        HMSLog.i("BridgeActivity", "BridgeActivity onCreate");
        if (getIntent() != null) goto L5;
        return;
    L5:
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        c();
        a();
        if (ResourceLoaderUtil.getmContext() != null) goto L8;
        ResourceLoaderUtil.setmContext(getApplicationContext());
    L8:
        setFullScreenWindowLayoutInDisplayCutout(getWindow());
        if (b() == true) goto L12;
        setResult(1, null);
        finish();
        return;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IBridgeActivityDelegate r0 = this.a;
        if (r0 == null) goto L5;
        r0.onBridgeActivityDestroy();
    L5:
        HMSLog.i("BridgeActivity", "BridgeActivity onDestroy");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r2, KeyEvent r3) {
        IBridgeActivityDelegate r0 = this.a;
        if (r0 == null) goto L6;
        r0.onKeyUp(r2, r3);
    L6:
        return super.onKeyUp(r2, r3);
    }
}
