package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class u2 extends d2 {
    private final n5 n;
    private final yg o;
    private long p;
    private t2 q;
    private long r;

    public u2() {
        super(6);
        this.n = new n5(1);
        this.o = new yg();
    }

    private float[] a(ByteBuffer r4) {
        if (r4.remaining() == 16) goto L6;
        return null;
    L6:
        this.o.a(r4.array(), r4.limit());
        this.o.f(r4.arrayOffset() + 4);
        float[] r0 = new float[3];
        int r1 = 0;
    L7:
        if (r1 >= 3) goto L9;
        r0[r1] = Float.intBitsToFloat(this.o.m());
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    }

    private void z() {
        t2 r0 = this.q;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.applovin.impl.mi
    public int a(d9 r2) {
        if ("application/x-camera-motion".equals(r2.m) == false) goto L5;
        int r3 = 4;
    L7:
        return a00.a(r3);
    L5:
        r3 = 0;
        goto L7
    }

    @Override // com.applovin.impl.d2, com.applovin.impl.oh.b
    public void a(int r2, Object r3) {
        if (r2 != 8) goto L5;
        this.q = (t2) r3;
        return;
    L5:
        super.a(r2, r3);
    }

    @Override // com.applovin.impl.li
    public void a(long r5, long r7) {
    L3:
        if (j() == true) goto L20;
        if (this.r >= (100000 + r5)) goto L33;
        this.n.b();
        if (a(r(), this.n, 0) != (-4)) goto L34;
        if (this.n.e() == true) goto L35;
        n5 r8 = this.n;
        this.r = r8.f;
        if (this.q == null) goto L3;
        if (r8.d() == true) goto L3;
        this.n.g();
        float[] r9 = a((ByteBuffer) yp.a(this.n.c));
        if (r9 == null) goto L3;
        ((t2) yp.a(this.q)).a(this.r - this.p, r9);
        goto L3
    L35:
        return;
    L34:
        return;
    L33:
        return;
    }

    @Override // com.applovin.impl.d2
    protected void a(long r1, boolean r3) {
        this.r = Long.MIN_VALUE;
        z();
    }

    @Override // com.applovin.impl.d2
    protected void a(d9[] r1, long r2, long r4) {
        this.p = r4;
    }

    @Override // com.applovin.impl.li
    public boolean c() {
        return j();
    }

    @Override // com.applovin.impl.li
    public boolean d() {
        return true;
    }

    @Override // com.applovin.impl.li, com.applovin.impl.mi
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.applovin.impl.d2
    protected void v() {
        z();
    }
}
