package com.yy.mobile.framework.revenuesdk.baseapi.log;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static CopyOnWriteArrayList<a> a;

    static {
        a = new CopyOnWriteArrayList();
    }

    public static void a(a r1) {
        a.add(r1);
    }

    public static void b(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().g(r2, r3);
        goto L6
    L10:
        return;
    }

    public static void c(Object r2, String r3, Object... r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().c(r2, r3, r4);
        goto L6
    L10:
        return;
    }

    public static void d(Object r2, String r3, Throwable r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().h(r2, r3, r4);
        goto L6
    L11:
        return;
    L8:
        Log.e(r2.toString(), r3, r4);
    }

    public static void e(Object r2, String r3, Object... r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().a(r2, r3, r4);
        goto L6
    L11:
        return;
    L8:
        Log.e(r2.toString(), String.format(r3, r4));
    }

    public static void f(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().b(r2, r3);
        goto L6
    L11:
        return;
    L8:
        Log.i(r2.toString(), r3);
    }

    public static void g(Object r2, String r3, Object... r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().f(r2, r3, r4);
        goto L6
    L11:
        return;
    L8:
        Log.i(r2.toString(), String.format(r3, r4));
    }

    public static void h(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().e(r2, r3);
        goto L6
    L11:
        return;
    L8:
        Log.w(r2.toString(), r3);
    }

    public static void i(Object r2, String r3, Object... r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<a> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().d(r2, r3, r4);
        goto L6
    L11:
        return;
    L8:
        Log.w(r2.toString(), String.format(r3, r4));
    }
}
