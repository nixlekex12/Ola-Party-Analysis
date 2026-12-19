package com.yy.hiyo.emotion.base.utils;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static long b;

    static {
        a = new a();
    }

    private a() {
    }

    public final boolean a() {
        long r0 = System.currentTimeMillis();
        if ((r0 - b) < 1000) goto L5;
        boolean r2 = false;
    L6:
        b = r0;
        return r2;
    L5:
        r2 = true;
        goto L6
    }
}
