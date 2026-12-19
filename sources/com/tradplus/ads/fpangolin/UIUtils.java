package com.tradplus.ads.fpangolin;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.g1;
import androidx.core.view.p3;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public class UIUtils {
    public UIUtils() {
    }

    public static int dp2px(Context r0, float r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static float getHeight(Activity r2) {
        hideBottomUIMenu(r2);
        float r0 = getRealHeight(r2);
        if (hasNotchScreen(r2) == false) goto L6;
        r0 = r0 - getStatusBarHeight(r2);
    L6:
        return px2dip(r2, r0);
    }

    public static int getInt(String r5, Activity r6) {
        if (isMiui() == false) goto L19;
        Class<?> r7 = r6.getClassLoader().loadClass("android.os.SystemProperties");     // Catch: InvocationTargetException -> L6 Throwable -> L8 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        return ((Integer) r7.getMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke(r7, new Object[]{new String(r5), new Integer(0)})).intValue();
    L8:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L19:
        return 0;
    }

    public static String getKllkDecryptString(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String r0 = "KLLK";
        if (r3.contains("KLLK") == false) goto L9;
        String r1 = "OPPO";
    L12:
        return r3.replace(r0, r1);
    L9:
        r0 = "kllk";
        if (r3.contains("kllk") == false) goto L13;
        r1 = "oppo";
        goto L12
    L13:
        return "";
    }

    public static int getRealHeight(Context r3) {
        Display r4 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r0 = new DisplayMetrics();
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L5;
        r4.getRealMetrics(r0);
    L7:
        return r0.heightPixels;
    L5:
        r4.getMetrics(r0);
        goto L7
    }

    public static int getScreenHeightInPx(Context r0) {
        return r0.getResources().getDisplayMetrics().heightPixels;
    }

    public static int[] getScreenSize(Context r4) {
        int[] r0 = {0, 0};
        if (r4 != null) goto L5;
        return r0;
    L5:
        Display r5 = ((WindowManager) r4.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r1 = new DisplayMetrics();
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L8;
        r5.getRealMetrics(r1);
    L9:
        r0[0] = r1.widthPixels;
        r0[1] = r1.heightPixels;
        return r0;
    L8:
        r5.getMetrics(r1);
        goto L9
    }

    public static float getScreenWidthDp(Context r2) {
        float r0 = r2.getResources().getDisplayMetrics().density;
        float r3 = r2.getResources().getDisplayMetrics().widthPixels;
        if (r0 > 0.0f) goto L6;
        r0 = 1.0f;
    L6:
        return (r3 / r0) + 0.5f;
    }

    public static int getScreenWidthInPx(Context r0) {
        return r0.getResources().getDisplayMetrics().widthPixels;
    }

    public static float getStatusBarHeight(Context r4) {
        int r0 = r4.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (r0 > 0) goto L7;
        return 0.0f;
    L7:
        return r4.getApplicationContext().getResources().getDimensionPixelSize(r0);
    }

    public static boolean hasNotchAtHuawei(Context r3) {
        Class<?> r4 = r3.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");     // Catch: Throwable -> L5
        return ((Boolean) r4.getMethod("hasNotchInScreen", new Class[0]).invoke(r4, new Object[0])).booleanValue();
    L5:
        return false;
    }

    public static boolean hasNotchAtOPPO(Context r1) {
        String r0 = getKllkDecryptString("com.kllk.feature.screen.heteromorphism");
        return r1.getPackageManager().hasSystemFeature(r0);
    }

    public static boolean hasNotchAtVivo(Context r5) {
        Class<?> r6 = r5.getClassLoader().loadClass("android.util.FtFeature");     // Catch: Throwable -> L5
        return ((Boolean) r6.getMethod("isFeatureSupport", new Class[]{Integer.TYPE}).invoke(r6, new Object[]{32})).booleanValue();
    L5:
        return false;
    }

    public static boolean hasNotchScreen(Activity r2) {
        if (isAndroidPHasNotch(r2) == false) goto L5;
        return true;
    L5:
        if (getInt("ro.miui.notch", r2) != 1) goto L7;
        return true;
    L7:
        if (hasNotchAtHuawei(r2) == false) goto L9;
        return true;
    L9:
        if (hasNotchAtOPPO(r2) == false) goto L11;
        return true;
    L11:
        if (hasNotchAtVivo(r2) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public static void hideBottomUIMenu(Activity r3) {
        if (r3 != null) goto L13;
        return;
    L13:
        int r0 = PrivacyDataInfo.getInstance().getOSVersion();     // Catch: Throwable -> L11
        if (r0 <= 11) goto L8;
        if (r0 >= 19) goto L8;
        r3.getWindow().getDecorView().setSystemUiVisibility(8);     // Catch: Throwable -> L11
    L12:
        return;
    L8:
        if (r0 < 19) goto L12;
        r3.getWindow().getDecorView().setSystemUiVisibility(3842);     // Catch: Throwable -> L11
        r3.getWindow().addFlags(134217728);     // Catch: Throwable -> L11
    }

    public static boolean isAndroidPHasNotch(Activity r3) {
        if (PrivacyDataInfo.getInstance().getOSVersion() < 28) goto L14;
        DisplayCutout r0 = null;
        WindowInsets r4 = g1.a(r3.getWindow().getDecorView());     // Catch: Throwable -> L11
        if (r4 == null) goto L8;
        r0 = p3.a(r4);     // Catch: Throwable -> L11
    L8:
        if (r0 != null) goto L10;
        return false;
    L10:
        return true;
    L16:
        return false;
    L14:
        return false;
    }

    public static boolean isMiui() {
        Class.forName("miui.os.Build");     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static int px2dip(Context r1, float r2) {
        float r3 = r1.getResources().getDisplayMetrics().density;
        if (r3 > 0.0f) goto L6;
        r3 = 1.0f;
    L6:
        return (int) ((r2 / r3) + 0.5f);
    }

    public static void removeFromParent(View r2) {
        if (r2 == null) goto L7;
        ViewParent r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(r2);
        return;
    L8:
        return;
    }

    public static void setViewSize(View r1, int r2, int r3) {
        if ((r1.getParent() instanceof FrameLayout) == false) goto L7;
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r1.getLayoutParams();
        r0.width = r2;
        r0.height = r3;
        ViewGroup.LayoutParams r4 = r0;
    L5:
        r1.setLayoutParams(r4);
        r1.requestLayout();
        return;
    L7:
        if ((r1.getParent() instanceof RelativeLayout) == false) goto L10;
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        r5.width = r2;
        r5.height = r3;
        r4 = r5;
        goto L5
    L10:
        if ((r1.getParent() instanceof LinearLayout) == false) goto L13;
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) r1.getLayoutParams();
        r6.width = r2;
        r6.height = r3;
        r4 = r6;
        goto L5
    }
}
