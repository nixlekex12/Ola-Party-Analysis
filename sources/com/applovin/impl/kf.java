package com.applovin.impl;

import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class kf implements i8, ej {
    public static final m8 y = null;
    private final int a;
    private final yg b;
    private final yg c;
    private final yg d;
    private final yg e;
    private final ArrayDeque f;
    private final ij g;
    private final List h;
    private int i;
    private int j;
    private long k;
    private int l;
    private yg m;
    private int n;
    private int o;
    private int p;
    private int q;
    private k8 r;
    private a[] s;
    private long[][] t;
    private int u;
    private long v;
    private int w;
    private Cif x;

    private static final class a {
        public final mo a;
        public final so b;
        public final ro c;
        public int d;

        public a(mo r1, so r2, ro r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    static {
        y = new mz();
    }

    public kf() {
        this(0);
    }

    public kf(int r3) {
        this.a = r3;
        if ((r3 & 4) == 0) goto L5;
        int r4 = 3;
    L6:
        this.i = r4;
        this.g = new ij();
        this.h = new ArrayList();
        this.e = new yg(16);
        this.f = new ArrayDeque();
        this.b = new yg(uf.a);
        this.c = new yg(4);
        this.d = new yg();
        this.n = -1;
        return;
    L5:
        r4 = 0;
        goto L6
    }

    private static int a(int r1) {
        if (r1 != 1751476579) goto L5;
        return 2;
    L5:
        if (r1 == 1903435808) goto L8;
        return 0;
    L8:
        return 1;
    }

    private static int a(so r2, long r3) {
        int r0 = r2.a(r3);
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        return r2.b(r3);
    }

    private static int a(yg r1) {
        r1.f(8);
        int r0 = a(r1.j());
        if (r0 == 0) goto L5;
        return r0;
    L5:
        r1.g(4);
    L7:
        if (r1.a() <= 0) goto L11;
        int r2 = a(r1.j());
        if (r2 == 0) goto L7;
        return r2;
    L11:
        return 0;
    }

    private static long a(so r0, long r1, long r3) {
        int r2 = a(r0, r1);
        if (r2 != (-1)) goto L6;
        return r3;
    L6:
        return Math.min(r0.c[r2], r3);
    }

    private static /* synthetic */ mo a(mo r0) {
        return r0;
    }

    private void a(i1.a r27) {
        ArrayList r9 = new ArrayList();
        if (this.w != 1) goto L5;
        boolean r7 = true;
    L6:
        x9 r12 = new x9();
        i1.b r2 = r27.e(1969517665);
        if (r2 == null) goto L12;
        Pair r3 = j1.a(r2);
        we r4 = (we) r3.first;
        we r5 = (we) r3.second;
        if (r4 == null) goto L11;
        r12.a(r4);
    L11:
        we r14 = r5;
        we r15 = r4;
    L13:
        i1.a r6 = r27.d(1835365473);
        if (r6 == null) goto L16;
        we r8 = j1.b(r6);
    L18:
        if ((this.a & 1) == 0) goto L20;
        boolean r10 = true;
    L21:
        we r13 = r8;
        List r1 = j1.a(r27, r12, -9223372036854775807L, null, r10, r7, new nz());
        k8 r11 = (k8) a1.a(this.r);
        int r16 = r1.size();
        int r17 = 0;
        int r18 = -1;
        long r19 = -9223372036854775807L;
    L22:
        if (r17 >= r16) goto L50;
        so r20 = (so) r1.get(r17);
        if (r20.b != 0) goto L26;
        int r21 = r18;
        ArrayList r22 = r9;
    L49:
        r17 = r17 + 1;
        r18 = r21;
        r9 = r22;
        r1 = r1;
        r16 = r16;
        goto L22
    L26:
        mo r23 = r20.a;
        int r110 = r18;
        r22 = r9;
        long r24 = r23.e;
        if (r24 != (-9223372036854775807L)) goto L30;
        r24 = r20.h;
    L30:
        long r111 = Math.max(r19, r24);
        a r25 = new a(r23, r20, r11.a(r17, r23.b));
        int r26 = r20.e + 30;
        d9.b r112 = r23.f.a();
        r112.i(r26);
        if (r23.b == 2) goto L33;
    L37:
        cf.a(r23.b, r12, r112);
        int r28 = r23.b;
        we[] r29 = new we[2];
        r29[0] = r14;
        if (this.h.isEmpty() == false) goto L40;
        char r30 = 1;
        we r31 = null;
    L41:
        r29[r30] = r31;
        cf.a(r28, r15, r13, r112, r29);
        r25.c.a(r112.a());
        if (r23.b != 2) goto L47;
        if (r110 != (-1)) goto L47;
        r21 = r22.size();
    L48:
        r22.add(r25);
        r19 = r111;
    L47:
        r21 = r110;
        goto L48
    L40:
        r31 = new we(this.h);
        r30 = 1;
        goto L41
    L33:
        if (r24 <= 0) goto L37;
        int r32 = r20.b;
        if (r32 <= 1) goto L37;
        r112.a(r32 / (r24 / 1000000.0f));
        goto L37
    L50:
        this.u = r18;
        this.v = r19;
        a[] r33 = (a[]) r9.toArray(new a[0]);
        this.s = r33;
        this.t = a(r33);
        r11.c();
        r11.a(this);
        return;
    L20:
        r10 = false;
        goto L21
    L16:
        r8 = null;
        goto L18
    L12:
        r14 = null;
        r15 = null;
        goto L13
    L5:
        r7 = false;
        goto L6
    }

    private static long[][] a(a[] r15) {
        long[][] r0 = new long[r15.length][];
        int[] r1 = new int[r15.length];
        long[] r2 = new long[r15.length];
        boolean[] r3 = new boolean[r15.length];
        int r5 = 0;
    L4:
        if (r5 >= r15.length) goto L6;
        r0[r5] = new long[r15[r5].b.b];
        r2[r5] = r15[r5].b.f[0];
        r5 = r5 + 1;
        goto L4
    L6:
        long r6 = 0;
        int r7 = 0;
    L8:
        if (r7 >= r15.length) goto L22;
        long r8 = Long.MAX_VALUE;
        int r10 = -1;
        int r11 = 0;
    L11:
        if (r11 >= r15.length) goto L18;
        if (r3[r11] == true) goto L17;
        long r12 = r2[r11];
        if (r12 > r8) goto L17;
        r10 = r11;
        r8 = r12;
    L17:
        r11 = r11 + 1;
        goto L11
    L18:
        int r9 = r1[r10];
        long[] r13 = r0[r10];
        r13[r9] = r6;
        so r14 = r15[r10].b;
        r6 = r6 + ((long) r14.d[r9]);
        int r16 = r9 + 1;
        r1[r10] = r16;
        if (r16 < r13.length) goto L20;
        r3[r10] = true;
        r7 = r7 + 1;
        goto L8
    L20:
        r2[r10] = r14.f[r16];
        goto L8
    L22:
        return r0;
    }

    private void b(j8 r4) {
        this.d.d(8);
        r4.c(this.d.c(), 0, 8);
        j1.a(this.d);
        r4.a(this.d.d());
        r4.b();
    }

    private static boolean b(int r1) {
        if (r1 != 1836019574) goto L5;
    L18:
        return true;
    L5:
        if (r1 == 1953653099) goto L18;
        if (r1 == 1835297121) goto L18;
        if (r1 == 1835626086) goto L18;
        if (r1 == 1937007212) goto L18;
        if (r1 == 1701082227) goto L18;
        if (r1 == 1835365473) goto L18;
        return false;
    }

    private boolean b(j8 r10, qh r11) {
        long r0 = this.k - ((long) this.l);
        long r2 = r10.f() + r0;
        yg r4 = this.m;
        if (r4 == null) goto L11;
        r10.d(r4.c(), this.l, (int) r0);
        if (this.j != 1718909296) goto L8;
        this.w = a(r4);
    L13:
        boolean r12 = false;
    L15:
        d(r2);
        if (r12 == true) goto L18;
    L20:
        return false;
    L18:
        if (this.i == 2) goto L20;
        return true;
    L8:
        if (this.f.isEmpty() == true) goto L13;
        ((i1.a) this.f.peek()).a(new i1.b(this.j, r4));
        goto L13
    L11:
        if (r0 >= 262144) goto L14;
        r10.a((int) r0);
        goto L13
    L14:
        r11.a = r10.f() + r0;
        r12 = true;
        goto L15
    }

    private int c(long r21) {
        int r2 = -1;
        int r6 = -1;
        int r7 = 0;
        long r8 = Long.MAX_VALUE;
        boolean r10 = true;
        long r11 = Long.MAX_VALUE;
        boolean r13 = true;
        long r14 = Long.MAX_VALUE;
    L4:
        if (r7 >= ((a[]) yp.a(this.s)).length) goto L26;
        a r1 = this.s[r7];
        int r3 = r1.d;
        so r4 = r1.b;
        if (r3 == r4.b) goto L24;
        long r5 = r4.c[r3];
        long r16 = ((long[][]) yp.a(this.t))[r7][r3];
        long r9 = r5 - r21;
        if (r9 >= 0) goto L11;
    L14:
        boolean r12 = true;
    L15:
        if (r12 == true) goto L17;
        if (r13 == false) goto L17;
    L20:
        r13 = r12;
        r14 = r9;
        r6 = r7;
        r11 = r16;
    L22:
        if (r16 >= r8) goto L24;
        r10 = r12;
        r2 = r7;
        r8 = r16;
    L17:
        if (r12 != r13) goto L22;
        if (r9 >= r14) goto L22;
    L11:
        if (r9 >= 262144) goto L14;
        r12 = false;
    L24:
        r7 = r7 + 1;
        goto L4
    L26:
        if (r8 == Long.MAX_VALUE) goto L31;
        if (r10 == false) goto L31;
        if (r11 < (r8 + 10485760)) goto L31;
        return r2;
    L31:
        return r6;
    }

    private int c(j8 r14, qh r15) {
        long r0 = r14.f();
        if (this.n != (-1)) goto L7;
        int r2 = c(r0);
        this.n = r2;
        if (r2 != (-1)) goto L7;
        return -1;
    L7:
        a r3 = ((a[]) yp.a(this.s))[this.n];
        ro r4 = r3.c;
        int r5 = r3.d;
        so r6 = r3.b;
        long r8 = r6.c[r5];
        int r7 = r6.d[r5];
        long r1 = (r8 - r0) + ((long) this.o);
        if (r1 >= 0) goto L10;
    L39:
        r15.a = r8;
        return 1;
    L10:
        if (r1 >= 262144) goto L39;
        if (r3.a.g != 1) goto L15;
        r1 = r1 + 8;
        r7 = r7 - 8;
    L15:
        r14.a((int) r1);
        mo r16 = r3.a;
        if (r16.j == 0) goto L29;
        byte[] r17 = this.c.c();
        r17[0] = 0;
        r17[1] = 0;
        r17[2] = 0;
        int r9 = r3.a.j;
        int r10 = 4 - r9;
    L19:
        if (this.p >= r7) goto L37;
        int r11 = this.q;
        if (r11 == 0) goto L22;
        int r12 = r4.a(r14, r11, false);
        this.o += r12;
        this.p += r12;
        this.q -= r12;
        goto L19
    L22:
        r14.d(r17, r10, r9);
        this.o += r9;
        this.c.f(0);
        int r13 = this.c.j();
        if (r13 < 0) goto L26;
        this.q = r13;
        this.b.f(0);
        r4.a(this.b, 4);
        this.p += 4;
        r7 = r7 + r10;
        goto L19
    L26:
        throw ah.a("Invalid NAL length", null);
    L37:
        so r18 = r3.b;
        r4.a(r18.f[r5], r18.g[r5], r7, 0, null);
        r3.d++;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        return 0;
    L29:
        if ("audio/ac4".equals(r16.f.m) == false) goto L34;
        if (this.p != 0) goto L33;
        n.a(r7, this.d);
        r4.a(this.d, 7);
        this.p += 7;
    L33:
        r7 = r7 + 7;
    L34:
        int r19 = this.p;
        if (r19 >= r7) goto L37;
        int r110 = r4.a(r14, r7 - r19, false);
        this.o += r110;
        this.p += r110;
        this.q -= r110;
        goto L34
    }

    private static boolean c(int r1) {
        if (r1 != 1835296868) goto L5;
    L40:
        return true;
    L5:
        if (r1 == 1836476516) goto L40;
        if (r1 == 1751411826) goto L40;
        if (r1 == 1937011556) goto L40;
        if (r1 == 1937011827) goto L40;
        if (r1 == 1937011571) goto L40;
        if (r1 == 1668576371) goto L40;
        if (r1 == 1701606260) goto L40;
        if (r1 == 1937011555) goto L40;
        if (r1 == 1937011578) goto L40;
        if (r1 == 1937013298) goto L40;
        if (r1 == 1937007471) goto L40;
        if (r1 == 1668232756) goto L40;
        if (r1 == 1953196132) goto L40;
        if (r1 == 1718909296) goto L40;
        if (r1 == 1969517665) goto L40;
        if (r1 == 1801812339) goto L40;
        if (r1 == 1768715124) goto L40;
        return false;
    }

    private boolean c(j8 r9) {
        if (this.l == 0) goto L5;
    L9:
        long r4 = this.k;
        if (r4 != 1) goto L14;
        r9.d(this.e.c(), 8, 8);
        this.l += 8;
        long r5 = this.e.B();
    L12:
        this.k = r5;
    L24:
        if (this.k < this.l) goto L51;
        if (b(this.j) == false) goto L37;
        long r2 = r9.f();
        long r6 = this.k;
        long r7 = this.l;
        long r3 = (r2 + r6) - r7;
        if (r6 != r7) goto L30;
    L32:
        this.f.push(new i1.a(this.j, r3));
        if (this.k != this.l) goto L35;
        d(r3);
    L49:
        return true;
    L35:
        e();
        goto L49
    L30:
        if (this.j != 1835365473) goto L32;
        b(r9);
        goto L32
    L37:
        if (c(this.j) == true) goto L39;
        e(r9.f() - ((long) this.l));
        yg r10 = null;
    L48:
        this.m = r10;
        this.i = 1;
        goto L49
    L39:
        if (this.l != 8) goto L41;
        boolean r11 = true;
    L42:
        a1.b(r11);
        if (this.k > 2147483647L) goto L45;
        boolean r12 = true;
    L46:
        a1.b(r12);
        r10 = new yg((int) this.k);
        System.arraycopy(this.e.c(), 0, r10.c(), 0, 8);
        goto L48
    L45:
        r12 = false;
        goto L46
    L41:
        r11 = false;
        goto L42
    L51:
        throw ah.a("Atom size less than header length (unsupported).");
    L14:
        if (r4 != 0) goto L24;
        long r8 = r9.a();
        if (r8 != (-1)) goto L21;
        i1.a r0 = (i1.a) this.f.peek();
        if (r0 == null) goto L21;
        r8 = r0.b;
    L21:
        if (r8 == (-1)) goto L24;
        r5 = (r8 - r9.f()) + ((long) this.l);
        goto L12
    L5:
        if (r9.a(this.e.c(), 0, 8, true) == true) goto L8;
        g();
        return false;
    L8:
        this.l = 8;
        this.e.f(0);
        this.k = this.e.y();
        this.j = this.e.j();
        goto L9
    }

    private int d(j8 r5, qh r6) {
        int r7 = this.g.a(r5, r6, this.h);
        if (r7 == 1) goto L5;
    L7:
        return r7;
    L5:
        if (r6.a != 0) goto L7;
        e();
        goto L7
    }

    private void d(long r5) {
    L3:
        if (this.f.isEmpty() == true) goto L13;
        if (((i1.a) this.f.peek()).b != r5) goto L13;
        i1.a r0 = (i1.a) this.f.pop();
        if (r0.a == 1836019574) goto L8;
        if (this.f.isEmpty() == true) goto L3;
        ((i1.a) this.f.peek()).a(r0);
        goto L3
    L8:
        a(r0);
        this.f.clear();
        this.i = 2;
    L13:
        if (this.i == 2) goto L25;
        e();
        return;
    }

    private void e() {
        this.i = 0;
        this.l = 0;
    }

    private void e(long r14) {
        if (this.j != 1836086884) goto L6;
        long r1 = this.l;
        this.x = new Cif(0, r14, -9223372036854775807L, r14 + r1, this.k - r1);
        return;
    }

    private void f(long r8) {
        a[] r0 = this.s;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        a r3 = r0[r2];
        so r4 = r3.b;
        int r5 = r4.a(r8);
        if (r5 != (-1)) goto L7;
        r5 = r4.b(r8);
    L7:
        r3.d = r5;
        r2 = r2 + 1;
        goto L3
    }

    private static /* synthetic */ i8[] f() {
        return new i8[]{new kf()};
    }

    private void g() {
        if (this.w == 2) goto L5;
        return;
    L5:
        if ((this.a & 2) == 0) goto L13;
        k8 r0 = (k8) a1.a(this.r);
        ro r1 = r0.a(0, 4);
        if (this.x != null) goto L9;
        we r2 = null;
    L10:
        r1.a(new d9.b().a(r2).a());
        r0.c();
        r0.a(new ej.b(-9223372036854775807L));
        return;
    L9:
        r2 = new we(new we.b[]{this.x});
        goto L10
    }

    public static /* synthetic */ i8[] h() {
        return f();
    }

    public static /* synthetic */ mo i(mo r0) {
        return a(r0);
    }

    @Override // com.applovin.impl.i8
    public int a(j8 r3, qh r4) {
    L2:
        int r0 = this.i;
        if (r0 != 0) goto L5;
        if (c(r3) == true) goto L2;
        return -1;
    L5:
        if (r0 != 1) goto L7;
        if (b(r3, r4) == false) goto L2;
        return 1;
    L7:
        if (r0 == 2) goto L15;
        if (r0 != 3) goto L13;
        return d(r3, r4);
    L13:
        throw new IllegalStateException();
    L15:
        return c(r3, r4);
    }

    @Override // com.applovin.impl.i8
    public void a() {
    }

    @Override // com.applovin.impl.i8
    public void a(long r4, long r6) {
        this.f.clear();
        this.l = 0;
        this.n = -1;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        if (r4 != 0) goto L9;
        if (this.i == 3) goto L7;
        e();
        return;
    L7:
        this.g.a();
        this.h.clear();
        return;
    L9:
        if (this.s == null) goto L14;
        f(r6);
        return;
    }

    @Override // com.applovin.impl.i8
    public void a(k8 r1) {
        this.r = r1;
    }

    @Override // com.applovin.impl.i8
    public boolean a(j8 r2) {
        if ((this.a & 2) == 0) goto L5;
        boolean r0 = true;
    L7:
        return ik.a(r2, r0);
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r13) {
        if (((a[]) a1.a(this.s)).length == 0) goto L5;
        int r2 = this.u;
        if (r2 == (-1)) goto L22;
        so r3 = this.s[r2].b;
        int r6 = a(r3, r13);
        if (r6 == (-1)) goto L11;
        long r8 = r3.f[r6];
        long r10 = r3.c[r6];
        if (r8 < r13) goto L15;
    L20:
        long r14 = -1;
        long r0 = -9223372036854775807L;
    L21:
        long r4 = r14;
        r13 = r8;
    L23:
        int r7 = 0;
    L24:
        a[] r9 = this.s;
        if (r7 >= r9.length) goto L33;
        if (r7 == this.u) goto L32;
        so r11 = r9[r7].b;
        long r12 = a(r11, r13, r10);
        if (r0 == (-9223372036854775807L)) goto L31;
        r4 = a(r11, r0, r4);
    L31:
        r10 = r12;
    L32:
        r7 = r7 + 1;
        goto L24
    L33:
        gj r15 = new gj(r13, r10);
        if (r0 != (-9223372036854775807L)) goto L38;
        return new ej.a(r15);
    L38:
        return new ej.a(r15, new gj(r0, r4));
    L15:
        if (r6 >= (r3.b - 1)) goto L20;
        int r16 = r3.b(r13);
        if (r16 == (-1)) goto L20;
        if (r16 == r6) goto L20;
        r0 = r3.f[r16];
        r14 = r3.c[r16];
        goto L21
    L11:
        return new ej.a(gj.c);
    L22:
        r10 = Long.MAX_VALUE;
        r4 = -1;
        r0 = -9223372036854775807L;
        goto L23
    L5:
        return new ej.a(gj.c);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.v;
    }
}
