package com.tencent.component.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final b a = null;
    private static volatile b b;

    static class a implements b {
        a() {
        }

        @Override // com.tencent.component.utils.d.b
        public void flush() {
        }

        @Override // com.tencent.component.utils.d.b
        public void println(int r1, String r2, String r3) {
        }
    }

    public interface b {
        void flush();

        void println(int r1, String r2, String r3);
    }

    static {
        a r0 = new a();
        a = r0;
        b = r0;
    }

    d() {
    }

    public static void a(String r1, String r2) {
        i(3, r1, r2);
    }

    public static void b(String r1, String r2) {
        i(6, r1, r2);
    }

    public static void c(String r1, String r2, Throwable r3) {
        i(6, r1, r2 + '\n' + f(r3));
    }

    public static void d() {
        e().flush();
    }

    private static b e() {
        b r0 = b;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return a;
    }

    private static String f(Throwable r0) {
        return Log.getStackTraceString(r0);
    }

    public static void g(String r1, String r2) {
        i(4, r1, r2);
    }

    public static void h(String r1, String r2, Throwable r3) {
        i(4, r1, r2 + '\n' + f(r3));
    }

    public static void i(int r1, String r2, String r3) {
        e().println(r1, r2, r3);
    }

    public static void j(b r1) {
        monitor-enter(d.class);
        b = r1;     // Catch: Throwable -> L7
        monitor-exit(d.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void k(String r1, String r2) {
        i(2, r1, r2);
    }

    public static void l(String r1, String r2) {
        i(5, r1, r2);
    }

    public static void m(String r1, String r2, Throwable r3) {
        i(5, r1, r2 + '\n' + f(r3));
    }

    public static void n(String r1, Throwable r2) {
        i(5, r1, f(r2));
    }
}
