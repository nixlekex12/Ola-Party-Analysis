package com.huawei.hms.android;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class SystemUtils {
    public SystemUtils() {
    }

    public static String a() {
        return getSystemProperties("ro.product.locale", "");
    }

    public static String b() {
        return getSystemProperties("ro.product.locale.region", "");
    }

    public static String getLocalCountry() {
        Locale r0 = Locale.getDefault();
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getCountry();
    }

    public static String getNetType(Context r1) {
        if (r1 == null) goto L10;
        ConnectivityManager r2 = (ConnectivityManager) r1.getSystemService("connectivity");
        if (r2 == null) goto L10;
        NetworkInfo r3 = r2.getActiveNetworkInfo();
        if (r3 == null) goto L10;
        if (r3.isAvailable() == false) goto L10;
        return r3.getTypeName();
    L10:
        return "";
    }

    public static String getSystemProperties(String r7, String r8) {
        Class<?> r1 = Class.forName("android.os.SystemProperties");     // Catch: Throwable -> L7
        return (String) r1.getDeclaredMethod("get", new Class[]{String.class, String.class}).invoke(r1, new Object[]{r7, r8});
    L7:
        HMSLog.e("SystemUtils", "An exception occurred while reading: getSystemProperties:" + r7);
        return r8;
    }

    public static boolean isChinaROM() {
        String r0 = b();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        String r1 = a();
        if (TextUtils.isEmpty(r1) == false) goto L9;
        String r2 = getLocalCountry();
        if (TextUtils.isEmpty(r2) == false) goto L13;
        return false;
    L13:
        return "cn".equalsIgnoreCase(r2);
    L9:
        return r1.toLowerCase(Locale.US).contains("cn");
    L5:
        return "cn".equalsIgnoreCase(r0);
    }

    public static boolean isEMUI() {
        StringBuilder r0 = new StringBuilder();
        r0.append("is Emui :");
        int r1 = HwBuildEx.VERSION.EMUI_SDK_INT;
        r0.append(r1);
        HMSLog.i("SystemUtils", r0.toString());
        if (r1 <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isSystemApp(Context r2, String r3) {
        PackageInfo r4 = r2.getPackageManager().getPackageInfo(r3, 16384);     // Catch: RuntimeException -> L5 PackageManager.NameNotFoundException -> L7
    L11:
        if (r4 != null) goto L13;
    L15:
        return false;
    L13:
        if ((r4.applicationInfo.flags & 1) <= 0) goto L15;
        return true;
    L7:
        e = e;
        StringBuilder r5 = new StringBuilder();
        String r1 = "isSystemApp Exception: ";
    L9:
        r5.append(r1);
        r5.append(e);
        HMSLog.e("SystemUtils", r5.toString());
        r4 = null;
    L5:
        e = e;
        r5 = new StringBuilder();
        r1 = "isSystemApp RuntimeException:";
        goto L9
    }

    public static boolean isTVDevice() {
        return getSystemProperties("ro.build.characteristics", "default").equalsIgnoreCase("tv");
    }
}
