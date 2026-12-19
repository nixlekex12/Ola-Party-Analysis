package com.tp.adx.common;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static Object b;
    public static Class<?> c;
    public static Method d;
    public static Method e;
    public static Method f;
    public static Method g;
    public final String a;

    static {
        Class<?> r0 = Class.forName("com.android.id.impl.IdProviderImpl");     // Catch: Throwable -> L4
        c = r0;     // Catch: Throwable -> L4
        b = r0.newInstance();     // Catch: Throwable -> L4
        d = c.getMethod("getUDID", new Class[]{Context.class});     // Catch: Throwable -> L4
        e = c.getMethod("getOAID", new Class[]{Context.class});     // Catch: Throwable -> L4
        f = c.getMethod("getVAID", new Class[]{Context.class});     // Catch: Throwable -> L4
        g = c.getMethod("getAAID", new Class[]{Context.class});     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    public s(Context r2) {
        a(r2, d);
        this.a = a(r2, e);
        a(r2, f);
        a(r2, g);
    }

    public static String a(Context r3, Method r4) {
        Object r0 = b;
        if (r0 == null) goto L16;
        if (r4 != null) goto L14;
        return null;
    L14:
        Object r5 = r4.invoke(r0, new Object[]{r3});     // Catch: Throwable -> L10
        if (r5 == null) goto L18;
        return (String) r5;
    L18:
        return null;
    L10:
        th = move-exception;
        th.printStackTrace();
        return null;
    L16:
        return null;
    }
}
