package com.yy.mobile.http;

/* JADX INFO: loaded from: classes10.dex */
public class n {
    private static boolean a;

    static {
    }

    public static void a(String r0, Object... r1) {
        com.yy.base.logger.m.o();
    }

    public static void b(String r1, Object... r2) {
        com.yy.base.logger.m.d("HttpLog", r1, r2);
    }

    public static void c(Throwable r1, String r2, Object... r3) {
        com.yy.base.logger.m.c("HttpLog", r2, r1, r3);
    }

    public static void d(String r1, Object... r2) {
        com.yy.base.logger.m.l("HttpLog", r1, r2);
    }

    public static boolean e() {
        return com.yy.base.g.f;
    }

    public static void f(String r0, Object... r1) {
        if (a == false) goto L5;
        com.yy.base.logger.m.o();
        return;
    L5:
        com.yy.base.logger.m.p();
    }
}
