package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class x8 implements ej {
    private final y8 a;
    private final long b;

    public x8(y8 r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    private gj a(long r3, long r5) {
        return new gj((r3 * 1000000) / ((long) this.a.e), this.b + r5);
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r10) {
        a1.b(this.a.k);
        y8 r0 = this.a;
        y8.a r1 = r0.k;
        long[] r2 = r1.a;
        long[] r3 = r1.b;
        int r4 = yp.b(r2, r0.a(r10), true, false);
        long r5 = 0;
        if (r4 != (-1)) goto L5;
        long r7 = 0;
    L6:
        if (r4 == (-1)) goto L9;
        r5 = r3[r4];
    L9:
        gj r6 = a(r7, r5);
        if (r6.a == r10) goto L17;
        if (r4 == (r2.length - 1)) goto L17;
        int r8 = r4 + 1;
        return new ej.a(r6, a(r2[r8], r3[r8]));
    L17:
        return new ej.a(r6);
    L5:
        r7 = r2[r4];
        goto L6
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.a.b();
    }
}
