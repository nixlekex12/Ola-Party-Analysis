package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class PackageManagerCompat {
    private static final String TAG = "PackageUtils";
    private static final String VERSION = "5.0.10.302";
    private static String sAppVersion = "";

    static {
    }

    public PackageManagerCompat() {
    }

    public static String getAppPackageName(Context r3) {
        if (ContextHolder.getAppContext() == null) goto L6;
        r3 = ContextHolder.getAppContext();
    L6:
        PackageManager r1 = r3.getPackageManager();
        if (r1 != null) goto L13;
        return "";
    L13:
        return r1.getPackageInfo(r3.getPackageName(), 16384).packageName;
    L11:
        Logger.w(TAG, "Failed to get Package managers Package Info");
        return "";
    }

    public static String getAppVersion(Context r2) {
        if (TextUtils.isEmpty(sAppVersion) == true) goto L7;
        return sAppVersion;
    L7:
        if (ContextHolder.getAppContext() == null) goto L10;
        r2 = ContextHolder.getAppContext();
    L10:
        PackageManager r0 = r2.getPackageManager();
        if (r0 == null) goto L13;
        sAppVersion = String.valueOf(r0.getPackageInfo(r2.getPackageName(), 16384).versionCode);     // Catch: Throwable -> L16
    L18:
        return sAppVersion;
    L16:
        Logger.w(TAG, "Failed to get Package managers Package Info");
        goto L18
    L13:
        return sAppVersion;
    }

    private static Bundle getBundleFromApp(Context r3) {
        Bundle r0 = Bundle.EMPTY;
        if (ContextHolder.getAppContext() == null) goto L6;
        r3 = ContextHolder.getAppContext();
    L6:
        if (r3 != null) goto L8;
        return r0;
    L8:
        PackageManager r1 = r3.getPackageManager();
        if (r1 != null) goto L21;
        return r0;
    L21:
        ApplicationInfo r4 = r1.getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L16 PackageManager.NameNotFoundException -> L18
        if (r4 == null) goto L23;
        Bundle r5 = r4.metaData;     // Catch: Throwable -> L16 PackageManager.NameNotFoundException -> L18
        if (r5 != null) goto L25;
        return r0;
    L25:
        return r5;
    L23:
        return r0;
    L16:
        e = move-exception;
        Logger.w(TAG, "NameNotFoundException:", e);
        return r0;
    }

    private static Bundle getBundleFromKit(Context r2) {
        if (ContextHolder.getKitContext() == null) goto L7;
        r2 = ContextHolder.getKitContext();
    L7:
        if (r2 != null) goto L12;
        String r3 = "the kitContext is null";
    L9:
        Logger.v(TAG, r3);
        return Bundle.EMPTY;
    L12:
        if (r2.getApplicationInfo() != null) goto L14;
        r3 = "the kit applicationInfo is null";
        goto L9
    L14:
        Bundle r4 = r2.getApplicationInfo().metaData;
        if (r4 == null) goto L17;
        return r4;
    L17:
        return Bundle.EMPTY;
    }

    private static Bundle getBundleFromKitOrAPP(Context r2) {
        Bundle r0 = getBundleFromKit(r2);
        if (r0 == null) goto L7;
        if (r0.isEmpty() == true) goto L7;
        return r0;
    L7:
        return getBundleFromApp(r2);
    }

    public static String getMetaDataFromApp(Context r0, String r1, String r2) {
        Bundle r3 = getBundleFromApp(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getString(r1, r2);
    }

    public static String getMetaDataFromKit(Context r0, String r1, String r2) {
        Bundle r3 = getBundleFromKit(r0);     // Catch: RuntimeException -> L7
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getString(r1, r2);
    L7:
        Logger.v(TAG, "the kit metaData is runtimeException");
        return r2;
    }

    public static String getMetaDataFromKitOrApp(Context r0, String r1, String r2) {
        return getBundleFromKitOrAPP(r0).getString(r1, r2);
    }

    public static Map<String, String> getMetaDataMapFromKitOrApp(Context r5, String r6) {
        HashMap r0 = new HashMap();
        Bundle r1 = getBundleFromKitOrAPP(r5);
        Iterator<String> r7 = getBundleFromKitOrAPP(r5).keySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        String r2 = r7.next();
        if (r2.startsWith(r6) == false) goto L4;
        String r3 = r1.getString(r2);
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r0.put(r2.substring(r6.length()), r3);
        goto L4
    L11:
        return r0;
    }
}
