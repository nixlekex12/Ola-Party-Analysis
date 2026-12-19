package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class ib implements ej {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final boolean d;

    public ib(long[] r9, long[] r10, long r11) {
        if (r9.length != r10.length) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        int r1 = r10.length;
        if (r1 <= 0) goto L9;
        boolean r2 = true;
    L10:
        this.d = r2;
        if (r2 == true) goto L13;
    L15:
        this.a = r9;
        this.b = r10;
    L16:
        this.c = r11;
        return;
    L13:
        if (r10[0] <= 0) goto L15;
        int r3 = r1 + 1;
        long[] r4 = new long[r3];
        this.a = r4;
        long[] r5 = new long[r3];
        this.b = r5;
        System.arraycopy(r9, 0, r4, 1, r1);
        System.arraycopy(r10, 0, r5, 1, r1);
        goto L16
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r9) {
        if (this.d == false) goto L5;
        int r0 = yp.b(this.b, r9, true, true);
        gj r2 = new gj(this.b[r0], this.a[r0]);
        if (r2.a == r9) goto L14;
        if (r0 == (this.b.length - 1)) goto L14;
        int r1 = r0 + 1;
        return new ej.a(r2, new gj(this.b[r1], this.a[r1]));
    L14:
        return new ej.a(r2);
    L5:
        return new ej.a(gj.c);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return this.d;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.c;
    }
}
