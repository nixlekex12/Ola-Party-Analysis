package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class xj extends y1 {
    private final long i;
    private final long j;
    private final short k;
    private int l;
    private boolean m;
    private byte[] n;
    private byte[] o;
    private int p;
    private int q;
    private int r;
    private boolean s;
    private long t;

    public xj() {
        this(150000, 20000, 1024);
    }

    public xj(long r2, long r4, short r6) {
        if (r4 > r2) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        this.i = r2;
        this.j = r4;
        this.k = r6;
        byte[] r3 = yp.f;
        this.n = r3;
        this.o = r3;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private int a(long r3) {
        return (int) ((r3 * ((long) this.b.a)) / 1000000);
    }

    private void a(ByteBuffer r5, byte[] r6, int r7) {
        int r0 = Math.min(r5.remaining(), this.r);
        int r1 = this.r - r0;
        System.arraycopy(r6, r7 - r1, this.o, 0, r1);
        r5.position(r5.limit() - r0);
        r5.get(this.o, r1, r0);
    }

    private void a(byte[] r3, int r4) {
        a(r4).put(r3, 0, r4).flip();
        if (r4 <= 0) goto L6;
        this.s = true;
        return;
    }

    private int b(ByteBuffer r4) {
        int r0 = r4.limit();
    L3:
        r0 = r0 - 2;
        if (r0 < r4.position()) goto L11;
        if (Math.abs(r4.getShort(r0)) <= this.k) goto L3;
        int r5 = this.l;
        return ((r0 / r5) * r5) + r5;
    L11:
        return r4.position();
    }

    private int c(ByteBuffer r4) {
        int r0 = r4.position();
    L4:
        if (r0 >= r4.limit()) goto L11;
        if (Math.abs(r4.getShort(r0)) > this.k) goto L7;
        r0 = r0 + 2;
        goto L4
    L7:
        int r5 = this.l;
        return r5 * (r0 / r5);
    L11:
        return r4.limit();
    }

    private void d(ByteBuffer r3) {
        int r0 = r3.remaining();
        a(r0).put(r3).flip();
        if (r0 <= 0) goto L6;
        this.s = true;
        return;
    }

    private void e(ByteBuffer r10) {
        int r0 = r10.limit();
        int r1 = c(r10);
        int r2 = r1 - r10.position();
        byte[] r3 = this.n;
        int r4 = r3.length;
        int r5 = this.q;
        int r6 = r4 - r5;
        if (r1 >= r0) goto L6;
        if (r2 >= r6) goto L6;
        a(r3, r5);
        this.q = 0;
        this.p = 0;
        return;
    L6:
        int r7 = Math.min(r2, r6);
        r10.limit(r10.position() + r7);
        r10.get(this.n, this.q, r7);
        int r8 = this.q + r7;
        this.q = r8;
        byte[] r9 = this.n;
        if (r8 == r9.length) goto L9;
    L13:
        r10.limit(r0);
        return;
    L9:
        if (this.s == false) goto L11;
        a(r9, this.r);
        this.t += (long) ((this.q - (this.r * 2)) / this.l);
    L12:
        a(r10, this.n, this.q);
        this.q = 0;
        this.p = 2;
        goto L13
    L11:
        this.t += (long) ((r8 - this.r) / this.l);
        goto L12
    }

    private void f(ByteBuffer r4) {
        int r0 = r4.limit();
        r4.limit(Math.min(r0, r4.position() + this.n.length));
        int r1 = b(r4);
        if (r1 != r4.position()) goto L5;
        this.p = 1;
    L6:
        r4.limit(r0);
        return;
    L5:
        r4.limit(r1);
        d(r4);
        goto L6
    }

    private void g(ByteBuffer r7) {
        int r0 = r7.limit();
        int r1 = c(r7);
        r7.limit(r1);
        this.t += (long) (r7.remaining() / this.l);
        a(r7, this.o, this.r);
        if (r1 >= r0) goto L6;
        a(this.o, this.r);
        this.p = 0;
        r7.limit(r0);
        return;
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r3) {
    L3:
        if (r3.hasRemaining() == false) goto L17;
        if (a() == true) goto L29;
        int r0 = this.p;
        if (r0 != 0) goto L9;
        f(r3);
        goto L3
    L9:
        if (r0 != 1) goto L11;
        e(r3);
        goto L3
    L11:
        if (r0 != 2) goto L14;
        g(r3);
        goto L3
    L14:
        throw new IllegalStateException();
    L29:
        return;
    }

    public void a(boolean r1) {
        this.m = r1;
    }

    @Override // com.applovin.impl.y1
    public o1.a b(o1.a r3) {
        if (r3.c != 2) goto L10;
        if (this.m == false) goto L8;
        return r3;
    L8:
        return o1.a.e;
    L10:
        throw new o1.b(r3);
    }

    @Override // com.applovin.impl.y1, com.applovin.impl.o1
    public boolean f() {
        return this.m;
    }

    @Override // com.applovin.impl.y1
    protected void g() {
        if (this.m == false) goto L10;
        this.l = this.b.d;
        int r0 = a(this.i) * this.l;
        if (this.n.length == r0) goto L7;
        this.n = new byte[r0];
    L7:
        int r1 = a(this.j) * this.l;
        this.r = r1;
        if (this.o.length == r1) goto L10;
        this.o = new byte[r1];
    L10:
        this.p = 0;
        this.t = 0;
        this.q = 0;
        this.s = false;
    }

    @Override // com.applovin.impl.y1
    protected void h() {
        int r0 = this.q;
        if (r0 <= 0) goto L6;
        a(this.n, r0);
    L6:
        if (this.s == true) goto L9;
        this.t += (long) (this.r / this.l);
        return;
    }

    @Override // com.applovin.impl.y1
    protected void i() {
        this.m = false;
        this.r = 0;
        byte[] r0 = yp.f;
        this.n = r0;
        this.o = r0;
    }

    public long j() {
        return this.t;
    }
}
