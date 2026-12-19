package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class so {
    public final mo a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public so(mo r5, long[] r6, int[] r7, int r8, long[] r9, int[] r10, long r11) {
        boolean r2 = false;
        if (r7.length != r9.length) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        if (r6.length != r9.length) goto L9;
        boolean r1 = true;
    L10:
        a1.a(r1);
        if (r10.length != r9.length) goto L13;
        r2 = true;
    L13:
        a1.a(r2);
        this.a = r5;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        this.b = r6.length;
        if (r10.length <= 0) goto L17;
        int r12 = r10.length - 1;
        r10[r12] = r10[r12] | 536870912;
        return;
    L17:
        return;
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public int a(long r4) {
        int r5 = yp.b(this.f, r4, true, false);
    L3:
        if (r5 < 0) goto L8;
        if ((this.g[r5] & 1) != 0) goto L6;
        r5 = r5 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    public int b(long r4) {
        int r5 = yp.a(this.f, r4, true, false);
    L4:
        if (r5 >= this.f.length) goto L9;
        if ((this.g[r5] & 1) != 0) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return -1;
    }
}
