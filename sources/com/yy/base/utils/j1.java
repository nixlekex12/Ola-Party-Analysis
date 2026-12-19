package com.yy.base.utils;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes5.dex */
public class j1 {
    private static String a;
    protected static Toast b;
    private static long c;
    private static long d;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast r0 = j1.b;     // Catch: Exception -> L6
            if (r0 == null) goto L8;
            r0.cancel();     // Catch: Exception -> L6
        L8:
            j1.b = null;
            j1.a(null);
            j1.b(0);
            j1.c(0);
            return;
        L6:
            e = move-exception;
            com.yy.base.a.d("SingleToastUtil", e);
            goto L8
        }
    }

    static {
    }

    static /* bridge */ /* synthetic */ void a(String r0) {
        a = r0;
    }

    static /* bridge */ /* synthetic */ void b(long r0) {
        c = r0;
    }

    static /* bridge */ /* synthetic */ void c(long r0) {
        d = r0;
    }

    public static void d() {
        a r0 = new a();
        if (com.yy.base.f.o() == false) goto L5;
        r0.run();
        return;
    L5:
        com.yy.base.f.i(r0);
    }

    public static void e(Context r2, String r3) {
        f(r2, r3, 3000);
    }

    public static void f(Context r4, String r5, long r6) {
        if (p1.k(r5, a) == true) goto L5;
    L6:
        c = System.currentTimeMillis();
        a = r5;
        ToastUtils.q(r4, r5, 0);
        return;
    L5:
        if ((System.currentTimeMillis() - c) > r6) goto L6;
    }
}
