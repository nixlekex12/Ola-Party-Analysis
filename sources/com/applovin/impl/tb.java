package com.applovin.impl;

import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class tb implements i8 {
    private final yg a;
    private k8 b;
    private int c;
    private int d;
    private int e;
    private long f;
    private Cif g;
    private j8 h;
    private al i;
    private kf j;

    public tb() {
        this.a = new yg(6);
        this.f = -1;
    }

    private static Cif a(String r4, long r5) {
        if (r5 != (-1)) goto L5;
        return null;
    L5:
        hf r6 = is.a(r4);
        if (r6 != null) goto L9;
        return null;
    L9:
        return r6.a(r5);
    }

    private void a(we.b... r4) {
        ((k8) a1.a(this.b)).a(Segment.SHARE_MINIMUM, 4).a(new d9.b().b("image/jpeg").a(new we(r4)).a());
    }

    private void b() {
        a(new we.b[0]);
        ((k8) a1.a(this.b)).c();
        this.b.a(new ej.b(-9223372036854775807L));
        this.c = 6;
    }

    private void b(j8 r4) {
        this.a.d(2);
        r4.c(this.a.c(), 0, 2);
        r4.c(this.a.C() - 2);
    }

    private int c(j8 r4) {
        this.a.d(2);
        r4.c(this.a.c(), 0, 2);
        return this.a.C();
    }

    private void c() {
        a(new we.b[]{(we.b) a1.a(this.g)});
        this.c = 5;
    }

    private void d(j8 r5) {
        this.a.d(2);
        r5.d(this.a.c(), 0, 2);
        int r6 = this.a.C();
        this.d = r6;
        if (r6 != 65498) goto L10;
        if (this.f == (-1)) goto L8;
        int r7 = 4;
    L7:
        this.c = r7;
        return;
    L8:
        b();
        return;
    L10:
        if (r6 < 65488) goto L14;
        if (r6 > 65497) goto L14;
        return;
    L14:
        if (r6 == 65281) goto L19;
        r7 = 1;
        goto L7
    }

    private void e(j8 r5) {
        if (this.d != 65505) goto L13;
        yg r0 = new yg(this.e);
        r5.d(r0.c(), 0, this.e);
        if (this.g == null) goto L7;
    L14:
        this.c = 0;
        return;
    L7:
        if ("http://ns.adobe.com/xap/1.0/".equals(r0.t()) == false) goto L14;
        String r1 = r0.t();
        if (r1 == null) goto L14;
        Cif r6 = a(r1, r5.a());
        this.g = r6;
        if (r6 == null) goto L14;
        this.f = r6.d;
        goto L14
    L13:
        r5.a(this.e);
        goto L14
    }

    private void f(j8 r4) {
        this.a.d(2);
        r4.d(this.a.c(), 0, 2);
        this.e = this.a.C() - 2;
        this.c = 2;
    }

    private void g(j8 r5) {
        if (r5.b(this.a.c(), 0, 1, true) == true) goto L5;
    L4:
        b();
        return;
    L5:
        r5.b();
        if (this.j != null) goto L8;
        this.j = new kf();
    L8:
        al r0 = new al(r5, this.f);
        this.i = r0;
        if (this.j.a(r0) == false) goto L4;
        this.j.a(new bl(this.f, (k8) a1.a(this.b)));
        c();
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r8, qh r9) {
        int r0 = this.c;
        if (r0 != 0) goto L5;
        d(r8);
        return 0;
    L5:
        if (r0 != 1) goto L7;
        f(r8);
        return 0;
    L7:
        if (r0 != 2) goto L9;
        e(r8);
        return 0;
    L9:
        if (r0 != 4) goto L11;
        long r3 = r8.f();
        long r5 = this.f;
        if (r3 == r5) goto L31;
        r9.a = r5;
        return 1;
    L31:
        g(r8);
        return 0;
    L11:
        if (r0 == 5) goto L19;
        if (r0 != 6) goto L17;
        return -1;
    L17:
        throw new IllegalStateException();
    L19:
        if (this.i != null) goto L21;
    L22:
        this.h = r8;
        this.i = new al(r8, this.f);
    L23:
        int r10 = ((kf) a1.a(this.j)).a(this.i, r9);
        if (r10 != 1) goto L26;
        r9.a += this.f;
    L26:
        return r10;
    L21:
        if (r8 == this.h) goto L23;
        goto L22
    }

    @Override // com.applovin.impl.i8
    public void a() {
        kf r0 = this.j;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(long r4, long r6) {
        if (r4 != 0) goto L6;
        this.c = 0;
        this.j = null;
        return;
    L6:
        if (this.c != 5) goto L10;
        ((kf) a1.a(this.j)).a(r4, r6);
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.b = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r7) {
        if (c(r7) == 65496) goto L5;
        return false;
    L5:
        int r0 = c(r7);
        this.d = r0;
        if (r0 != 65504) goto L9;
        b(r7);
        this.d = c(r7);
    L9:
        if (this.d == 65505) goto L11;
        return false;
    L11:
        r7.c(2);
        this.a.d(6);
        r7.c(this.a.c(), 0, 6);
        if (this.a.y() == 1165519206) goto L14;
        return false;
    L14:
        if (this.a.C() != 0) goto L18;
        return true;
    L18:
        return false;
    }
}
