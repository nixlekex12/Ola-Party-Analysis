package com.yy.sdk.crashreport;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private static e a;

    static {
        a = new j();
    }

    public static void a(String r1, String r2) {
        a.d(r1, r2);
    }

    public static void b(String r1, String r2) {
        a.e(r1, r2);
    }

    public static void c(String r1, String r2, Throwable r3) {
        a.e(r1, r2, r3);
    }

    public static void d(String r1, String r2) {
        a.i(r1, r2);
    }

    public static void e(String r1, String r2, Throwable r3) {
        a.a(r1, r2, r3);
    }

    static void f(e r0) {
        if (r0 == null) goto L5;
        a = r0;
        return;
    }

    public static void g(String r1, String r2) {
        a.w(r1, r2);
    }

    public static void h(String r1, String r2, Throwable r3) {
        a.w(r1, r2, r3);
    }
}
