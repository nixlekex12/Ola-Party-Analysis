package org.cocos2dx.lib;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes11.dex */
public class Cocos2dxUtils {
    private static boolean sIsStrictModeEnabled;
    private static boolean sIsStrictModePaused;

    static {
    }

    public Cocos2dxUtils() {
    }

    public static boolean checkDeviceHasNavigationBar(Context r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        Resources r7 = r6.getResources();
        int r1 = r7.getIdentifier("config_showNavigationBar", "bool", "android");
        if (r1 <= 0) goto L8;
        boolean r8 = r7.getBoolean(r1);
    L22:
        Class<?> r2 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L18
        String r3 = (String) r2.getMethod("get", new Class[]{String.class}).invoke(r2, new Object[]{"qemu.hw.mainkeys"});     // Catch: Exception -> L18
        if ("1".equals(r3) == true) goto L24;
        if ("0".equals(r3) == false) goto L21;
        return true;
    L21:
        return r8;
    L24:
        return false;
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L21
    L8:
        r8 = false;
        goto L22
    }

    public static String getFileNameFromPath(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        return r1.substring(r1.lastIndexOf("/") + 1);
    }

    public static int getVirtualBarHeight(Context r8, boolean r9) {
        WindowManager r10 = (WindowManager) r8.getSystemService("window");
        Display r0 = r10.getDefaultDisplay();
        DisplayMetrics r1 = new DisplayMetrics();
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L5:
        Class.forName("android.view.Display").getMethod("getRealMetrics", new Class[]{DisplayMetrics.class}).invoke(r0, new Object[]{r1});     // Catch: Exception -> L10
        Point r2 = new Point();     // Catch: Exception -> L10
        r10.getDefaultDisplay().getSize(r2);     // Catch: Exception -> L10
        if (r9 == false) goto L8;
        int r11 = r1.widthPixels;     // Catch: Exception -> L10
        int r12 = r2.x;     // Catch: Exception -> L10
    L14:
        return r11 - r12;
    L8:
        r11 = r1.heightPixels;     // Catch: Exception -> L10
        r12 = r2.y;     // Catch: Exception -> L10
        goto L14
    }

    public static boolean hasNotch(Context r1) {
        if (hasNotchInHuawei(r1) == false) goto L5;
        return true;
    L5:
        if (hasNotchInOppo(r1) == false) goto L7;
        return true;
    L7:
        if (hasNotchInVivo(r1) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean hasNotchInHuawei(Context r3) {
        Class<?> r4 = r3.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");     // Catch: Exception -> L12
        if (r4 != null) goto L6;
        return false;
    L6:
        Method r1 = r4.getMethod("hasNotchInScreen", new Class[0]);     // Catch: Exception -> L12
        if (r1 == null) goto L18;
        Object r5 = r1.invoke(r4, new Object[0]);     // Catch: Exception -> L12
        if (r5 == null) goto L19;
        return ((Boolean) r5).booleanValue();
    L19:
        return false;
    L18:
        return false;
    L12:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static boolean hasNotchInOppo(Context r1) {
        return r1.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    L4:
        return false;
    }

    public static boolean hasNotchInVivo(Context r4) {
        Class<?> r5 = r4.getClassLoader().loadClass("android.util.FtFeature");     // Catch: Exception -> L12
        if (r5 != null) goto L6;
        return false;
    L6:
        Method r1 = r5.getMethod("isFeatureSupport", new Class[0]);     // Catch: Exception -> L12
        if (r1 == null) goto L18;
        Object r6 = r1.invoke(r5, new Object[]{32});     // Catch: Exception -> L12
        if (r6 == null) goto L19;
        return ((Boolean) r6).booleanValue();
    L19:
        return false;
    L18:
        return false;
    L12:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static void initStrictMode() {
        if (sIsStrictModeEnabled == false) goto L6;
        resumeStrictMode();
        return;
    L6:
        Log.d("Cocos2dxUtils", "initStrictMode ...");
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().penaltyDialog().build());
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().detectAll().penaltyLog().build());
        sIsStrictModeEnabled = true;
    }

    public static File newCacheFile(Context r3, String r4) {
        File r0 = new File(new File(r3.getCacheDir(), "gameEngineCache"), r4);
        if (r0.getParentFile().exists() == true) goto L5;
        r0.getParentFile().mkdirs();
    L5:
        return r0;
    }

    public static void pauseStrictMode() {
        if (sIsStrictModeEnabled == true) goto L6;
        return;
    L6:
        if (sIsStrictModePaused == false) goto L8;
        return;
    L8:
        Log.d("Cocos2dxUtils", "pauseStrictMode");
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitAll().build());
        sIsStrictModePaused = true;
    }

    public static void reLayoutChildren(View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.measure(View.MeasureSpec.makeMeasureSpec(r4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r4.getMeasuredHeight(), 1073741824));
        r4.layout(r4.getLeft(), r4.getTop(), r4.getRight(), r4.getBottom());
    }

    public static void resumeStrictMode() {
        if (sIsStrictModeEnabled == true) goto L6;
        return;
    L6:
        if (sIsStrictModePaused == true) goto L8;
        return;
    L8:
        Log.d("Cocos2dxUtils", "resumeStrictMode");
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().penaltyDialog().build());
        sIsStrictModePaused = false;
    }
}
