package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class jb implements hj {
    private final long a;
    private final mc b;
    private final mc c;
    private long d;

    public jb(long r1, long r3, long r5) {
        this.d = r1;
        this.a = r5;
        mc r2 = new mc();
        this.b = r2;
        mc r4 = new mc();
        this.c = r4;
        r2.a(0);
        r4.a(r3);
    }

    @Override // com.applovin.impl.hj
    public long a(long r3) {
        int r4 = yp.a(this.c, r3, true, true);
        return this.b.a(r4);
    }

    public void a(long r2, long r4) {
        if (c(r2) == false) goto L5;
        return;
    L5:
        this.b.a(r2);
        this.c.a(r4);
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r8) {
        int r0 = yp.a(this.b, r8, true, true);
        gj r2 = new gj(this.b.a(r0), this.c.a(r0));
        if (r2.a == r8) goto L10;
        if (r0 == (this.b.a() - 1)) goto L10;
        int r1 = r0 + 1;
        return new ej.a(r2, new gj(this.b.a(r1), this.c.a(r1)));
    L10:
        return new ej.a(r2);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.hj
    public long c() {
        return this.a;
    }

    public boolean c(long r5) {
        mc r0 = this.b;
        if ((r5 - r0.a(r0.a() - 1)) < 100000) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.d;
    }

    void d(long r1) {
        this.d = r1;
    }
}
