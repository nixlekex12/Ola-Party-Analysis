package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    public Utils() {
    }

    public static String getAppName(Context r3) {
        int r0 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).applicationInfo.labelRes;     // Catch: Exception -> L4
        return r3.getResources().getString(r0);
    L4:
        e = move-exception;
        LogUtil.e(e);
        return "app";
    }

    public static String getPackageName(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).packageName;
    L4:
        e = move-exception;
        LogUtil.e(e);
        return "0";
    }

    public static String getString(int[] r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append((char) r4[r2]);
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static String getSystemProperties(String r6, String r7) {
        Class<?> r1 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L8 IllegalArgumentException -> L6
        goto L11
    L5:
        return (String) r1.getMethod("get", new Class[]{String.class, String.class}).invoke(r1, new Object[]{r6, r7});
    L6:
        e = move-exception;
        throw e;
    L11:
        return r7;
    }

    public static int getVersionCode(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionCode;
    L8:
        return 0;
    }

    public static int getVersionCode(Context r2, String r3) {
        return r2.getPackageManager().getPackageInfo(r3, 0).versionCode;
    L5:
        e = move-exception;
        LogUtil.d("getVersionCode--Exception:" + e.getMessage());
        return 0;
    }

    public static String getVersionName(Context r2) {
        return r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionName;
    L4:
        return "0";
    }

    public static String getVersionName(Context r1, String r2) {
        return r1.getPackageManager().getPackageInfo(r2, 0).versionName;
    L4:
        e = move-exception;
        LogUtil.d("getVersionName--Exception:" + e.getMessage());
        return null;
    }

    public static boolean isExistPackage(Context r1, String r2) {
        r1.getPackageManager().getPackageInfo(r2, 1);     // Catch: PackageManager.NameNotFoundException -> L4
        return true;
    L4:
        e = move-exception;
        LogUtil.e("isExistPackage NameNotFoundException:" + e.getMessage());
        return false;
    }

    public static boolean isSupportPush(Context r1, String r2, String r3) {
        ApplicationInfo r4 = r1.getPackageManager().getApplicationInfo(r2, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L4
    L7:
        if (r4 != null) goto L9;
    L12:
        return false;
    L9:
        if (r4.metaData.getBoolean(r3, false) == false) goto L12;
        return true;
    L4:
        e = move-exception;
        LogUtil.e("isSupportPush NameNotFoundException:" + e.getMessage());
        r4 = null;
        goto L7
    }

    public static int parseInt(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L10;
    L8:
        return -1;
    L10:
        return Integer.parseInt(r2);
    L6:
        e = move-exception;
        LogUtil.e("parseInt--NumberFormatException" + e.getMessage());
        goto L8
    }
}
