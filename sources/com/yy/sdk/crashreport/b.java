package com.yy.sdk.crashreport;

import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static final Object a = null;
    private static volatile String b;

    static {
        a = new Object();
    }

    public static String a() {
        if (b != null) goto L6;
        c(i.t());
    L6:
        return b;
    }

    public static void b() {
        b = null;
    }

    private static boolean c(String r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.length() == 0) goto L14;
        new File(r2).mkdirs();
        String r0 = File.separator;
        if (r2.endsWith(r0) == true) goto L10;
        r2 = r2 + r0;
    L10:
        b = r2;
        b += i.n() + ".syslog";
        f.d("CrashLog", "Log file path : " + b);
        return true;
    L14:
        return false;
    }

    public static void d(String r1, String r2) {
        e(r1, r2, true);
    }

    public static void e(String r0, String r1, boolean r2) {
        if (r2 == false) goto L9;
        f.d(r0, r1);
    L9:
        CrashHandler.writeSysLog(r1);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        f.c(r0, "writeSysLog error", th);
    }
}
