package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {
    private static final Thread a = null;

    static {
        a = Looper.getMainLooper().getThread();
    }

    public static void a(String r1, Object... r2) {
        a(null, r1, r2);
    }

    public static void a(Throwable r0) {
    }

    public static void a(Throwable r0, String r1, Object... r2) {
    }

    public static boolean a(Object r2) {
        return a(r2, "Null value not expected", new Object[0]);
    }

    public static boolean a(Object r0, String r1, Object... r2) {
        if (r0 == null) goto L4;
        boolean r3 = true;
    L6:
        return a(r3, r1, r2);
    L4:
        r3 = false;
        goto L6
    }

    public static boolean a(boolean r0, String r1, Object... r2) {
        if (r0 == true) goto L4;
        a(r1, r2);
    L4:
        return r0;
    }
}
