package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class aq {
    private static final long[] d = null;
    private final byte[] a;
    private int b;
    private int c;

    static {
        d = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public aq() {
        this.a = new byte[8];
    }

    public static int a(int r6) {
        int r0 = 0;
    L3:
        long[] r1 = d;
        if (r0 >= r1.length) goto L8;
        long r2 = r1[r0] & ((long) r6);
        r0 = r0 + 1;
        if (r2 == 0) goto L3;
        return r0;
    L8:
        return -1;
    }

    public static long a(byte[] r6, int r7, boolean r8) {
        long r0 = ((long) r6[0]) & 255;
        if (r8 == false) goto L5;
        r0 = r0 & (~d[r7 - 1]);
    L5:
        int r9 = 1;
    L6:
        if (r9 >= r7) goto L8;
        r0 = (r0 << 8) | (((long) r6[r9]) & 255);
        r9 = r9 + 1;
        goto L6
    L8:
        return r0;
    }

    public int a() {
        return this.c;
    }

    public long a(j8 r4, boolean r5, boolean r6, int r7) {
        if (this.b == 0) goto L5;
    L13:
        int r8 = this.c;
        if (r8 <= r7) goto L17;
        this.b = 0;
        return -2;
    L17:
        if (r8 == 1) goto L19;
        r4.d(this.a, 1, r8 - 1);
    L19:
        this.b = 0;
        return a(this.a, this.c, r6);
    L5:
        if (r4.a(this.a, 0, 1, r5) == true) goto L8;
        return -1;
    L8:
        int r9 = a(this.a[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.c = r9;
        if (r9 == (-1)) goto L12;
        this.b = 1;
        goto L13
    L12:
        throw new IllegalStateException("No valid varint length mask found");
    }

    public void b() {
        this.b = 0;
        this.c = 0;
    }
}
