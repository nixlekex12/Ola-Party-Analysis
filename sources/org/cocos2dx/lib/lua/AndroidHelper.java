package org.cocos2dx.lib.lua;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Locale;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public final class AndroidHelper {
    private static String sAssetsPath = "";
    private static boolean sCompassEnabled;
    private static Context sContext;
    private static String sPackageName;
    private static WeakReference<Activity> sWeakActivity;

    static {
    }

    public AndroidHelper() {
    }

    public static void clear() {
        sAssetsPath = "";
        sPackageName = null;
        sContext = null;
    }

    public static String[] getAssetList(String r1) {
        AssetManager r0 = getAssetManager();
        if (r0 != null) goto L10;
    L8:
        return null;
    L10:
        return r0.list(r1);
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public static AssetManager getAssetManager() {
        return getContext().getAssets();
    }

    public static String getAssetsPath() {
        String r1 = "";
        if (sAssetsPath.equals("") == false) goto L14;
        String r0 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/obb/" + getCocos2dxPackageName();
        String[] r2 = new File(r0).list(new AnonymousClass1());
        if (r2 == null) goto L10;
        if (r2.length <= 0) goto L10;
        r1 = r0 + "/" + r2[0];
    L10:
        if (new File(r1).exists() == false) goto L12;
        sAssetsPath = r1;
        goto L14
    L12:
        sAssetsPath = getContext().getApplicationInfo().sourceDir;
    L14:
        return sAssetsPath;
    }

    public static String getAvailableMemory() {
        Context r0 = sContext;
        if (r0 != null) goto L11;
        return "getAvailableMemory: null activity";
    L11:
        ActivityManager r1 = (ActivityManager) r0.getSystemService("activity");     // Catch: Exception -> L8
        ActivityManager.MemoryInfo r2 = new ActivityManager.MemoryInfo();     // Catch: Exception -> L8
        r1.getMemoryInfo(r2);     // Catch: Exception -> L8
        return "AvailMemory: " + (r2.availMem / 1048576) + "MB ,IsLowMemory: " + r2.lowMemory;
    L8:
        e = move-exception;
        e.printStackTrace();
        return "getAvailableMemory: exception occur";
    }

    public static String getCocos2dxPackageName() {
        return sPackageName;
    }

    public static String getCocos2dxWritablePath() {
        return sContext.getFilesDir().getAbsolutePath();
    }

    public static boolean getCompassEnabled() {
        return sCompassEnabled;
    }

    public static Context getContext() {
        return sContext;
    }

    public static String getCurrentLanguage() {
        return Locale.getDefault().getLanguage();
    }

    public static int getDPI() {
        Activity r0 = sWeakActivity.get();
        if (r0 == null) goto L10;
        DisplayMetrics r1 = new DisplayMetrics();
        WindowManager r2 = r0.getWindowManager();
        if (r2 == null) goto L12;
        Display r3 = r2.getDefaultDisplay();
        if (r3 == null) goto L13;
        r3.getMetrics(r1);
        return (int) (r1.density * 160.0f);
    L13:
        return -1;
    L12:
        return -1;
    L10:
        return -1;
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static String getVersion() {
        return sContext.getPackageManager().getPackageInfo(sContext.getPackageName(), 0).versionName;
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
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

    public static void init(Activity r2) {
        Context r0 = r2.getApplicationContext();
        sWeakActivity = new WeakReference(r2);
        sContext = r0;
        sPackageName = r0.getApplicationInfo().packageName;
    }

    public static final boolean isAndroidEmulator() {
        Log.d("AndroidHelper", "model=" + Build.MODEL);
        String r0 = Build.PRODUCT;
        Log.d("AndroidHelper", "product=" + r0);
        boolean r2 = false;
        if (r0 != null) goto L5;
    L11:
        Log.d("AndroidHelper", "isEmulator=" + r2);
        return r2;
    L5:
        if (r0.equals("sdk") == false) goto L7;
    L10:
        r2 = true;
        goto L11
    L7:
        if (r0.contains("_sdk") == true) goto L10;
        if (r0.contains("sdk_") == false) goto L11;
        goto L10
    }

    public static void printMemoryUsage(String r9) {
        Runtime r0 = Runtime.getRuntime();     // Catch: Exception -> L4
        long r1 = (r0.totalMemory() - r0.freeMemory()) / 1048576;     // Catch: Exception -> L4
        long r5 = r0.maxMemory() / 1048576;     // Catch: Exception -> L4
        Log.i("AndroidHelper", r9 + "[MemoryInfo]" + getAvailableMemory());     // Catch: Exception -> L4
        Log.i("AndroidHelper", r9 + "[HeapInfo]Used heap: " + r1 + "MB, max heap size: " + r5 + "MB, available heap size: " + (r5 - r1) + "MB");     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public static void terminateProcess() {
        Process.killProcess(Process.myPid());
    }
}
