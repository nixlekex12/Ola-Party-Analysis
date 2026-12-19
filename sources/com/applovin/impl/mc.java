package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class mc {
    private int a;
    private long[] b;

    public mc() {
        this(32);
    }

    public mc(int r1) {
        this.b = new long[r1];
    }

    public int a() {
        return this.a;
    }

    public long a(int r4) {
        if (r4 < 0) goto L8;
        if (r4 >= this.a) goto L8;
        return this.b[r4];
    L8:
        throw new IndexOutOfBoundsException("Invalid index " + r4 + ", size is " + this.a);
    }

    public void a(long r4) {
        int r0 = this.a;
        long[] r1 = this.b;
        if (r0 != r1.length) goto L5;
        this.b = Arrays.copyOf(r1, r0 * 2);
    L5:
        long[] r2 = this.b;
        int r3 = this.a;
        this.a = r3 + 1;
        r2[r3] = r4;
    }

    public long[] b() {
        return Arrays.copyOf(this.b, this.a);
    }
}
