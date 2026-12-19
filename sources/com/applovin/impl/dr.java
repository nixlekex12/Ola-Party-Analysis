package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class dr {
    private final byte[] a;
    private final int b;
    private int c;
    private int d;

    public dr(byte[] r1) {
        this.a = r1;
        this.b = r1.length;
    }

    private void a() {
        int r0 = this.c;
        if (r0 < 0) goto L10;
        int r1 = this.b;
        if (r0 < r1) goto L9;
        if (r0 != r1) goto L10;
        if (this.d != 0) goto L10;
    L9:
        boolean r2 = true;
    L11:
        a1.b(r2);
        return;
    L10:
        r2 = false;
        goto L11
    }

    public int a(int r7) {
        int r0 = this.c;
        int r1 = Math.min(r7, 8 - this.d);
        int r3 = r0 + 1;
        int r2 = ((this.a[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.d) & (255 >> (8 - r1));
    L3:
        if (r1 >= r7) goto L5;
        int r5 = r3 + 1;
        r2 = r2 | ((this.a[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r1);
        r1 = r1 + 8;
        r3 = r5;
        goto L3
    L5:
        int r4 = r2 & ((-1) >>> (32 - r7));
        b(r7);
        return r4;
    }

    public int b() {
        return (this.c * 8) + this.d;
    }

    public void b(int r4) {
        int r0 = r4 / 8;
        int r1 = this.c + r0;
        this.c = r1;
        int r2 = this.d + (r4 - (r0 * 8));
        this.d = r2;
        if (r2 <= 7) goto L5;
        this.c = r1 + 1;
        this.d = r2 - 8;
    L5:
        a();
    }

    public boolean c() {
        if ((((this.a[this.c] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.d) & 1) != 1) goto L5;
        boolean r0 = true;
    L6:
        b(1);
        return r0;
    L5:
        r0 = false;
        goto L6
    }
}
