package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class jf implements i8 {
    public static final m8 u = null;
    private static final ta.a v = null;
    private final int a;
    private final long b;
    private final yg c;
    private final of.a d;
    private final x9 e;
    private final va f;
    private final ro g;
    private k8 h;
    private ro i;
    private ro j;
    private int k;
    private we l;
    private long m;
    private long n;
    private long o;
    private int p;
    private hj q;
    private boolean r;
    private boolean s;
    private long t;

    static {
        u = new yy();
        v = new zy();
    }

    public jf() {
        this(0);
    }

    public jf(int r3) {
        this(r3, -9223372036854775807L);
    }

    public jf(int r2, long r3) {
        if ((r2 & 2) == 0) goto L5;
        r2 = r2 | 1;
    L5:
        this.a = r2;
        this.b = r3;
        this.c = new yg(10);
        this.d = new of.a();
        this.e = new x9();
        this.m = -9223372036854775807L;
        this.f = new va();
        g7 r4 = new g7();
        this.g = r4;
        this.j = r4;
    }

    private static int a(yg r2, int r3) {
        if (r2.e() < (r3 + 4)) goto L10;
        r2.f(r3);
        int r4 = r2.j();
        if (r4 != 1483304551) goto L7;
    L8:
        return r4;
    L7:
        if (r4 == 1231971951) goto L8;
    L10:
        if (r2.e() < 40) goto L14;
        r2.f(36);
        if (r2.j() != 1447187017) goto L16;
        return 1447187017;
    L16:
        return 0;
    L14:
        return 0;
    }

    private long a(long r5) {
        return this.m + ((r5 * 1000000) / ((long) this.d.d));
    }

    private static long a(we r5) {
        if (r5 == null) goto L12;
        int r0 = r5.c();
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L18;
        we.b r2 = r5.a(r1);
        if ((r2 instanceof ao) == false) goto L11;
        ao r3 = (ao) r2;
        if (r3.a.equals("TLEN") == false) goto L11;
        return r2.a(Long.parseLong(r3.c));
    L11:
        r1 = r1 + 1;
        goto L4
    L18:
        return -9223372036854775807L;
    L12:
        return -9223372036854775807L;
    }

    private static ff a(we r4, long r5) {
        if (r4 == null) goto L10;
        int r0 = r4.c();
        int r1 = 0;
    L4:
        if (r1 >= r0) goto L14;
        we.b r2 = r4.a(r1);
        if ((r2 instanceof ef) == true) goto L8;
        r1 = r1 + 1;
        goto L4
    L8:
        return ff.a(r5, (ef) r2, a(r4));
    L14:
        return null;
    L10:
        return null;
    }

    private hj a(j8 r10, boolean r11) {
        r10.c(this.c.c(), 0, 4);
        this.c.f(0);
        this.d.a(this.c.j());
        return new o4(r10.a(), r10.f(), this.d, r11);
    }

    private static /* synthetic */ boolean a(int r3, int r4, int r5, int r6, int r7) {
        if (r4 == 67) goto L5;
    L9:
        if (r4 == 77) goto L11;
    L17:
        return false;
    L11:
        if (r5 != 76) goto L17;
        if (r6 != 76) goto L17;
        if (r7 == 84) goto L16;
        if (r3 != 2) goto L17;
    L16:
        return true;
    L5:
        if (r5 != 79) goto L9;
        if (r6 != 77) goto L9;
        if (r7 == 77) goto L16;
        if (r3 == 2) goto L16;
        goto L9
    }

    private static boolean a(int r4, long r5) {
        if ((r4 & (-128000)) != (r5 & (-128000))) goto L5;
        return true;
    L5:
        return false;
    }

    private hj b(j8 r12) {
        hj r0 = c(r12);
        ff r1 = a(this.l, r12.f());
        if (this.r == false) goto L7;
        return new hj.a();
    L7:
        if ((this.a & 4) != 0) goto L9;
        if (r1 == null) goto L18;
        r0 = r1;
    L21:
        boolean r2 = true;
        if (r0 == null) goto L28;
        if (r0.b() == false) goto L26;
        return r0;
    L26:
        if ((this.a & 1) != 0) goto L28;
        return r0;
    L28:
        if ((this.a & 2) != 0) goto L32;
        r2 = false;
    L32:
        return a(r12, r2);
    L18:
        if (r0 != null) goto L21;
        r0 = null;
        goto L21
    L9:
        if (r1 == null) goto L12;
        long r3 = r1.d();
        long r4 = r1.c();
    L11:
        long r9 = r4;
        long r5 = r3;
    L15:
        r0 = new jb(r5, r12.f(), r9);
        goto L21
    L12:
        if (r0 == null) goto L14;
        r3 = r0.d();
        r4 = r0.c();
        goto L11
    L14:
        r5 = a(this.l);
        r9 = -1;
        goto L15
    }

    private void b() {
        a1.b(this.i);
        yp.a(this.h);
    }

    private boolean b(j8 r12, boolean r13) {
        if (r13 == false) goto L4;
        int r0 = 32768;
    L5:
        r12.b();
        if (r12.f() == 0) goto L8;
        int r1 = 0;
        int r2 = 0;
    L19:
        int r3 = 0;
        int r4 = 0;
    L21:
        if (d(r12) == true) goto L22;
        this.c.f(0);
        int r7 = this.c.j();
        if (r1 != 0) goto L29;
    L30:
        int r9 = of.b(r7);
        if (r9 == (-1)) goto L32;
        r3 = r3 + 1;
        if (r3 != 1) goto L46;
        this.d.a(r7);
        r1 = r7;
    L52:
        r12.c(r9 - 4);
        goto L21
    L46:
        if (r3 != 4) goto L52;
    L47:
        if (r13 == false) goto L49;
        r12.a(r2 + r4);
    L50:
        this.k = r1;
        return true;
    L49:
        r12.b();
    L32:
        int r5 = r4 + 1;
        if (r4 == r0) goto L34;
        if (r13 == false) goto L40;
        r12.b();
        r12.c(r2 + r5);
    L41:
        r4 = r5;
        r1 = 0;
        r3 = 0;
        goto L21
    L40:
        r12.a(1);
        goto L41
    L34:
        if (r13 == false) goto L37;
        return false;
    L37:
        throw ah.a("Searched too many bytes.", null);
    L29:
        if (a(r7, r1) == false) goto L32;
    L22:
        if (r3 > 0) goto L47;
        throw new EOFException();
    L8:
        if ((this.a & 8) != 0) goto L10;
        ta.a r6 = null;
    L11:
        we r8 = this.f.a(r12, r6);
        this.l = r8;
        if (r8 == null) goto L14;
        this.e.a(r8);
    L14:
        r2 = (int) r12.d();
        if (r13 == true) goto L17;
        r12.a(r2);
    L17:
        r1 = 0;
        goto L19
    L10:
        r6 = v;
        goto L11
    L4:
        r0 = 131072;
        goto L5
    }

    private hj c(j8 r11) {
        yg r5 = new yg(this.d.c);
        r11.c(r5.c(), 0, this.d.c);
        of.a r0 = this.d;
        int r1 = r0.a & 1;
        int r2 = r0.e;
        if (r1 == 0) goto L6;
        if (r2 == 1) goto L7;
        int r7 = 36;
    L9:
        int r8 = a(r5, r7);
        if (r8 == 1483304551) goto L17;
        if (r8 == 1231971951) goto L17;
        if (r8 != 1447187017) goto L16;
        qq r3 = qq.a(r11.a(), r11.f(), this.d, r5);
        r11.a(this.d.c);
        return r3;
    L16:
        r11.b();
        return null;
    L17:
        es r4 = es.a(r11.a(), r11.f(), this.d, r5);
        if (r4 != null) goto L20;
    L22:
        r11.a(this.d.c);
        if (r4 != null) goto L25;
        return r4;
    L25:
        if (r4.b() == true) goto L32;
        if (r8 == 1231971951) goto L28;
        return r4;
    L28:
        return a(r11, false);
    L32:
        return r4;
    L20:
        if (this.e.a() == true) goto L22;
        r11.b();
        r11.c(r7 + 141);
        r11.c(this.c.c(), 0, 3);
        this.c.f(0);
        this.e.a(this.c.z());
    L7:
        r7 = 21;
        goto L9
    L6:
        if (r2 != 1) goto L7;
        r7 = 13;
        goto L9
    }

    private boolean d(j8 r9) {
        hj r0 = this.q;
        if (r0 == null) goto L13;
        long r2 = r0.c();
        if (r2 == (-1)) goto L13;
        if (r9.d() <= (r2 - 4)) goto L13;
        return true;
    L13:
        return !r9.b(this.c.c(), 0, 4, true);
    L12:
        return true;
    }

    private static /* synthetic */ i8[] d() {
        return new i8[]{new jf()};
    }

    private int e(j8 r6) {
        if (this.k != 0) goto L10;
        b(r6, false);     // Catch: EOFException -> L7
    L7:
        return -1;
    L10:
        if (this.q != null) goto L17;
        hj r0 = b(r6);
        this.q = r0;
        this.h.a(r0);
        ro r1 = this.j;
        d9.b r2 = new d9.b().f(this.d.b).i(4096).c(this.d.e).n(this.d.d).e(this.e.a).f(this.e.b);
        if ((this.a & 8) == 0) goto L14;
        we r3 = null;
    L15:
        r1.a(r2.a(r3).a());
        this.o = r6.f();
    L22:
        return f(r6);
    L14:
        r3 = this.l;
        goto L15
    L17:
        if (this.o == 0) goto L22;
        long r4 = r6.f();
        long r5 = this.o;
        if (r4 >= r5) goto L22;
        r6.a((int) (r5 - r4));
        goto L22
    }

    public static /* synthetic */ i8[] e() {
        return d();
    }

    private int f(j8 r12) {
        if (this.p != 0) goto L26;
        r12.b();
        if (d(r12) == false) goto L7;
        return -1;
    L7:
        this.c.f(0);
        int r0 = this.c.j();
        if (a(r0, this.k) == true) goto L10;
    L24:
        r12.a(1);
        this.k = 0;
        return 0;
    L10:
        if (of.b(r0) == (-1)) goto L24;
        this.d.a(r0);
        if (this.m != (-9223372036854775807L)) goto L17;
        this.m = this.q.a(r12.f());
        if (this.b == (-9223372036854775807L)) goto L17;
        this.m += this.b - this.q.a(0);
    L17:
        of.a r1 = this.d;
        this.p = r1.c;
        hj r4 = this.q;
        if ((r4 instanceof jb) == false) goto L26;
        jb r5 = (jb) r4;
        r5.a(a(this.n + ((long) r1.g)), r12.f() + ((long) this.d.c));
        if (this.s == false) goto L26;
        if (r5.c(this.t) == false) goto L26;
        this.s = false;
        this.j = this.i;
    L26:
        int r13 = this.j.a(r12, this.p, true);
        if (r13 != (-1)) goto L29;
        return -1;
    L29:
        int r2 = this.p - r13;
        this.p = r2;
        if (r2 <= 0) goto L32;
        return 0;
    L32:
        this.j.a(a(this.n), 1, this.d.c, 0, null);
        this.n += (long) this.d.g;
        this.p = 0;
        return 0;
    }

    public static /* synthetic */ boolean f(int r0, int r1, int r2, int r3, int r4) {
        return a(r0, r1, r2, r3, r4);
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r5, qh r6) {
        b();
        int r7 = e(r5);
        if (r7 == (-1)) goto L5;
    L9:
        return r7;
    L5:
        if ((this.q instanceof jb) == false) goto L9;
        long r0 = a(this.n);
        if (this.q.d() == r0) goto L9;
        ((jb) this.q).d(r0);
        this.h.a(this.q);
        goto L9
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r3, long r5) {
        this.k = 0;
        this.m = -9223372036854775807L;
        this.n = 0;
        this.p = 0;
        this.t = r5;
        hj r4 = this.q;
        if ((r4 instanceof jb) == true) goto L5;
        return;
    L5:
        if (((jb) r4).c(r5) == true) goto L9;
        this.s = true;
        this.j = this.g;
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r3) {
        this.h = r3;
        ro r4 = r3.a(0, 1);
        this.i = r4;
        this.j = r4;
        this.h.c();
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r2) {
        return b(r2, true);
    }

    public void c() {
        this.r = true;
    }
}
