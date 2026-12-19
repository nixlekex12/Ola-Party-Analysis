package com.applovin.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    public static int a(int r0, int r1, int r2) {
        if (r0 < r1) goto L6;
        if (r0 >= r2) goto L6;
        return r0;
    L6:
        throw new IndexOutOfBoundsException();
    }

    public static Object a(Object r0) {
        r0.getClass();
        return r0;
    }

    public static Object a(Object r0, Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new IllegalStateException(String.valueOf(r1));
    }

    public static String a(String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        return r1;
    L6:
        throw new IllegalArgumentException();
    }

    public static void a(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void a(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    public static Object b(Object r0) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new IllegalStateException();
    }

    public static void b(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    public static void b(boolean r0, Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r1));
    }
}
