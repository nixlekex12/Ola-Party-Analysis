package com.yy.base.utils;

import android.app.Activity;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class a0 {

    class a implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ View b;

        a(Activity r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.c(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ View b;

        b(Context r1, View r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.d(this.a, this.b);
        }
    }

    public static void a(Activity r1) {
        View r0 = r1.getCurrentFocus();
        if (r0 == null) goto L6;
        b(r1, r0);
        return;
    }

    public static void b(Context r1, View r2) {
        if (r1 == null) goto L13;
        if (r2 != null) goto L11;
        return;
    L11:
        q1.i(r1).hideSoftInputFromWindow(r2.getWindowToken(), 0);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.a.c("ImeUtil", "hideIME", new Object[]{e});
        return;
    }

    public static boolean c(Activity r1, View r2) {
        if (r2 != null) goto L8;
        r2 = r1.getCurrentFocus();
        if (r2 != null) goto L8;
        return false;
    L8:
        return q1.i(r1).showSoftInput(r2, 2);
    }

    public static boolean d(Context r1, View r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return q1.i(r1).showSoftInput(r2, 0);
    }

    public static void e(Activity r2, View r3) {
        f(r2, r3, 140);
    }

    public static void f(Activity r1, View r2, long r3) {
        com.yy.base.f.j(new a(r1, r2), r3);
    }

    public static void g(Context r2, View r3) {
        h(r2, r3, 140);
    }

    public static void h(Context r1, View r2, long r3) {
        com.yy.base.f.j(new b(r1, r2), r3);
    }
}
