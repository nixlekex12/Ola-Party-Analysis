package com.platform.riskcontrol.sdk.core.utils;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static CopyOnWriteArrayList<b> a;

    static {
        a = new CopyOnWriteArrayList();
    }

    public static void a(b r1) {
        a.add(r1);
    }

    public static void b(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<b> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().g(r2, r3);
        goto L6
    L10:
        return;
    }

    public static void c(Object r2, String r3, Object... r4) {
        if (a.isEmpty() == true) goto L8;
        Iterator<b> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().a(r2, r3, r4);
        goto L6
    L11:
        return;
    L8:
        Log.e(r2.toString(), String.format(r3, r4));
    }

    public static void d(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<b> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().b(r2, r3);
        goto L6
    L11:
        return;
    L8:
        Log.i(r2.toString(), r3);
    }

    public static void e(Object r2, String r3) {
        if (a.isEmpty() == true) goto L8;
        Iterator<b> r0 = a.iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        r0.next().e(r2, r3);
        goto L6
    L11:
        return;
    L8:
        Log.w(r2.toString(), r3);
    }
}
