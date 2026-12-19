package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class c9 implements i8 {
    public static final m8 q = null;
    private final yg a;
    private final yg b;
    private final yg c;
    private final yg d;
    private final aj e;
    private k8 f;
    private int g;
    private boolean h;
    private long i;
    private int j;
    private int k;
    private int l;
    private long m;
    private boolean n;
    private r1 o;
    private zq p;

    static {
        q = new wv();
    }

    public c9() {
        this.a = new yg(4);
        this.b = new yg(9);
        this.c = new yg(11);
        this.d = new yg();
        this.e = new aj();
        this.g = 1;
    }

    private yg b(j8 r5) {
        if (this.l <= this.d.b()) goto L5;
        yg r0 = this.d;
        r0.a(new byte[Math.max(r0.b() * 2, this.l)], 0);
    L6:
        this.d.e(this.l);
        r5.d(this.d.c(), 0, this.l);
        return this.d;
    L5:
        this.d.f(0);
        goto L6
    }

    private void b() {
        if (this.n == true) goto L6;
        this.f.a(new ej.b(-9223372036854775807L));
        this.n = true;
        return;
    }

    private long c() {
        if (this.h == false) goto L6;
        return this.i + this.m;
    L6:
        if (this.e.a() != (-9223372036854775807L)) goto L9;
        return 0;
    L9:
        return this.m;
    }

    private boolean c(j8 r6) {
        boolean r1 = false;
        if (r6.a(this.b.c(), 0, 9, true) == true) goto L5;
        return false;
    L5:
        this.b.f(0);
        this.b.g(4);
        int r7 = this.b.w();
        if ((r7 & 4) == 0) goto L8;
        boolean r0 = true;
    L10:
        if ((r7 & 1) == 0) goto L12;
        r1 = true;
    L12:
        if (r0 == false) goto L17;
        if (this.o != null) goto L17;
        this.o = new r1(this.f.a(8, 1));
    L17:
        if (r1 == true) goto L19;
    L21:
        this.f.c();
        this.j = this.b.j() - 5;
        this.g = 2;
        return true;
    L19:
        if (this.p != null) goto L21;
        this.p = new zq(this.f.a(9, 2));
        goto L21
    L8:
        r0 = false;
        goto L10
    }

    private boolean d(j8 r10) {
        long r0 = c();
        int r2 = this.k;
        boolean r5 = false;
        if (r2 != 8) goto L10;
        if (this.o == null) goto L10;
        b();
        wl r3 = this.o;
    L7:
        r5 = r3.a(b(r10), r0);
    L8:
        boolean r11 = true;
    L23:
        if (this.h == true) goto L30;
        if (r5 == false) goto L30;
        this.h = true;
        if (this.e.a() != (-9223372036854775807L)) goto L28;
        long r1 = -this.m;
    L29:
        this.i = r1;
        goto L30
    L28:
        r1 = 0;
    L30:
        this.j = 4;
        this.g = 2;
        return r11;
    L10:
        if (r2 != 9) goto L15;
        if (this.p == null) goto L15;
        b();
        r3 = this.p;
    L15:
        if (r2 == 18) goto L17;
    L21:
        r10.a(this.l);
        r11 = false;
        goto L23
    L17:
        if (this.n == true) goto L21;
        r5 = this.e.a(b(r10), r0);
        long r4 = this.e.a();
        if (r4 == (-9223372036854775807L)) goto L8;
        this.f.a(new ib(this.e.b(), this.e.c(), r4));
        this.n = true;
        goto L8
    }

    private static /* synthetic */ i8[] d() {
        return new i8[]{new c9()};
    }

    private boolean e(j8 r7) {
        if (r7.a(this.c.c(), 0, 11, true) == true) goto L5;
        return false;
    L5:
        this.c.f(0);
        this.k = this.c.w();
        this.l = this.c.z();
        this.m = this.c.z();
        this.m = (((long) (this.c.w() << 24)) | this.m) * 1000;
        this.c.g(3);
        this.g = 4;
        return true;
    }

    public static /* synthetic */ i8[] e() {
        return d();
    }

    private void f(j8 r2) {
        r2.a(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r3, qh r4) {
        a1.b(this.f);
    L3:
        int r5 = this.g;
        if (r5 != 1) goto L6;
        if (c(r3) == true) goto L3;
        return -1;
    L6:
        if (r5 != 2) goto L8;
        f(r3);
        goto L3
    L8:
        if (r5 != 3) goto L10;
        if (e(r3) == true) goto L3;
        return -1;
    L10:
        if (r5 != 4) goto L16;
        if (d(r3) == false) goto L3;
        return 0;
    L16:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r3, long r5) {
        if (r3 != 0) goto L5;
        this.g = 1;
        this.h = false;
    L6:
        this.j = 0;
        return;
    L5:
        this.g = 3;
        goto L6
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.f = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r4) {
        r4.c(this.a.c(), 0, 3);
        this.a.f(0);
        if (this.a.z() == 4607062) goto L5;
        return false;
    L5:
        r4.c(this.a.c(), 0, 2);
        this.a.f(0);
        if ((this.a.C() & 250) == 0) goto L8;
        return false;
    L8:
        r4.c(this.a.c(), 0, 4);
        this.a.f(0);
        int r0 = this.a.j();
        r4.b();
        r4.c(r0);
        r4.c(this.a.c(), 0, 4);
        this.a.f(0);
        if (this.a.j() != 0) goto L12;
        return true;
    L12:
        return false;
    }
}
