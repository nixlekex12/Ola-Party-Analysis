package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
final class a8 extends c2 {
    private fj A;
    private tj B;
    private boolean C;
    private nh.b D;
    private qd E;
    private qd F;
    private lh G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f819J;
    final xo b;
    final nh.b c;
    private final li[] d;
    private final wo e;
    private final ha f;
    private final c8.f g;
    private final c8 h;
    private final cc i;
    private final CopyOnWriteArraySet j;
    private final go.b k;
    private final List l;
    private final boolean m;
    private final yd n;
    private final r0 o;
    private final Looper p;
    private final x1 q;
    private final long r;
    private final long s;
    private final j3 t;
    private int u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private int z;

    private static final class a implements zd {
        private final Object a;
        private go b;

        public a(Object r1, go r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ go a(a r0, go r1) {
            r0.b = r1;
            return r1;
        }

        @Override // com.applovin.impl.zd
        public Object a() {
            return this.a;
        }

        @Override // com.applovin.impl.zd
        public go b() {
            return this.b;
        }
    }

    public a8(li[] r20, wo r21, yd r22, gc r23, x1 r24, r0 r25, boolean r26, fj r27, long r28, long r30, fc r32, long r33, boolean r35, j3 r36, Looper r37, nh r38, nh.b r39) {
        kc.c("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + yp.e + "]");
        if (r20.length <= 0) goto L5;
        boolean r1 = true;
    L6:
        a1.b(r1);
        this.d = (li[]) a1.a(r20);
        this.e = (wo) a1.a(r21);
        this.n = r22;
        this.q = r24;
        this.o = r25;
        this.m = r26;
        this.A = r27;
        this.r = r28;
        this.s = r30;
        this.C = r35;
        this.p = r37;
        this.t = r36;
        this.u = 0;
        if (r38 == null) goto L9;
        final nh r2 = r38;
    L10:
        this.i = new cc(r37, r36, new js(r2));
        this.j = new CopyOnWriteArraySet();
        this.l = new ArrayList();
        this.B = new tj.a(0);
        xo r4 = new xo(new ni[r20.length], new f8[r20.length], null);
        this.b = r4;
        this.k = new go.b();
        nh.b r3 = new nh.b.a().a(new int[]{1, 2, 12, 13, 14, 15, 16, 17, 18, 19}).a(28, r21.b()).a(r39).a();
        this.c = r3;
        this.D = new nh.b.a().a(r3).a(3).a(9).a();
        qd r5 = qd.H;
        this.E = r5;
        this.F = r5;
        this.H = -1;
        this.f = r36.a(r37, null);
        c8.f r13 = new us(this);
        this.g = r13;
        this.G = lh.a(r4);
        if (r25 == null) goto L13;
        r25.a(r2, r37);
        b(r25);
        r24.a(new Handler(r37), r25);
    L13:
        this.h = new c8(r20, r21, r4, r23, r24, this.u, this.v, r25, r27, r32, r33, r35, r37, r36, r13);
        return;
    L9:
        r2 = this;
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public static /* synthetic */ void A(a8 r0, nh.c r1) {
        r0.d(r1);
    }

    public static /* synthetic */ void C(lh r0, uo r1, nh.c r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void E(qd r0, nh.c r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void F(a8 r0, c8.e r1) {
        r0.c(r1);
    }

    private go R() {
        return new ph(this.l, this.B);
    }

    public static /* synthetic */ void R(lh r0, nh.c r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void S(lh r0, nh.c r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void T(a8 r0, nh.c r1) {
        r0.b(r1);
    }

    private int U() {
        if (this.G.a.c() == true) goto L5;
        lh r0 = this.G;
        return r0.a.a(r0.b.a, this.k).c;
    L5:
        return this.H;
    }

    private void X() {
        nh.b r0 = this.D;
        nh.b r1 = a(this.c);
        this.D = r1;
        if (r1.equals(r0) == true) goto L6;
        this.i.a(13, new ws(this));
        return;
    }

    private long a(go r2, wd.a r3, long r4) {
        r2.a(r3.a, this.k);
        return r4 + this.k.e();
    }

    private long a(lh r5) {
        if (r5.a.c() == false) goto L7;
        return r2.a(this.f819J);
    L7:
        if (r5.b.a() == false) goto L11;
        return r5.s;
    L11:
        return a(r5.a, r5.b, r5.s);
    }

    private Pair a(go r7, int r8, long r9) {
        if (r7.c() == false) goto L10;
        this.H = r8;
        if (r9 != (-9223372036854775807L)) goto L7;
        r9 = 0;
    L7:
        this.f819J = r9;
        this.I = 0;
        return null;
    L10:
        if (r8 != (-1)) goto L12;
    L13:
        r8 = r7.a(this.v);
        r9 = r7.a(r8, this.a).b();
    L14:
        go.d r1 = this.a;
        go.b r2 = this.k;
        return r7.a(r1, r2, r8, r2.a(r9));
    L12:
        if (r8 < r7.b()) goto L14;
        goto L13
    }

    private Pair a(go r14, go r15) {
        long r0 = g();
        int r5 = -1;
        if (r14.c() == true) goto L17;
        if (r15.c() == true) goto L17;
        Pair r1 = r14.a(this.a, this.k, t(), r2.a(r0));
        Object r10 = ((Pair) yp.a(r1)).first;
        if (r15.a(r10) == (-1)) goto L10;
        return r1;
    L10:
        Object r16 = c8.a(this.a, this.k, this.u, this.v, r10, r14, r15);
        if (r16 == null) goto L15;
        r15.a(r16, this.k);
        int r17 = this.k.c;
        return a(r15, r17, r15.a(r17, this.a).b());
    L15:
        return a(r15, -1, -9223372036854775807L);
    L17:
        if (r14.c() == false) goto L19;
    L21:
        boolean r18 = false;
    L22:
        if (r18 == true) goto L25;
        r5 = U();
    L25:
        if (r18 == false) goto L28;
        r0 = -9223372036854775807L;
    L28:
        return a(r15, r5, r0);
    L19:
        if (r15.c() == false) goto L21;
        r18 = true;
        goto L22
    }

    private Pair a(lh r7, lh r8, boolean r9, int r10, boolean r11) {
        go r0 = r8.a;
        go r1 = r7.a;
        if (r1.c() == true) goto L5;
    L8:
        int r5 = 3;
        if (r1.c() == r0.c()) goto L13;
        return new Pair(Boolean.TRUE, 3);
    L13:
        if (r0.a(r0.a(r8.b.a, this.k).c, this.a).a.equals(r1.a(r1.a(r7.b.a, this.k).c, this.a).a) == false) goto L15;
        if (r9 == false) goto L33;
        if (r10 != 0) goto L33;
        if (r8.b.d >= r7.b.d) goto L33;
        return new Pair(Boolean.TRUE, 0);
    L33:
        return new Pair(Boolean.FALSE, -1);
    L15:
        if (r9 == false) goto L18;
        if (r10 != 0) goto L18;
        r5 = 1;
    L23:
        return new Pair(Boolean.TRUE, Integer.valueOf(r5));
    L18:
        if (r9 == false) goto L21;
        if (r10 != 1) goto L21;
        r5 = 2;
    L21:
        if (r11 == true) goto L23;
        throw new IllegalStateException();
    L5:
        if (r0.c() == false) goto L8;
        return new Pair(Boolean.FALSE, -1);
    }

    private lh a(int r7, int r8) {
        if (r7 < 0) goto L8;
        if (r8 < r7) goto L8;
        if (r8 > this.l.size()) goto L8;
        boolean r1 = true;
    L9:
        a1.a(r1);
        int r2 = t();
        go r3 = n();
        int r4 = this.l.size();
        this.w++;
        b(r7, r8);
        go r5 = R();
        lh r6 = a(this.G, r5, a(r3, r5));
        int r9 = r6.e;
        if (r9 != 1) goto L12;
    L18:
        this.h.b(r7, r8, this.B);
        return r6;
    L12:
        if (r9 == 4) goto L18;
        if (r7 >= r8) goto L18;
        if (r8 != r4) goto L18;
        if (r2 < r6.a.b()) goto L18;
        r6 = r6.a(4);
    L8:
        r1 = false;
        goto L9
    }

    private lh a(lh r20, go r21, Pair r22) {
        if (r21.c() == true) goto L7;
        if (r22 != null) goto L7;
        boolean r3 = false;
    L8:
        a1.a(r3);
        go r5 = r20.a;
        lh r6 = r20.a(r21);
        if (r21.c() == false) goto L12;
        wd.a r1 = lh.a();
        long r12 = r2.a(this.f819J);
        lh r2 = r6.a(r1, r12, r12, r12, 0, qo.d, this.b, ab.h()).a(r1);
        r2.q = r2.s;
        return r2;
    L12:
        Object r4 = r6.b.a;
        boolean r7 = !r4.equals(((Pair) yp.a(r22)).first);
        if (r7 == false) goto L15;
        wd.a r8 = new wd.a(r22.first);
    L16:
        wd.a r14 = r8;
        long r13 = ((Long) r22.second).longValue();
        long r9 = r2.a(g());
        if (r5.c() == true) goto L19;
        r9 = r9 - r5.a(r4, this.k).e();
    L19:
        if (r7 == false) goto L21;
    L38:
        a1.b(!r14.a());
        if (r7 == false) goto L41;
        qo r10 = qo.d;
    L42:
        qo r16 = r10;
        if (r7 == false) goto L45;
        xo r11 = this.b;
    L46:
        xo r17 = r11;
        if (r7 == false) goto L49;
        List r15 = ab.h();
    L50:
        lh r18 = r6.a(r14, r13, r13, r13, 0, r16, r17, r15).a(r14);
        r18.q = r13;
        return r18;
    L49:
        r15 = r6.j;
        goto L50
    L45:
        r11 = r6.i;
        goto L46
    L41:
        r10 = r6.h;
        goto L42
    L21:
        if (r13 < r9) goto L38;
        if (r13 != r9) goto L33;
        int r19 = r21.a(r6.k.a);
        if (r19 != (-1)) goto L27;
    L28:
        r21.a(r14.a, this.k);
        if (r14.a() == false) goto L31;
        long r23 = this.k.a(r14.b, r14.c);
    L32:
        lh r24 = r6.a(r14, r6.s, r6.s, r6.d, r23 - r6.s, r6.h, r6.i, r6.j).a(r14);
    L37:
        r24.q = r23;
        return r24;
    L31:
        r23 = this.k.d;
        goto L32
    L27:
        if (r21.a(r19, this.k).c != r21.a(r14.a, this.k).c) goto L28;
        return r6;
    L33:
        a1.b(!r14.a());
        long r110 = Math.max(0, r6.r - (r13 - r9));
        r23 = r6.q;
        if (r6.k.equals(r6.b) == false) goto L36;
        r23 = r13 + r110;
    L36:
        r24 = r6.a(r14, r13, r13, r13, r110, r6.h, r6.i, r6.j);
        goto L37
    L15:
        r8 = r6.b;
    L7:
        r3 = true;
        goto L8
    }

    private nh.f a(int r24, lh r25, int r26) {
        go.b r2 = new go.b();
        if (r25.a.c() == true) goto L5;
        Object r5 = r25.b.a;
        r25.a.a(r5, r2);
        int r3 = r2.c;
        int r6 = r25.a.a(r5);
        int r11 = r3;
        Object r13 = r5;
        int r14 = r6;
        Object r10 = r25.a.a(r3, this.a).a;
        od r12 = this.a.c;
    L6:
        if (r24 != 0) goto L16;
        long r7 = r2.f + r2.d;
        if (r25.b.a() == false) goto L11;
        wd.a r4 = r25.b;
        long r8 = r2.a(r4.b, r4.c);
    L18:
        long r9 = r8;
        r7 = b(r25);
    L21:
        long r15 = r2.b(r9);
        long r17 = r2.b(r7);
        wd.a r1 = r25.b;
        return new nh.f(r10, r11, r12, r13, r14, r15, r17, r1.b, r1.c);
    L11:
        if (r25.b.e != (-1)) goto L13;
    L20:
        r9 = r7;
        goto L21
    L13:
        if (this.G.b.a() == false) goto L20;
        r7 = b(this.G);
        goto L20
    L16:
        if (r25.b.a() == false) goto L19;
        r8 = r25.s;
        goto L18
    L19:
        r7 = r2.f + r25.s;
        goto L20
    L5:
        r11 = r26;
        r10 = null;
        r12 = null;
        r13 = null;
        r14 = -1;
        goto L6
    }

    private List a(int r8, List r9) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r9.size()) goto L6;
        ae.c r2 = new ae.c((wd) r9.get(r1), this.m);
        r0.add(r2);
        this.l.add(r1 + r8, new a(r2.b, r2.a.i()));
        r1 = r1 + 1;
        goto L4
    L6:
        this.B = this.B.b(r8, r0.size());
        return r0;
    }

    private static /* synthetic */ void a(int r0, nh.c r1) {
        r1.c(r0);
    }

    private static /* synthetic */ void a(int r0, nh.f r1, nh.f r2, nh.c r3) {
        r3.e(r0);
        r3.a(r1, r2, r0);
    }

    private void a(c8.e r13) {
        int r1 = this.w - r13.c;
        this.w = r1;
        boolean r3 = true;
        if (r13.d == false) goto L6;
        this.x = r13.e;
        this.y = true;
    L6:
        if (r13.f == false) goto L8;
        this.z = r13.g;
    L8:
        if (r1 != 0) goto L47;
        go r2 = r13.b.a;
        if (this.G.a.c() == true) goto L15;
        if (r2.c() == false) goto L15;
        this.H = -1;
        this.f819J = 0;
        this.I = 0;
    L15:
        if (r2.c() == true) goto L25;
        List r4 = ((ph) r2).d();
        if (r4.size() != this.l.size()) goto L19;
        boolean r5 = true;
    L20:
        a1.b(r5);
        int r6 = 0;
    L22:
        if (r6 >= r4.size()) goto L25;
        a.a((a) this.l.get(r6), (go) r4.get(r6));
        r6 = r6 + 1;
        goto L22
    L19:
        r5 = false;
    L25:
        if (this.y == true) goto L27;
        long r7 = -9223372036854775807L;
        boolean r8 = false;
    L44:
        this.y = false;
        a(r13.b, 1, this.z, false, r8, this.x, r7, -1);
        return;
    L27:
        if (r13.b.b.equals(this.G.b) == true) goto L29;
    L32:
        if (r3 == true) goto L34;
        r7 = -9223372036854775807L;
    L42:
        r8 = r3;
        goto L44
    L34:
        if (r2.c() == false) goto L36;
    L39:
        long r9 = r13.b.d;
    L40:
        r7 = r9;
        goto L42
    L36:
        if (r13.b.b.a() == true) goto L39;
        lh r10 = r13.b;
        r9 = a(r2, r10.b, r10.d);
        goto L40
    L29:
        if (r13.b.d != this.G.s) goto L32;
        r3 = false;
        goto L32
    }

    private void a(final lh r14, final int r15, final int r16, boolean r17, boolean r18, final int r19, long r20, int r22) {
        lh r9 = this.G;
        this.G = r14;
        Pair r0 = a(r14, r9, r18, r19, !r9.a.equals(r14.a));
        boolean r1 = ((Boolean) r0.first).booleanValue();
        final int r2 = ((Integer) r0.second).intValue();
        qd r3 = this.E;
        final od r4 = null;
        if (r1 == false) goto L11;
        if (r14.a.c() == true) goto L7;
        r4 = r14.a.a(r14.a.a(r14.b.a, this.k).c, this.a).c;
    L7:
        if (r4 == null) goto L9;
        r3 = r4.d;
        goto L11
    L9:
        r3 = qd.H;
    L11:
        if (r9.j.equals(r14.j) == true) goto L13;
        r3 = r3.a().a(r14.j).a();
    L13:
        boolean r5 = !r3.equals(this.E);
        this.E = r3;
        if (r9.a.equals(r14.a) == true) goto L16;
        this.i.a(0, new ys(r14, r15));
    L16:
        if (r18 == false) goto L18;
        final nh.f r6 = a(r19, r9, r22);
        final nh.f r7 = d(r20);
        this.i.a(11, new et(r19, r6, r7));
    L18:
        if (r1 == false) goto L21;
        this.i.a(1, new ft(r4, r2));
    L21:
        if (r9.f == r14.f) goto L25;
        this.i.a(10, new ks(r14));
        if (r14.f == null) goto L25;
        this.i.a(10, new ls(r14));
    L25:
        xo r8 = r9.i;
        xo r10 = r14.i;
        if (r8 == r10) goto L28;
        this.e.a(r10.d);
        final uo r11 = new uo(r14.i.c);
        this.i.a(2, new ms(r14, r11));
    L28:
        if (r5 == false) goto L31;
        final qd r12 = this.E;
        this.i.a(14, new ns(r12));
    L31:
        if (r9.g == r14.g) goto L34;
        this.i.a(3, new os(r14));
    L34:
        if (r9.e == r14.e) goto L36;
    L37:
        this.i.a(-1, new ps(r14));
    L39:
        if (r9.e == r14.e) goto L42;
        this.i.a(4, new qs(r14));
    L42:
        if (r9.l == r14.l) goto L45;
        this.i.a(5, new zs(r14, r16));
    L45:
        if (r9.m == r14.m) goto L48;
        this.i.a(6, new at(r14));
    L48:
        if (c(r9) == c(r14)) goto L51;
        this.i.a(7, new bt(r14));
    L51:
        if (r9.n.equals(r14.n) == true) goto L53;
        this.i.a(12, new ct(r14));
    L53:
        if (r17 == false) goto L55;
        this.i.a(-1, new dt());
    L55:
        X();
        this.i.a();
        if (r9.o == r14.o) goto L62;
        Iterator r13 = this.j.iterator();
    L59:
        if (r13.hasNext() == false) goto L62;
        ((z7) r13.next()).f(r14.o);
    L62:
        if (r9.p == r14.p) goto L67;
        Iterator r21 = this.j.iterator();
    L65:
        if (r21.hasNext() == false) goto L70;
        ((z7) r21.next()).g(r14.p);
        goto L65
    L70:
        return;
    L67:
        return;
    L36:
        if (r9.l == r14.l) goto L39;
        goto L37
    }

    private static /* synthetic */ void a(lh r0, int r1, nh.c r2) {
        r2.a(r0.l, r1);
    }

    private static /* synthetic */ void a(lh r0, nh.c r1) {
        r1.b(r0.f);
    }

    private static /* synthetic */ void a(lh r0, uo r1, nh.c r2) {
        r2.a(r0.h, r1);
    }

    private static /* synthetic */ void a(nh r1, nh.c r2, z8 r3) {
        r2.a(r1, new nh.d(r3));
    }

    private static /* synthetic */ void a(od r0, int r1, nh.c r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(qd r0, nh.c r1) {
        r1.a(r0);
    }

    private void a(List r18, int r19, long r20, boolean r22) {
        int r1 = U();
        long r2 = getCurrentPosition();
        boolean r5 = true;
        this.w++;
        if (this.l.isEmpty() == true) goto L5;
        b(0, this.l.size());
    L5:
        List r12 = a(0, r18);
        go r4 = R();
        if (r4.c() == true) goto L13;
        if (r19 < r4.b()) goto L13;
        throw new xa(r4, r19, r20);
    L13:
        if (r22 == false) goto L15;
        long r3 = -9223372036854775807L;
        int r13 = r4.a(this.v);
    L18:
        lh r0 = a(this.G, r4, a(r4, r13, r3));
        int r6 = r0.e;
        if (r13 == (-1)) goto L28;
        if (r6 == 1) goto L28;
        if (r4.c() == false) goto L24;
    L27:
        r6 = 4;
        goto L28
    L24:
        if (r13 >= r4.b()) goto L27;
        r6 = 2;
    L28:
        lh r7 = r0.a(r6);
        this.h.a(r12, r13, r2.a(r3), this.B);
        if (this.G.b.a.equals(r7.b.a) == false) goto L31;
    L33:
        r5 = false;
    L34:
        a(r7, 0, 1, false, r5, 4, a(r7), -1);
        return;
    L31:
        if (this.G.a.c() == true) goto L33;
    L15:
        if (r19 != (-1)) goto L17;
        r13 = r1;
        r3 = r2;
        goto L18
    L17:
        r13 = r19;
        r3 = r20;
        goto L18
    }

    private static /* synthetic */ void a(boolean r0, nh.c r1) {
        r1.b(r0);
    }

    private static long b(lh r7) {
        go.d r0 = new go.d();
        go.b r1 = new go.b();
        r7.a.a(r7.b.a, r1);
        if (r7.c != (-9223372036854775807L)) goto L6;
        return r7.a.a(r1.c, r0).c();
    L6:
        return r1.e() + r7.c;
    }

    private void b(int r3, int r4) {
        int r0 = r4 - 1;
    L3:
        if (r0 < r3) goto L5;
        this.l.remove(r0);
        r0 = r0 - 1;
        goto L3
    L5:
        this.B = this.B.a(r3, r4);
    }

    private /* synthetic */ void b(c8.e r1) {
        a(r1);
    }

    private static /* synthetic */ void b(lh r0, int r1, nh.c r2) {
        r2.a(r0.a, r1);
    }

    private static /* synthetic */ void b(lh r0, nh.c r1) {
        r1.a(r0.f);
    }

    private /* synthetic */ void b(nh.c r2) {
        r2.a(this.E);
    }

    private /* synthetic */ void c(final c8.e r3) {
        this.f.a(new ts(this, r3));
    }

    private static /* synthetic */ void c(lh r1, nh.c r2) {
        r2.e(r1.g);
        r2.c(r1.g);
    }

    private static /* synthetic */ void c(nh.c r2) {
        r2.a(y7.a(new e8(1), 1003));
    }

    private static boolean c(lh r2) {
        if (r2.e == 3) goto L5;
    L9:
        return false;
    L5:
        if (r2.l == false) goto L9;
        if (r2.m != 0) goto L9;
        return true;
    }

    private nh.f d(long r14) {
        int r2 = t();
        Object r1 = null;
        if (this.G.a.c() == true) goto L5;
        lh r0 = this.G;
        Object r3 = r0.b.a;
        r0.a.a(r3, this.k);
        int r4 = this.G.a.a(r3);
        Object r5 = this.G.a.a(r2, this.a).a;
        int r6 = r4;
        Object r7 = r3;
        r1 = r5;
        od r8 = this.a.c;
    L6:
        long r9 = r2.b(r14);
        if (this.G.b.a() == false) goto L9;
        long r10 = r2.b(b(this.G));
    L10:
        wd.a r15 = this.G.b;
        return new nh.f(r1, r2, r8, r7, r6, r9, r10, r15.b, r15.c);
    L9:
        r10 = r9;
        goto L10
    L5:
        r8 = null;
        r7 = null;
        r6 = -1;
        goto L6
    }

    private static /* synthetic */ void d(lh r1, nh.c r2) {
        r2.b(r1.l, r1.e);
    }

    private /* synthetic */ void d(nh.c r2) {
        r2.a(this.D);
    }

    private static /* synthetic */ void e(lh r0, nh.c r1) {
        r1.b(r0.e);
    }

    private static /* synthetic */ void f(lh r0, nh.c r1) {
        r1.a(r0.m);
    }

    private static /* synthetic */ void g(lh r0, nh.c r1) {
        r1.d(c(r0));
    }

    private static /* synthetic */ void h(lh r0, nh.c r1) {
        r1.a(r0.n);
    }

    public static /* synthetic */ void i(lh r0, nh.c r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void j(lh r0, nh.c r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void k(lh r0, nh.c r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void l(a8 r0, c8.e r1) {
        r0.b(r1);
    }

    public static /* synthetic */ void m(nh.c r0) {
        c(r0);
    }

    public static /* synthetic */ void n(lh r0, nh.c r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void o(lh r0, nh.c r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void p(int r0, nh.f r1, nh.f r2, nh.c r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void q(lh r0, int r1, nh.c r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void r(int r0, nh.c r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void s(od r0, int r1, nh.c r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void t(lh r0, int r1, nh.c r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void v(nh r0, nh.c r1, z8 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void x(lh r0, nh.c r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void z(boolean r0, nh.c r1) {
        a(r0, r1);
    }

    @Override // com.applovin.impl.nh
    public uo A() {
        return new uo(this.G.i.c);
    }

    @Override // com.applovin.impl.nh
    public qd C() {
        return this.E;
    }

    @Override // com.applovin.impl.nh
    public int E() {
        if (d() == true) goto L7;
        return -1;
    L7:
        return this.G.b.b;
    }

    @Override // com.applovin.impl.nh
    public long F() {
        return this.r;
    }

    public boolean S() {
        return this.G.p;
    }

    public ab T() {
        return ab.h();
    }

    public y7 V() {
        return this.G.f;
    }

    public void W() {
        kc.c("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + yp.e + "] [" + d8.a() + "]");
        if (this.h.x() == true) goto L5;
        this.i.b(10, new vs());
    L5:
        this.i.b();
        this.f.a(null);
        r0 r0 = this.o;
        if (r0 == null) goto L8;
        this.q.a(r0);
    L8:
        lh r1 = this.G.a(1);
        this.G = r1;
        lh r2 = r1.a(r1.b);
        this.G = r2;
        r2.q = r2.s;
        this.G.r = 0;
    }

    @Override // com.applovin.impl.nh
    public mh a() {
        return this.G.n;
    }

    public oh a(oh.b r9) {
        return new oh(this.h, r9, this.G.a, t(), this.t, this.h.g());
    }

    @Override // com.applovin.impl.nh
    public void a(final int r3) {
        if (this.u == r3) goto L6;
        this.u = r3;
        this.h.a(r3);
        this.i.a(8, new ss(r3));
        X();
        this.i.a();
        return;
    }

    @Override // com.applovin.impl.nh
    public void a(int r12, long r13) {
        go r3 = this.G.a;
        if (r12 < 0) goto L19;
        if (r3.c() == false) goto L7;
    L8:
        int r5 = 1;
        this.w++;
        if (d() == false) goto L13;
        kc.d("ExoPlayerImpl", "seekTo ignored because an ad is playing");
        c8.e r0 = new c8.e(this.G);
        r0.a(1);
        this.g.a(r0);
        return;
    L13:
        if (o() == 1) goto L16;
        r5 = 2;
    L16:
        int r9 = t();
        lh r4 = a(this.G.a(r5), r3, a(r3, r12, r13));
        this.h.a(r3, r12, r2.a(r13));
        a(r4, 0, 1, true, true, 1, a(r4), r9);
        return;
    L7:
        if (r12 < r3.b()) goto L8;
    L19:
        throw new xa(r3, r12, r13);
    }

    @Override // com.applovin.impl.nh
    public void a(SurfaceView r1) {
    }

    @Override // com.applovin.impl.nh
    public void a(TextureView r1) {
    }

    public void a(nh.c r2) {
        this.i.a(r2);
    }

    @Override // com.applovin.impl.nh
    public void a(nh.e r1) {
        e(r1);
    }

    public void a(wd r1) {
        a(Collections.singletonList(r1));
    }

    public void a(we r3) {
        qd r4 = this.E.a().a(r3).a();
        if (r4.equals(this.E) == false) goto L5;
        return;
    L5:
        this.E = r4;
        this.i.b(14, new xs(this));
    }

    public void a(z7 r2) {
        this.j.add(r2);
    }

    public void a(List r2) {
        a(r2, true);
    }

    public void a(List r7, boolean r8) {
        a(r7, -1, -9223372036854775807L, r8);
    }

    @Override // com.applovin.impl.nh
    public void a(boolean r3) {
        a(r3, 0, 1);
    }

    public void a(boolean r13, int r14, int r15) {
        lh r0 = this.G;
        if (r0.l == r13) goto L5;
    L7:
        this.w++;
        lh r3 = r0.a(r13, r14);
        this.h.a(r13, r14);
        a(r3, 0, r15, false, false, 5, -9223372036854775807L, -1);
        return;
    L5:
        if (r0.m != r14) goto L7;
    }

    public void a(boolean r13, y7 r14) {
        if (r13 == false) goto L5;
        lh r15 = a(0, this.l.size()).a(null);
    L6:
        lh r16 = r15.a(1);
        if (r14 == null) goto L9;
        r16 = r16.a(r14);
    L9:
        lh r3 = r16;
        this.w++;
        this.h.G();
        if (r3.a.c() == true) goto L12;
    L14:
        boolean r7 = false;
    L15:
        a(r3, 0, 1, false, r7, 4, a(r3), -1);
        return;
    L12:
        if (this.G.a.c() == true) goto L14;
        r7 = true;
        goto L15
    L5:
        lh r17 = this.G;
        r15 = r17.a(r17.b);
        r15.q = r15.s;
        r15.r = 0;
        goto L6
    }

    @Override // com.applovin.impl.nh
    public void b() {
        lh r0 = this.G;
        if (r0.e == 1) goto L5;
        return;
    L5:
        lh r1 = r0.a(null);
        if (r1.a.c() == false) goto L8;
        int r2 = 4;
    L9:
        lh r4 = r1.a(r2);
        this.w++;
        this.h.v();
        a(r4, 1, 1, false, false, 5, -9223372036854775807L, -1);
        return;
    L8:
        r2 = 2;
        goto L9
    }

    @Override // com.applovin.impl.nh
    public void b(SurfaceView r1) {
    }

    @Override // com.applovin.impl.nh
    public void b(TextureView r1) {
    }

    @Override // com.applovin.impl.nh
    public void b(nh.e r1) {
        a(r1);
    }

    @Override // com.applovin.impl.nh
    public void b(final boolean r3) {
        if (this.v == r3) goto L6;
        this.v = r3;
        this.h.f(r3);
        this.i.a(9, new rs(r3));
        X();
        this.i.a();
        return;
    }

    @Override // com.applovin.impl.nh
    public /* bridge */ /* synthetic */ kh c() {
        return V();
    }

    public void c(long r2) {
        this.h.a(r2);
    }

    @Override // com.applovin.impl.nh
    public boolean d() {
        return this.G.b.a();
    }

    @Override // com.applovin.impl.nh
    public long e() {
        return this.s;
    }

    public void e(nh.c r2) {
        this.i.b(r2);
    }

    @Override // com.applovin.impl.nh
    public int f() {
        if (d() == true) goto L7;
        return -1;
    L7:
        return this.G.b.c;
    }

    @Override // com.applovin.impl.nh
    public long g() {
        if (d() == false) goto L10;
        lh r0 = this.G;
        r0.a.a(r0.b.a, this.k);
        lh r1 = this.G;
        if (r1.c != (-9223372036854775807L)) goto L8;
        return r1.a.a(t(), this.a).b();
    L8:
        return this.k.d() + r2.b(this.G.c);
    L10:
        return getCurrentPosition();
    }

    @Override // com.applovin.impl.nh
    public long getCurrentPosition() {
        return r2.b(a(this.G));
    }

    @Override // com.applovin.impl.nh
    public long getDuration() {
        if (d() == false) goto L7;
        lh r0 = this.G;
        wd.a r1 = r0.b;
        r0.a.a(r1.a, this.k);
        return r2.b(this.k.a(r1.b, r1.c));
    L7:
        return G();
    }

    @Override // com.applovin.impl.nh
    public long h() {
        return r2.b(this.G.r);
    }

    @Override // com.applovin.impl.nh
    public nh.b i() {
        return this.D;
    }

    @Override // com.applovin.impl.nh
    public int j() {
        return this.G.m;
    }

    @Override // com.applovin.impl.nh
    public qo k() {
        return this.G.h;
    }

    @Override // com.applovin.impl.nh
    public boolean l() {
        return this.G.l;
    }

    @Override // com.applovin.impl.nh
    public int m() {
        return this.u;
    }

    @Override // com.applovin.impl.nh
    public go n() {
        return this.G.a;
    }

    @Override // com.applovin.impl.nh
    public int o() {
        return this.G.e;
    }

    @Override // com.applovin.impl.nh
    public Looper p() {
        return this.p;
    }

    @Override // com.applovin.impl.nh
    public long q() {
        return 3000;
    }

    @Override // com.applovin.impl.nh
    public boolean r() {
        return this.v;
    }

    @Override // com.applovin.impl.nh
    public long s() {
        if (this.G.a.c() == true) goto L5;
        lh r0 = this.G;
        if (r0.k.d != r0.b.d) goto L9;
        long r1 = r0.q;
        if (this.G.k.a() == false) goto L16;
        lh r2 = this.G;
        go.b r3 = r2.a.a(r2.k.a, this.k);
        long r4 = r3.b(this.G.k.b);
        if (r4 != Long.MIN_VALUE) goto L15;
        r1 = r3.d;
        goto L16
    L15:
        r1 = r4;
    L16:
        lh r5 = this.G;
        return r2.b(a(r5.a, r5.k, r1));
    L9:
        return r0.a.a(t(), this.a).d();
    L5:
        return this.f819J;
    }

    @Override // com.applovin.impl.nh
    public int t() {
        int r0 = U();
        if (r0 != (-1)) goto L6;
        return 0;
    L6:
        return r0;
    }

    @Override // com.applovin.impl.nh
    public int v() {
        if (this.G.a.c() == true) goto L5;
        lh r0 = this.G;
        return r0.a.a(r0.b.a);
    L5:
        return this.I;
    }

    @Override // com.applovin.impl.nh
    public /* bridge */ /* synthetic */ List x() {
        return T();
    }

    @Override // com.applovin.impl.nh
    public yq z() {
        return yq.f;
    }
}
