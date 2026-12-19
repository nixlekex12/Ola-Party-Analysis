package com.yy.mediaframework.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import com.yy.mediaframework.YYVideoSDK;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public class InfoUtil {
    public InfoUtil() {
    }

    public static String getAndroidId() {
        return Settings.Secure.getString(YYVideoSDK.getInstance().getAppContext().getContentResolver(), "android_id");
    }

    public static String getAppPackage() {
        return YYVideoSDK.getInstance().getAppContext().getPackageName();
    }

    public static String getAppVerCode() {
        Context r0 = YYVideoSDK.getInstance().getAppContext();
        int r2 = 0;
        r2 = r0.getPackageManager().getPackageInfo(getAppPackage(), 0).versionCode;     // Catch: PackageManager.NameNotFoundException -> L5
    L8:
        return r2 + "";
    L5:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "getAppVerCode exception:" + e.toString());
        goto L8
    }

    public static String getMacAddr() {
        Iterator r0 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();     // Catch: Exception -> L21
    L4:
        if (r0.hasNext() == false) goto L30;
        NetworkInterface r1 = (NetworkInterface) r0.next();     // Catch: Exception -> L21
        if (r1.getName().equalsIgnoreCase("wlan0") == false) goto L4;
        byte[] r2 = r1.getHardwareAddress();     // Catch: Exception -> L21
        if (r2 != null) goto L12;
        return "";
    L12:
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L21
        int r4 = r2.length;     // Catch: Exception -> L21
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L17;
        r3.append(String.format("%02X:", new Object[]{Byte.valueOf(r2[r5])}));     // Catch: Exception -> L21
        r5 = r5 + 1;     // Catch: Exception -> L21
        goto L14
    L17:
        if (r3.length() <= 0) goto L19;
        r3.deleteCharAt(r3.length() - 1);     // Catch: Exception -> L21
    L19:
        return r3.toString();
    L30:
        return "02:00:00:00:00:00";
    L21:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "exception:" + e.toString());
        return "02:00:00:00:00:00";
    }

    public static String getVersionName() {
        Context r0 = YYVideoSDK.getInstance().getAppContext();
        PackageInfo r2 = null;
        r2 = r0.getPackageManager().getPackageInfo(r0.getPackageName(), 0);     // Catch: PackageManager.NameNotFoundException -> L5
    L8:
        return r2.versionName;
    L5:
        e = move-exception;
        YMFLog.error(null, "[Util    ]", "getVersionName exception:" + e.toString());
        goto L8
    }
}
