package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class n4 implements ej {
    private final long a;
    private final long b;
    private final int c;
    private final long d;
    private final int e;
    private final long f;
    private final boolean g;

    public n4(long r2, long r4, int r6, int r7, boolean r8) {
        this.a = r2;
        this.b = r4;
        if (r7 != (-1)) goto L5;
        r7 = 1;
    L5:
        this.c = r7;
        this.e = r6;
        this.g = r8;
        if (r2 != (-1)) goto L8;
        this.d = -1;
        long r3 = -9223372036854775807L;
    L9:
        this.f = r3;
        return;
    L8:
        this.d = r2 - r4;
        r3 = a(r2, r4, r6);
        goto L9
    }

    private static long a(long r0, long r2, int r4) {
        return (Math.max(0, r0 - r2) * 8000000) / ((long) r4);
    }

    private long c(long r8) {
        long r9 = (r8 * ((long) this.e)) / 8000000;
        long r0 = this.c;
        long r10 = (r9 / r0) * r0;
        long r2 = this.d;
        if (r2 == (-1)) goto L6;
        r10 = Math.min(r10, r2 - r0);
    L6:
        return this.b + Math.max(r10, 0);
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r11) {
        if (this.d == (-1)) goto L5;
    L8:
        long r0 = c(r11);
        long r4 = d(r0);
        gj r6 = new gj(r4, r0);
        if (this.d == (-1)) goto L18;
        if (r4 >= r11) goto L18;
        long r1 = r0 + ((long) this.c);
        if (r1 >= this.a) goto L18;
        return new ej.a(r6, new gj(d(r1), r1));
    L18:
        return new ej.a(r6);
    L5:
        if (this.g == true) goto L8;
        return new ej.a(new gj(0, this.b));
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        if (this.d == (-1)) goto L5;
    L8:
        return true;
    L5:
        if (this.g == true) goto L8;
        return false;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.f;
    }

    public long d(long r4) {
        return a(r4, this.b, this.e);
    }
}
