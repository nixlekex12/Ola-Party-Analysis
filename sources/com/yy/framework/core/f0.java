package com.yy.framework.core;

/* JADX INFO: loaded from: classes5.dex */
class f0 {
    private static boolean a;

    static {
        a = com.yy.base.a.b;
    }

    public static void a(boolean r1) {
        b(r1, true);
    }

    public static void b(boolean r1, boolean r2) {
        c(r1, r2, "beTrueIf assert fail");
    }

    public static void c(boolean r0, boolean r1, String r2) {
        if (r1 == false) goto L6;
        if (r0 == true) goto L7;
        h(r2);
        return;
    L7:
        return;
    }

    public static void d(String r0, Throwable r1) {
        i(r0, r1);
    }

    public static void e(Object r1) {
        f(r1, "notNull assert fail");
    }

    public static void f(Object r1, String r2) {
        g(r1, true, r2);
    }

    public static void g(Object r0, boolean r1, String r2) {
        if (r1 == false) goto L6;
        if (r0 != null) goto L7;
        h(r2);
        return;
    L7:
        return;
    }

    private static void h(String r1) {
        i(r1, null);
    }

    private static void i(String r1, Throwable r2) {
        if (a == false) goto L9;
        if (r2 == null) goto L8;
        throw new AssertionError(r2);
    L8:
        throw new AssertionError(r1);
    L9:
        if (r2 != null) goto L12;
        r2 = new Throwable();
    L12:
        com.yy.base.a.d(r1, r2);
    }
}
