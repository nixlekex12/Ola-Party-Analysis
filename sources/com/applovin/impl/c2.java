package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class c2 implements nh {
    protected final go.d a;

    protected c2() {
        this.a = new go.d();
    }

    private int J() {
        int r0 = m();
        if (r0 != 1) goto L6;
        return 0;
    L6:
        return r0;
    }

    private void b(long r6) {
        long r0 = getCurrentPosition() + r6;
        long r7 = getDuration();
        if (r7 == (-9223372036854775807L)) goto L5;
        r0 = Math.min(r0, r7);
    L5:
        a(Math.max(r0, 0));
    }

    @Override // com.applovin.impl.nh
    public final void B() {
        b(-F());
    }

    @Override // com.applovin.impl.nh
    public final void D() {
        if (n().c() == false) goto L5;
        return;
    L5:
        if (d() == true) goto L22;
        boolean r0 = L();
        if (N() == true) goto L10;
    L13:
        if (r0 == true) goto L15;
    L17:
        a(0);
        return;
    L15:
        if (getCurrentPosition() > q()) goto L17;
    L16:
        Q();
        return;
    L10:
        if (y() == true) goto L13;
        if (r0 == true) goto L16;
        return;
    }

    public final long G() {
        go r0 = n();
        if (r0.c() == false) goto L6;
        return -9223372036854775807L;
    L6:
        return r0.a(t(), this.a).d();
    }

    public final int H() {
        go r0 = n();
        if (r0.c() == false) goto L6;
        return -1;
    L6:
        return r0.a(t(), J(), r());
    }

    public final int I() {
        go r0 = n();
        if (r0.c() == false) goto L6;
        return -1;
    L6:
        return r0.b(t(), J(), r());
    }

    public final boolean K() {
        if (H() == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean L() {
        if (I() == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean M() {
        go r0 = n();
        if (r0.c() == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.a(t(), this.a).j == false) goto L7;
        return true;
    }

    public final boolean N() {
        go r0 = n();
        if (r0.c() == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.a(t(), this.a).e() == false) goto L7;
        return true;
    }

    public final void O() {
        c(t());
    }

    public final void P() {
        int r0 = H();
        if (r0 == (-1)) goto L6;
        c(r0);
        return;
    }

    public final void Q() {
        int r0 = I();
        if (r0 == (-1)) goto L6;
        c(r0);
        return;
    }

    protected nh.b a(nh.b r5) {
        boolean r1 = true;
        nh.b.a r6 = new nh.b.a().a(r5).a(3, !d());
        if (y() == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        nh.b.a r7 = r6.a(4, r0);
        if (L() == true) goto L11;
    L13:
        boolean r3 = false;
    L14:
        nh.b.a r8 = r7.a(5, r3);
        if (n().c() == false) goto L17;
    L25:
        boolean r4 = false;
    L26:
        nh.b.a r9 = r8.a(6, r4);
        if (K() == true) goto L29;
    L31:
        boolean r10 = false;
    L32:
        nh.b.a r11 = r9.a(7, r10);
        if (n().c() == false) goto L35;
    L43:
        boolean r12 = false;
    L44:
        nh.b.a r13 = r11.a(8, r12).a(9, !d());
        if (y() == true) goto L47;
    L49:
        boolean r14 = false;
    L50:
        nh.b.a r15 = r13.a(10, r14);
        if (y() == true) goto L53;
    L55:
        r1 = false;
    L57:
        return r15.a(11, r1).a();
    L53:
        if (d() == true) goto L55;
    L47:
        if (d() == true) goto L49;
        r14 = true;
        goto L50
    L35:
        if (K() == true) goto L41;
        if (N() == false) goto L43;
        if (M() == false) goto L43;
    L41:
        if (d() == true) goto L43;
        r12 = true;
        goto L44
    L29:
        if (d() == true) goto L31;
        r10 = true;
        goto L32
    L17:
        if (L() == true) goto L23;
        if (N() == false) goto L23;
        if (y() == false) goto L25;
    L23:
        if (d() == true) goto L25;
        r4 = true;
        goto L26
    L11:
        if (d() == true) goto L13;
        r3 = true;
        goto L14
    L5:
        if (d() == true) goto L7;
        r0 = true;
        goto L8
    }

    @Override // com.applovin.impl.nh
    public final void a(long r2) {
        a(t(), r2);
    }

    @Override // com.applovin.impl.nh
    public final boolean b(int r2) {
        return i().a(r2);
    }

    public final void c(int r3) {
        a(r3, -9223372036854775807L);
    }

    @Override // com.applovin.impl.nh
    public final boolean isPlaying() {
        if (o() == 3) goto L5;
    L9:
        return false;
    L5:
        if (l() == false) goto L9;
        if (j() != 0) goto L9;
        return true;
    }

    @Override // com.applovin.impl.nh
    public final void u() {
        if (n().c() == false) goto L5;
        return;
    L5:
        if (d() == false) goto L8;
        return;
    L8:
        if (K() == false) goto L11;
        P();
        return;
    L11:
        if (N() == true) goto L13;
        return;
    L13:
        if (M() == false) goto L19;
        O();
        return;
    }

    @Override // com.applovin.impl.nh
    public final void w() {
        b(e());
    }

    @Override // com.applovin.impl.nh
    public final boolean y() {
        go r0 = n();
        if (r0.c() == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.a(t(), this.a).i == false) goto L7;
        return true;
    }
}
