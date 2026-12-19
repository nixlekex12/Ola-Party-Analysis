package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e3 implements ej {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public e3(int[] r3, long[] r4, long[] r5, long[] r6) {
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        int r7 = r3.length;
        this.a = r7;
        if (r7 <= 0) goto L5;
        int r8 = r7 - 1;
        this.f = r5[r8] + r6[r8];
        return;
    L5:
        this.f = 0;
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r8) {
        int r0 = c(r8);
        gj r1 = new gj(this.e[r0], this.c[r0]);
        if (r1.a >= r8) goto L10;
        if (r0 == (this.a - 1)) goto L10;
        int r2 = r0 + 1;
        return new ej.a(r1, new gj(this.e[r2], this.c[r2]));
    L10:
        return new ej.a(r1);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    public int c(long r3) {
        return yp.b(this.e, r3, true, true);
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
