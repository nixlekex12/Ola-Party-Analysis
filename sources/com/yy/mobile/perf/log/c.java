package com.yy.mobile.perf.log;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static b a;

    static {
        a = new a();
    }

    public static void a(String r1, String r2, Object... r3) {
        a.d(r1, String.format(r2, r3), new Object[0]);
    }

    public static void b(String r1, String r2, Object... r3) {
        a.a(r1, String.format(r2, r3), new Object[0]);
    }
}
