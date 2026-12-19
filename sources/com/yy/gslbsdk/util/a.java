package com.yy.gslbsdk.util;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String a(String r3) {
        if (r3.equals("0") == false) goto L7;
        String r1 = String.valueOf(-999);     // Catch: Throwable -> L15
    L16:
        if (r3.equals("200") == false) goto L20;
        return "0";
    L20:
        return r1;
    L12:
        r3 = r1;
        goto L14
    L7:
        r1 = r3;
    L14:
        return r3;
    }

    private static String b() {
        if (TextUtils.isEmpty(c.b) == false) goto L6;
        return "GSLB";
    L6:
        return c.b;
    }

    private static void c(String r8, long r9, String r11, HashMap<String, String> r12) {
        com.yy.gslbsdk.c r0 = com.yy.gslbsdk.c.h();     // Catch: Throwable -> L8
        if (r0 == null) goto L11;
        com.joyy.apm.reporter.api.a r1 = r0.b();     // Catch: Throwable -> L8
        if (r1 == null) goto L12;
        String r13 = a(r11);     // Catch: Throwable -> L8
        r1.a(50601, r8, r9, r13, r12);     // Catch: Throwable -> L8
        e.a("ApmReportTools", "url = " + r8 + "/code = " + r13 + "/moreInfo=" + r12);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    L11:
        return;
    }

    public static void d(long r0, String r2) {
    }

    public static void e(long r2, String r4) {
        c(b() + "/android/dnsQuery", r2, r4, null);
    }

    public static void f(long r0, String r2) {
    }

    public static void g(long r2, String r4) {
        c(b() + "/android/httpLevel", r2, r4, null);
    }

    public static void h(long r2, String r4) {
        c(b() + "/android/srvQuery", r2, r4, null);
    }
}
