package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class sd {
    public final rd a;
    public final Object b;
    public final yi[] c;
    public boolean d;
    public boolean e;
    public ud f;
    public boolean g;
    private final boolean[] h;
    private final mi[] i;
    private final wo j;
    private final ae k;
    private sd l;
    private qo m;
    private xo n;
    private long o;

    public sd(mi[] r8, long r9, wo r11, n0 r12, ae r13, ud r14, xo r15) {
        this.i = r8;
        this.o = r9;
        this.j = r11;
        this.k = r13;
        wd.a r0 = r14.a;
        this.b = r0.a;
        this.f = r14;
        this.m = qo.d;
        this.n = r15;
        this.c = new yi[r8.length];
        this.h = new boolean[r8.length];
        this.a = a(r0, r13, r12, r14.b, r14.d);
    }

    private static rd a(wd.a r7, ae r8, n0 r9, long r10, long r12) {
        rd r1 = r8.a(r7, r9, r10);
        if (r12 != (-9223372036854775807L)) goto L5;
        return r1;
    L5:
        return new i3(r1, true, 0, r12);
    }

    private void a() {
        if (k() == true) goto L5;
        return;
    L5:
        int r0 = 0;
    L6:
        xo r1 = this.n;
        if (r0 >= r1.a) goto L13;
        boolean r2 = r1.a(r0);
        f8 r3 = this.n.c[r0];
        if (r2 == false) goto L12;
        if (r3 == null) goto L12;
        r3.f();
    L12:
        r0 = r0 + 1;
        goto L6
    }

    private static void a(ae r1, rd r2) {
    L7:
        e = move-exception;
        kc.a("MediaPeriodHolder", "Period release failed.", e);
        return;
    L3:
        if ((r2 instanceof i3) == false) goto L5;
        r2 = ((i3) r2).a;     // Catch: RuntimeException -> L7
    L5:
        r1.a(r2);     // Catch: RuntimeException -> L7
    }

    private void a(yi[] r4) {
        int r0 = 0;
    L3:
        mi[] r1 = this.i;
        if (r0 >= r1.length) goto L11;
        if (r1[r0].e() != (-2)) goto L10;
        if (this.n.a(r0) == false) goto L10;
        r4[r0] = new q7();
    L10:
        r0 = r0 + 1;
        goto L3
    }

    private void b() {
        if (k() == true) goto L5;
        return;
    L5:
        int r0 = 0;
    L6:
        xo r1 = this.n;
        if (r0 >= r1.a) goto L13;
        boolean r2 = r1.a(r0);
        f8 r3 = this.n.c[r0];
        if (r2 == false) goto L12;
        if (r3 == null) goto L12;
        r3.i();
    L12:
        r0 = r0 + 1;
        goto L6
    }

    private void b(yi[] r4) {
        int r0 = 0;
    L3:
        mi[] r1 = this.i;
        if (r0 >= r1.length) goto L9;
        if (r1[r0].e() != (-2)) goto L8;
        r4[r0] = null;
    L8:
        r0 = r0 + 1;
        goto L3
    }

    private boolean k() {
        if (this.l != null) goto L5;
        return true;
    L5:
        return false;
    }

    public long a(xo r8, long r9, boolean r11) {
        return a(r8, r9, r11, new boolean[this.i.length]);
    }

    public long a(xo r14, long r15, boolean r17, boolean[] r18) {
        int r3 = 0;
    L3:
        boolean r5 = true;
        if (r3 >= r14.a) goto L12;
        boolean[] r4 = this.h;
        if (r17 == false) goto L8;
    L10:
        r5 = false;
    L11:
        r4[r3] = r5;
        r3 = r3 + 1;
        goto L3
    L8:
        if (r14.a(this.n, r3) == false) goto L10;
    L12:
        b(this.c);
        a();
        this.n = r14;
        b();
        long r6 = this.a.a(r14.c, this.h, this.c, r18, r15);
        a(this.c);
        this.e = false;
        int r7 = 0;
    L13:
        yi[] r8 = this.c;
        if (r7 >= r8.length) goto L26;
        if (r8[r7] == null) goto L21;
        a1.b(r14.a(r7));
        if (this.i[r7].e() == (-2)) goto L25;
        this.e = true;
    L25:
        r7 = r7 + 1;
        goto L13
    L21:
        if (r14.c[r7] != null) goto L23;
        boolean r9 = true;
    L24:
        a1.b(r9);
        goto L25
    L23:
        r9 = false;
        goto L24
    L26:
        return r6;
    }

    public void a(float r7, go r8) {
        this.d = true;
        this.m = this.a.b();
        xo r9 = b(r7, r8);
        ud r10 = this.f;
        long r0 = r10.b;
        long r2 = r10.e;
        if (r2 != (-9223372036854775807L)) goto L5;
    L7:
        long r11 = a(r9, r0, false);
        long r1 = this.o;
        ud r3 = this.f;
        this.o = r1 + (r3.b - r11);
        this.f = r3.b(r11);
        return;
    L5:
        if (r0 < r2) goto L7;
        r0 = Math.max(0, r2 - 1);
        goto L7
    }

    public void a(long r2) {
        a1.b(k());
        long r3 = d(r2);
        this.a.b(r3);
    }

    public void a(sd r2) {
        if (r2 != this.l) goto L5;
        return;
    L5:
        a();
        this.l = r2;
        b();
    }

    public xo b(float r5, go r6) {
        xo r7 = this.j.a(this.i, h(), this.f.a, r6);
        f8[] r0 = r7.c;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        f8 r3 = r0[r2];
        if (r3 == null) goto L7;
        r3.a(r5);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r7;
    }

    public void b(long r2) {
        a1.b(k());
        if (this.d == false) goto L6;
        this.a.c(d(r2));
        return;
    }

    public long c() {
        if (this.d == true) goto L7;
        return this.f.b;
    L7:
        if (this.e == false) goto L9;
        long r3 = this.a.e();
    L11:
        if (r3 == Long.MIN_VALUE) goto L13;
        return r3;
    L13:
        return this.f.e;
    L9:
        r3 = Long.MIN_VALUE;
        goto L11
    }

    public void c(long r1) {
        this.o = r1;
    }

    public long d(long r3) {
        return r3 - f();
    }

    public sd d() {
        return this.l;
    }

    public long e() {
        if (this.d == true) goto L6;
        return 0;
    L6:
        return this.a.g();
    }

    public long e(long r3) {
        return r3 + f();
    }

    public long f() {
        return this.o;
    }

    public long g() {
        return this.f.b + this.o;
    }

    public qo h() {
        return this.m;
    }

    public xo i() {
        return this.n;
    }

    public boolean j() {
        if (this.d == true) goto L5;
    L9:
        return false;
    L5:
        if (this.e == true) goto L7;
    L8:
        return true;
    L7:
        if (this.a.e() != Long.MIN_VALUE) goto L9;
        goto L8
    }

    public void l() {
        a();
        a(this.k, this.a);
    }

    public void m() {
        rd r0 = this.a;
        if ((r0 instanceof i3) == false) goto L9;
        long r1 = this.f.d;
        if (r1 != (-9223372036854775807L)) goto L7;
        r1 = Long.MIN_VALUE;
    L7:
        ((i3) r0).a(0, r1);
        return;
    }
}
