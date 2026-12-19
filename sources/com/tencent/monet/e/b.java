package com.tencent.monet.e;

import com.tencent.monet.api.IMonetLogListener;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static boolean a = true;
    private static IMonetLogListener b;

    public static void a(int r1, String r2, String r3) {
        if (r1 == 2) goto L7;
        if (r1 == 3) goto L7;
    L10:
        if (r1 != 5) goto L19;
        r1 = 6;
    L19:
    L16:
        th = move-exception;
        th.toString();
        return;
    L13:
        if (b == null) goto L21;
        e(r1, r2, r3);     // Catch: Throwable -> L16
        return;
    L21:
        return;
    L7:
        if (a == true) goto L10;
    }

    public static void b(IMonetLogListener r0) {
        b = r0;
    }

    public static void c(String r1, String r2) {
        a(6, r1, r2);
    }

    public static void d(boolean r0) {
        a = r0;
    }

    private static void e(int r1, String r2, String r3) {
        if (r1 != 2) goto L5;
        b.v(r2, r3);
        return;
    L5:
        if (r1 != 3) goto L7;
        b.d(r2, r3);
        return;
    L7:
        if (r1 != 4) goto L9;
        b.i(r2, r3);
        return;
    L9:
        if (r1 != 5) goto L11;
        b.w(r2, r3);
        return;
    L11:
        if (r1 != 6) goto L23;
        b.e(r2, r3);
        return;
    }

    public static void f(String r1, String r2) {
        a(4, r1, r2);
    }

    public static void g(String r1, String r2) {
        a(5, r1, r2);
    }
}
