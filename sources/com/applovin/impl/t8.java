package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class t8 implements i8 {
    public static final m8 o = null;
    private final byte[] a;
    private final yg b;
    private final boolean c;
    private final u8.a d;
    private k8 e;
    private ro f;
    private int g;
    private we h;
    private y8 i;
    private int j;
    private int k;
    private s8 l;
    private int m;
    private long n;

    static {
        o = new d70();
    }

    public t8() {
        this(0);
    }

    public t8(int r4) {
        this.a = new byte[42];
        this.b = new yg(new byte[32768], 0);
        boolean r0 = true;
        if ((r4 & 1) != 0) goto L6;
        r0 = false;
    L6:
        this.c = r0;
        this.d = new u8.a();
        this.g = 0;
    }

    private long a(yg r5, boolean r6) {
        a1.a(this.i);
        int r0 = r5.d();
    L4:
        if (r0 > (r5.e() - 16)) goto L10;
        r5.f(r0);
        if (u8.a(r5, this.i, this.k, this.d) == true) goto L7;
        r0 = r0 + 1;
    L7:
        r5.f(r0);
        return this.d.a;
    L10:
        if (r6 == true) goto L12;
        r5.f(r0);
        return -1;
    L12:
        if (r0 > (r5.e() - this.j)) goto L23;
        r5.f(r0);
        boolean r7 = u8.a(r5, this.i, this.k, this.d);     // Catch: IndexOutOfBoundsException -> L16
    L18:
        if (r5.d() > r5.e()) goto L22;
        if (r7 == true) goto L7;
    L22:
        r0 = r0 + 1;
    L16:
        r7 = false;
        goto L18
    L23:
        r5.f(r5.e());
        return -1;
    }

    private int b(j8 r7, qh r8) {
        a1.a(this.f);
        a1.a(this.i);
        s8 r0 = this.l;
        if (r0 == null) goto L9;
        if (r0.b() == false) goto L9;
        return this.l.a(r7, r8);
    L9:
        if (this.n != (-1)) goto L12;
        this.n = u8.a(r7, this.i);
        return 0;
    L12:
        int r1 = this.b.e();
        if (r1 >= 32768) goto L24;
        int r9 = r7.a(this.b.c(), r1, 32768 - r1);
        if (r9 != (-1)) goto L17;
        boolean r4 = true;
    L18:
        if (r4 == true) goto L21;
        this.b.e(r1 + r9);
    L25:
        int r10 = this.b.d();
        int r2 = this.m;
        int r3 = this.j;
        if (r2 >= r3) goto L28;
        yg r5 = this.b;
        r5.g(Math.min(r3 - r2, r5.a()));
    L28:
        long r6 = a(this.b, r4);
        int r11 = this.b.d() - r10;
        this.b.f(r10);
        this.f.a(this.b, r11);
        this.m += r11;
        if (r6 == (-1)) goto L32;
        c();
        this.m = 0;
        this.n = r6;
    L32:
        if (this.b.a() >= 16) goto L34;
        int r12 = this.b.a();
        System.arraycopy(this.b.c(), this.b.d(), this.b.c(), 0, r12);
        this.b.f(0);
        this.b.e(r12);
    L34:
        return 0;
    L21:
        if (this.b.a() != 0) goto L25;
        c();
        return -1;
    L17:
        r4 = false;
        goto L18
    L24:
        r4 = false;
        goto L25
    }

    private ej b(long r9, long r11) {
        a1.a(this.i);
        y8 r2 = this.i;
        if (r2.k == null) goto L7;
        return new x8(r2, r9);
    L7:
        if (r11 == (-1)) goto L13;
        if (r2.j <= 0) goto L13;
        s8 r0 = new s8(r2, this.k, r9, r11);
        this.l = r0;
        return r0.a();
    L13:
        return new ej.b(r2.b());
    }

    private void b(j8 r6) {
        this.k = v8.b(r6);
        ((k8) yp.a(this.e)).a(b(r6.f(), r6.a()));
        this.g = 5;
    }

    private static /* synthetic */ i8[] b() {
        return new i8[]{new t8()};
    }

    private void c() {
        long r5 = (this.n * 1000000) / ((long) ((y8) yp.a(this.i)).e);
        ((ro) yp.a(this.f)).a(r5, 1, this.m, 0, null);
    }

    private void c(j8 r4) {
        byte[] r0 = this.a;
        r4.c(r0, 0, r0.length);
        r4.b();
        this.g = 2;
    }

    private void d(j8 r3) {
        this.h = v8.b(r3, !this.c);
        this.g = 1;
    }

    public static /* synthetic */ i8[] d() {
        return b();
    }

    private void e(j8 r4) {
        v8.a r0 = new v8.a(this.i);
        boolean r1 = false;
    L3:
        if (r1 == true) goto L5;
        r1 = v8.a(r4, r0);
        this.i = (y8) yp.a(r0.a);
        goto L3
    L5:
        a1.a(this.i);
        this.j = Math.max(this.i.c, 6);
        ((ro) yp.a(this.f)).a(this.i.a(this.a, this.h));
        this.g = 4;
    }

    private void f(j8 r1) {
        v8.d(r1);
        this.g = 3;
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r4, qh r5) {
        int r0 = this.g;
        if (r0 != 0) goto L5;
        d(r4);
        return 0;
    L5:
        if (r0 != 1) goto L7;
        c(r4);
        return 0;
    L7:
        if (r0 != 2) goto L9;
        f(r4);
        return 0;
    L9:
        if (r0 != 3) goto L11;
        e(r4);
        return 0;
    L11:
        if (r0 != 4) goto L13;
        b(r4);
        return 0;
    L13:
        if (r0 != 5) goto L17;
        return b(r4, r5);
    L17:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r5, long r7) {
        long r1 = 0;
        if (r5 != 0) goto L5;
        this.g = 0;
    L9:
        if (r7 == 0) goto L12;
        r1 = -1;
    L12:
        this.n = r1;
        this.m = 0;
        this.b.d(0);
        return;
    L5:
        s8 r6 = this.l;
        if (r6 == null) goto L9;
        r6.b(r7);
        goto L9
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r3) {
        this.e = r3;
        this.f = r3.a(0, 1);
        r3.c();
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r2) {
        v8.a(r2, false);
        return v8.a(r2);
    }
}
