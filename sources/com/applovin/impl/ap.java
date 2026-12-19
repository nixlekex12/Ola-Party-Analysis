package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ap extends y1 {
    private int i;
    private int j;
    private boolean k;
    private int l;
    private byte[] m;
    private int n;
    private long o;

    public ap() {
        this.m = yp.f;
    }

    public void a(int r1, int r2) {
        this.i = r1;
        this.j = r2;
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r9) {
        int r0 = r9.position();
        int r1 = r9.limit();
        int r2 = r1 - r0;
        if (r2 != 0) goto L5;
        return;
    L5:
        int r3 = Math.min(r2, this.l);
        this.o += (long) (r3 / this.b.d);
        this.l -= r3;
        r9.position(r0 + r3);
        if (this.l <= 0) goto L8;
        return;
    L8:
        int r4 = r2 - r3;
        int r5 = (this.n + r4) - this.m.length;
        ByteBuffer r6 = a(r5);
        int r7 = yp.a(r5, 0, this.n);
        r6.put(this.m, 0, r7);
        int r8 = yp.a(r5 - r7, 0, r4);
        r9.limit(r9.position() + r8);
        r6.put(r9);
        r9.limit(r1);
        int r10 = r4 - r8;
        int r11 = this.n - r7;
        this.n = r11;
        byte[] r12 = this.m;
        System.arraycopy(r12, r7, r12, 0, r11);
        r9.get(this.m, this.n, r10);
        this.n += r10;
        r6.flip();
    }

    @Override // com.applovin.impl.y1
    public o1.a b(o1.a r3) {
        if (r3.c != 2) goto L12;
        this.k = true;
        if (this.i == 0) goto L7;
        return r3;
    L7:
        if (this.j == 0) goto L10;
        return r3;
    L10:
        return o1.a.e;
    L12:
        throw new o1.b(r3);
    }

    @Override // com.applovin.impl.y1, com.applovin.impl.o1
    public boolean c() {
        if (super.c() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.n != 0) goto L7;
        return true;
    }

    @Override // com.applovin.impl.y1, com.applovin.impl.o1
    public ByteBuffer d() {
        if (super.c() == false) goto L8;
        int r0 = this.n;
        if (r0 <= 0) goto L8;
        a(r0).put(this.m, 0, this.n).flip();
        this.n = 0;
    L8:
        return super.d();
    }

    @Override // com.applovin.impl.y1
    protected void g() {
        if (this.k == false) goto L5;
        this.k = false;
        int r0 = this.j;
        int r2 = this.b.d;
        this.m = new byte[r0 * r2];
        this.l = this.i * r2;
    L5:
        this.n = 0;
    }

    @Override // com.applovin.impl.y1
    protected void h() {
        if (this.k == false) goto L9;
        int r0 = this.n;
        if (r0 <= 0) goto L7;
        this.o += (long) (r0 / this.b.d);
    L7:
        this.n = 0;
        return;
    }

    @Override // com.applovin.impl.y1
    protected void i() {
        this.m = yp.f;
    }

    public long j() {
        return this.o;
    }

    public void k() {
        this.o = 0;
    }
}
