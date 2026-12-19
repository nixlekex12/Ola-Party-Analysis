package com.yy.hiyo.channel.base;

/* JADX INFO: loaded from: classes6.dex */
public class e0 {
    public static boolean a(long r3) {
        if ((r3 & 64) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(long r3) {
        if ((r3 & 2) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean c(long r3) {
        if ((r3 & 1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d(long r5) {
        if ((4 & r5) > 0) goto L5;
    L7:
        return false;
    L5:
        if ((r5 & 8) != 0) goto L7;
        return true;
    }

    public static boolean e(long r3) {
        if ((r3 & 8) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean f(long r5) {
        if ((4 & r5) == 0) goto L5;
    L7:
        return false;
    L5:
        if ((r5 & 8) != 0) goto L7;
        return true;
    }

    public static boolean g(long r5) {
        if ((16 & r5) > 0) goto L5;
    L7:
        return false;
    L5:
        if ((r5 & 32) != 0) goto L7;
        return true;
    }

    public static boolean h(long r3) {
        if ((r3 & 32) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean i(long r5) {
        if ((16 & r5) == 0) goto L5;
    L7:
        return false;
    L5:
        if ((r5 & 32) != 0) goto L7;
        return true;
    }
}
