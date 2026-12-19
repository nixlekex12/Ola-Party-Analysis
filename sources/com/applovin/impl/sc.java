package com.applovin.impl;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class sc extends z3 {
    private final wd j;
    private final boolean k;
    private final go.d l;
    private final go.b m;
    private a n;
    private rc o;
    private boolean p;
    private boolean q;
    private boolean r;

    private static final class a extends g9 {
        public static final Object g = null;
        private final Object d;
        private final Object f;

        static {
            g = new Object();
        }

        private a(go r1, Object r2, Object r3) {
            super(r1);
            this.d = r2;
            this.f = r3;
        }

        public static a a(go r1, Object r2, Object r3) {
            return new a(r1, r2, r3);
        }

        public static a a(od r3) {
            return new a(new b(r3), go.d.s, g);
        }

        static /* synthetic */ Object a(a r0) {
            return r0.f;
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public int a(Object r3) {
            go r0 = this.c;
            if (g.equals(r3) == false) goto L8;
            Object r1 = this.f;
            if (r1 == null) goto L8;
            r3 = r1;
        L8:
            return r0.a(r3);
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public go.b a(int r2, go.b r3, boolean r4) {
            this.c.a(r2, r3, r4);
            if (yp.a(r3.b, this.f) == false) goto L6;
            if (r4 == false) goto L6;
            r3.b = g;
        L6:
            return r3;
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public go.d a(int r2, go.d r3, long r4) {
            this.c.a(r2, r3, r4);
            if (yp.a(r3.a, this.d) == false) goto L5;
            r3.a = go.d.s;
        L5:
            return r3;
        }

        public a a(go r4) {
            return new a(r4, this.d, this.f);
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public Object b(int r2) {
            Object r3 = this.c.b(r2);
            if (yp.a(r3, this.f) == true) goto L5;
            return r3;
        L5:
            return g;
        }
    }

    public static final class b extends go {
        private final od c;

        public b(od r1) {
            this.c = r1;
        }

        @Override // com.applovin.impl.go
        public int a() {
            return 1;
        }

        @Override // com.applovin.impl.go
        public int a(Object r2) {
            if (r2 != a.g) goto L5;
            return 0;
        L5:
            return -1;
        }

        @Override // com.applovin.impl.go
        public go.b a(int r12, go.b r13, boolean r14) {
            Object r15 = null;
            if (r14 == false) goto L5;
            Integer r2 = 0;
        L6:
            if (r14 == false) goto L8;
            r15 = a.g;
        L8:
            r13.a(r2, r15, 0, -9223372036854775807L, 0, u.h, true);
            return r13;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.applovin.impl.go
        public go.d a(int r22, go.d r23, long r24) {
            r23.a(go.d.s, this.c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0, -9223372036854775807L, 0, 0, 0);
            r23.m = true;
            return r23;
        }

        @Override // com.applovin.impl.go
        public int b() {
            return 1;
        }

        @Override // com.applovin.impl.go
        public Object b(int r1) {
            return a.g;
        }
    }

    public sc(wd r2, boolean r3) {
        this.j = r2;
        if (r3 == true) goto L5;
    L7:
        boolean r4 = false;
    L8:
        this.k = r4;
        this.l = new go.d();
        this.m = new go.b();
        go r5 = r2.d();
        if (r5 == null) goto L11;
        this.n = a.a(r5, null, null);
        this.r = true;
        return;
    L11:
        this.n = a.a(r2.a());
        return;
    L5:
        if (r2.c() == false) goto L7;
        r4 = true;
        goto L8
    }

    private Object a(Object r2) {
        if (a.a(this.n) != null) goto L5;
        return r2;
    L5:
        if (a.a(this.n).equals(r2) == true) goto L7;
        return r2;
    L7:
        return a.g;
    }

    private void a(long r7) {
        rc r0 = this.o;
        int r1 = this.n.a(r0.a.a);
        if (r1 != (-1)) goto L5;
        return;
    L5:
        long r2 = this.n.a(r1, this.m).d;
        if (r2 != (-9223372036854775807L)) goto L8;
    L10:
        r0.e(r7);
        return;
    L8:
        if (r7 < r2) goto L10;
        r7 = Math.max(0, r2 - 1);
        goto L10
    }

    private Object b(Object r2) {
        if (a.a(this.n) != null) goto L5;
        return r2;
    L5:
        if (r2.equals(a.g) == true) goto L7;
        return r2;
    L7:
        return a.a(this.n);
    }

    @Override // com.applovin.impl.wd
    public od a() {
        return this.j.a();
    }

    @Override // com.applovin.impl.wd
    public /* bridge */ /* synthetic */ rd a(wd.a r1, n0 r2, long r3) {
        return b(r1, r2, r3);
    }

    @Override // com.applovin.impl.z3
    protected /* bridge */ /* synthetic */ wd.a a(Object r1, wd.a r2) {
        return a((Void) r1, r2);
    }

    protected wd.a a(Void r1, wd.a r2) {
        return r2.b(a(r2.a));
    }

    @Override // com.applovin.impl.wd
    public void a(rd r2) {
        ((rc) r2).i();
        if (r2 != this.o) goto L6;
        this.o = null;
        return;
    }

    @Override // com.applovin.impl.z3, com.applovin.impl.b2
    public void a(yo r2) {
        super.a(r2);
        if (this.k == true) goto L6;
        this.p = true;
        a(null, this.j);
        return;
    }

    protected void a(Void r13, wd r14, go r15) {
        if (this.q == false) goto L8;
        this.n = this.n.a(r15);
        rc r16 = this.o;
        if (r16 == null) goto L27;
        a(r16.c());
    L27:
        wd.a r17 = null;
    L28:
        this.r = true;
        this.q = true;
        a(this.n);
        if (r17 == null) goto L32;
        ((rc) a1.a(this.o)).a(r17);
        return;
    L32:
        return;
    L8:
        if (r15.c() == true) goto L10;
        r15.a(0, this.l);
        long r0 = this.l.c();
        Object r18 = this.l.a;
        rc r2 = this.o;
        if (r2 == null) goto L19;
        long r3 = r2.d();
        this.n.a(this.o.a.a, this.m);
        long r4 = this.m.e() + r3;
        if (r4 == this.n.a(0, this.l).c()) goto L19;
        long r10 = r4;
    L20:
        Pair r19 = r15.a(this.l, this.m, 0, r10);
        Object r1 = r19.first;
        long r5 = ((Long) r19.second).longValue();
        if (this.r == false) goto L23;
        a r110 = this.n.a(r15);
    L24:
        this.n = r110;
        rc r111 = this.o;
        if (r111 == null) goto L27;
        a(r5);
        wd.a r112 = r111.a;
        r17 = r112.b(b(r112.a));
        goto L28
    L23:
        r110 = a.a(r15, r18, r1);
    L19:
        r10 = r0;
        goto L20
    L10:
        if (this.r == false) goto L12;
        a r113 = this.n.a(r15);
    L13:
        this.n = r113;
        goto L27
    L12:
        r113 = a.a(r15, go.d.s, a.g);
        goto L13
    }

    public rc b(wd.a r2, n0 r3, long r4) {
        rc r0 = new rc(r2, r3, r4);
        r0.a(this.j);
        if (this.q == false) goto L5;
        r0.a(r2.b(b(r2.a)));
    L8:
        return r0;
    L5:
        this.o = r0;
        if (this.p == true) goto L8;
        this.p = true;
        a(null, this.j);
        goto L8
    }

    @Override // com.applovin.impl.wd
    public void b() {
    }

    @Override // com.applovin.impl.z3
    protected /* bridge */ /* synthetic */ void b(Object r1, wd r2, go r3) {
        a((Void) r1, r2, r3);
    }

    @Override // com.applovin.impl.z3, com.applovin.impl.b2
    public void h() {
        this.q = false;
        this.p = false;
        super.h();
    }

    public go i() {
        return this.n;
    }
}
