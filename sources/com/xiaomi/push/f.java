package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    static final int a = 0;
    static final int b = 0;
    static final int c = 0;
    static final int d = 0;

    static {
        a = a(1, 3);
        b = a(1, 4);
        c = a(2, 0);
        d = a(3, 2);
    }

    static int a(int r0) {
        return r0 & 7;
    }

    static int a(int r0, int r1) {
        return (r0 << 3) | r1;
    }

    public static int b(int r0) {
        return r0 >>> 3;
    }
}
