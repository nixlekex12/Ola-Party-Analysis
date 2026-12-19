package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class mo {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final d9 f;
    public final int g;
    public final long[] h;
    public final long[] i;
    public final int j;
    private final no[] k;

    public mo(int r1, int r2, long r3, long r5, long r7, d9 r9, int r10, no[] r11, int r12, long[] r13, long[] r14) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r5;
        this.e = r7;
        this.f = r9;
        this.g = r10;
        this.k = r11;
        this.j = r12;
        this.h = r13;
        this.i = r14;
    }

    public no a(int r2) {
        no[] r0 = this.k;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0[r2];
    }
}
