package com.yy.framework.core;

/* JADX INFO: loaded from: classes5.dex */
public class e0 {
    private static boolean a;

    static {
        a = com.yy.base.g.f;
    }

    public static void a(String r0) {
        e(r0);
    }

    public static void b(String r0, Throwable r1) {
        f(r0, r1);
    }

    public static void c(Object r1, String r2) {
        d(r1, true, r2);
    }

    public static void d(Object r0, boolean r1, String r2) {
        if (r1 == false) goto L6;
        if (r0 != null) goto L7;
        e(r2);
        return;
    L7:
        return;
    }

    private static void e(String r1) {
        f(r1, null);
    }

    private static void f(String r1, Throwable r2) {
        if (a == false) goto L9;
        if (r2 == null) goto L8;
        throw new AssertionError(r2);
    L8:
        throw new AssertionError(r1);
    L9:
        if (r2 != null) goto L12;
        r2 = new Throwable();
    L12:
        com.yy.base.logger.m.e(r1, r2);
    }
}
