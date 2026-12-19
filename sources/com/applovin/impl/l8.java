package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l8 {
    public static int a(j8 r3, byte[] r4, int r5, int r6) {
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L8;
        int r1 = r3.b(r4, r5 + r0, r6 - r0);
        if (r1 == (-1)) goto L8;
        r0 = r0 + r1;
    L8:
        return r0;
    }

    public static void a(boolean r0, String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw ah.a(r1, null);
    }

    public static boolean a(j8 r0, int r1) {
        r0.a(r1);     // Catch: EOFException -> L5
        return true;
    L5:
        return false;
    }

    public static boolean a(j8 r0, byte[] r1, int r2, int r3, boolean r4) {
        return r0.b(r1, r2, r3, r4);
    L4:
        e = move-exception;
        if (r4 == false) goto L8;
        return false;
    L8:
        throw e;
    }

    public static boolean b(j8 r0, byte[] r1, int r2, int r3) {
        r0.d(r1, r2, r3);     // Catch: EOFException -> L5
        return true;
    L5:
        return false;
    }
}
