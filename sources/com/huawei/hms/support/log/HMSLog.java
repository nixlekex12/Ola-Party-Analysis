package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.huawei.hms.base.log.a;
import com.huawei.hms.base.log.d;

/* JADX INFO: loaded from: classes4.dex */
public class HMSLog {
    public static final a a = null;

    static {
        a = new a();
    }

    public HMSLog() {
    }

    public static String a(Context r3) {
        PackageManager r0 = r3.getPackageManager();
        if (r0 != null) goto L8;
    L6:
        return "HMS-[unknown-version]";
    L8:
        PackageInfo r4 = r0.getPackageInfo(r3.getPackageName(), 16384);     // Catch: Throwable -> L7
        return "HMS-" + r4.versionName + "(" + r4.versionCode + ")";
    }

    public static void d(String r2, String r3) {
        a.a(3, r2, r3);
    }

    public static void e(String r3, long r4, String r6) {
        a.a(6, r3, "[" + r4 + "] " + r6);
    }

    public static void e(String r3, long r4, String r6, Throwable r7) {
        a.b(6, r3, "[" + r4 + "] " + r6, r7);
    }

    public static void e(String r2, String r3) {
        a.a(6, r2, r3);
    }

    public static void e(String r2, String r3, Throwable r4) {
        a.b(6, r2, r3, r4);
    }

    public static void i(String r2, String r3) {
        a.a(4, r2, r3);
    }

    public static void init(Context r4, int r5, String r6) {
        a r0 = a;
        r0.a(r4, r5, r6);
        r0.a(r6, "============================================================================\n====== " + a(r4) + "\n============================================================================");
    }

    public static boolean isErrorEnable() {
        return a.a(6);
    }

    public static boolean isInfoEnable() {
        return a.a(4);
    }

    public static boolean isWarnEnable() {
        return a.a(5);
    }

    public static void setExtLogger(HMSExtLogger r1, boolean r2) throws IllegalArgumentException {
        if (r1 == null) goto L9;
        d r0 = new d(r1);
        a r3 = a;
        if (r2 == false) goto L6;
        r3.a(r0);
        return;
    L6:
        r3.a().a(r0);
        return;
    L9:
        throw new IllegalArgumentException("extLogger is not able to be null");
    }

    public static void w(String r2, String r3) {
        a.a(5, r2, r3);
    }
}
