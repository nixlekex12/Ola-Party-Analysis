package com.pgl.ssdk;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class J {
    private static Method a;
    private static Method b;
    private static Method c;

    static {
        a = Class.class.getDeclaredMethod("forName", new Class[]{String.class});     // Catch: Throwable -> L11 Throwable -> L11
        b = Class.class.getDeclaredMethod("getDeclaredMethod", new Class[]{String.class, Class[].class});     // Catch: Throwable -> L11 Throwable -> L11
        c = Class.class.getDeclaredMethod("getDeclaredField", new Class[]{String.class});     // Catch: Throwable -> L11 Throwable -> L11
        return;
    }

    public static Object a(Object r3, Class r4, String r5, Object r6) {
        if (a() == true) goto L21;
    L11:
        Field r7 = null;
    L12:
        if (r7 != null) goto L14;
        return null;
    L14:
        r7.setAccessible(true);     // Catch: Throwable -> L16
        return r7.get(null);
    L21:
        r7 = (Field) c.invoke(r4, new Object[]{r5});     // Catch: Throwable -> L10
        r7.setAccessible(true);     // Catch: Throwable -> L9
    L23:
        return null;
    }

    public static Object a(Object r4, Class r5, String r6, Class[] r7, Object... r8) {
        if (a() == true) goto L19;
    L10:
        Method r9 = null;
    L11:
        if (r9 == null) goto L21;
        return r9.invoke(r4, r8);
    L21:
        return null;
    L19:
        r9 = (Method) b.invoke(r5, new Object[]{r6, r7});     // Catch: Throwable -> L9
        r9.setAccessible(true);     // Catch: Throwable -> L8
    L22:
        return null;
    }

    private static boolean a() {
        if (a != null) goto L5;
    L10:
        return false;
    L5:
        if (b == null) goto L10;
        if (c == null) goto L10;
        return true;
    }
}
