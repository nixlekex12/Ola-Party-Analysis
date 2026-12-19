package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class cg {
    static Object a(Object r2, int r3) {
        if (r2 == null) goto L5;
        return r2;
    L5:
        throw new NullPointerException("at index " + r3);
    }

    static Object[] a(Object... r1) {
        return a(r1, r1.length);
    }

    static Object[] a(Object[] r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        a(r2[r0], r0);
        r0 = r0 + 1;
        goto L3
    L5:
        return r2;
    }

    public static Object[] b(Object[] r0, int r1) {
        return jh.a(r0, r1);
    }
}
