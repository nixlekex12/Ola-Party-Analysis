package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class IP {
    private static List<String> icD() {
        ArrayList r0 = new ArrayList();
        r0.add("android.permission.INTERNET");
        r0.add("android.permission.ACCESS_NETWORK_STATE");
        r0.add("android.permission.WAKE_LOCK");
        return r0;
    }

    public static void pvs() {
        Context r0 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.component.utils.Ju.Jd() == true) goto L8;
        return;
    L8:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "The pangolin sdk access, the environment is debug, the initial configuration detection starts");
        String r2 = r0.getPackageName();
        int r3 = r0.getApplicationInfo().targetSdkVersion;
        boolean r5 = false;
        boolean r6 = true;
        String[] r1 = r0.getPackageManager().getPackageInfo(r2, 4096).requestedPermissions;     // Catch: Throwable -> L35
        if (r1 != null) goto L12;
    L33:
        String r4 = "The uses-permission configuration in AndroidManifest.xml is missing, please refer to the access documentation";
    L22:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", r4);     // Catch: Throwable -> L35
    L54:
        int r7 = Build.VERSION.SDK_INT;     // Catch: Throwable -> L43
        if (r7 < 23) goto L41;
        if (r3 < 23) goto L41;
    L45:
        if (r6 == true) goto L47;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "You have not configured permission, please refer to the access documentation, otherwise it will affect the conversion");
    L47:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "End of pangolin sdk initial configuration test");
        return;
    L41:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "No adaptation required for dynamic permissions：target=" + r3 + "&phone=" + r7 + ", require=23");     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "The dynamic permission is abnormal. Please check and read the access document in detail： ", th);
        goto L45
    L12:
        if (r1.length <= 0) goto L33;
        List<String> r8 = icD();     // Catch: Throwable -> L35
        int r9 = r1.length;     // Catch: Throwable -> L35
        int r10 = 0;
    L14:
        if (r10 >= r9) goto L20;
        String r11 = r1[r10];     // Catch: Throwable -> L35
        if (r11 == null) goto L18;
        r8.remove(r11);     // Catch: Throwable -> L35
    L18:
        r10 = r10 + 1;     // Catch: Throwable -> L35
        goto L14
    L20:
        if (r8.isEmpty() == false) goto L23;
        r4 = "AndroidManifest.xml permissions configuration is normal";
        goto L22
    L23:
        Iterator<String> r12 = r8.iterator();     // Catch: Throwable -> L35
    L52:
    L31:
        th = th;
        r5 = r6;
    L37:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "The usage-permission configuration error in AndroidManifest.xml, please refer to the access documentation", th);
        r6 = r5;
        goto L54
    L25:
        if (r12.hasNext() == false) goto L54;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAdSdk-InitChecker", "    May be missing permissions：" + r12.next() + "，Please refer to the access documentation");     // Catch: Throwable -> L29
        r6 = false;
    L29:
        th = th;
    L35:
        th = th;
        r5 = true;
        goto L37
    }
}
