package com.applovin.impl;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
public abstract class kc {
    private static int a = 0;
    private static boolean b = true;

    static {
    }

    private static String a(String r2, Throwable r3) {
        String r4 = a(r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r2;
    L5:
        return r2 + "\n  " + r4.replace("\n", "\n  ") + '\n';
    }

    public static String a(Throwable r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (b(r2) == false) goto L10;
        return "UnknownHostException (no network)";
    L10:
        if (b == true) goto L14;
        return r2.getMessage();
    L14:
        return Log.getStackTraceString(r2).trim().replace("\t", "    ");
    }

    public static void a(String r0, String r1) {
    }

    public static void a(String r0, String r1, Throwable r2) {
        b(r0, a(r1, r2));
    }

    public static void b(String r2, String r3) {
        if (a > 3) goto L6;
        Log.e(r2, r3);
        return;
    }

    public static void b(String r0, String r1, Throwable r2) {
        c(r0, a(r1, r2));
    }

    private static boolean b(Throwable r1) {
    L2:
        if (r1 == null) goto L8;
        if ((r1 instanceof UnknownHostException) == true) goto L5;
        r1 = r1.getCause();
        goto L2
    L5:
        return true;
    L8:
        return false;
    }

    public static void c(String r2, String r3) {
        if (a > 1) goto L6;
        Log.i(r2, r3);
        return;
    }

    public static void c(String r0, String r1, Throwable r2) {
        d(r0, a(r1, r2));
    }

    public static void d(String r2, String r3) {
        if (a > 2) goto L6;
        Log.w(r2, r3);
        return;
    }
}
