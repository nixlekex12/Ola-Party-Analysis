package com.pgl.ssdk;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    private static double a = -1.0d;

    public static String a(Context r8) {
        double r0 = a;
        double r2 = 0.0d;
        if (r0 < 0.0d) goto L12;
        int r9 = (int) r0;
    L6:
        return Integer.toString(r9);
    L12:
        Class<?> r1 = Class.forName("com.android.internal.os.PowerProfile");     // Catch: Throwable -> L11
        Object r10 = r1.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r8});     // Catch: Throwable -> L11
        Method r3 = r1.getDeclaredMethod("getAveragePower", new Class[]{String.class});     // Catch: Throwable -> L11
        r3.setAccessible(true);     // Catch: Throwable -> L11
        r2 = ((Double) r3.invoke(r10, new Object[]{"battery.capacity"})).doubleValue();     // Catch: Throwable -> L11
    L10:
        a = r2;
        r9 = (int) r2;
        goto L6
    }
}
