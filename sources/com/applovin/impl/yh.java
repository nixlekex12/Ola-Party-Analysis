package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class yh extends b2 implements xh.b {
    private final od g;
    private final od.g h;
    private final g5.a i;
    private final wh.a j;
    private final z6 k;
    private final hc l;
    private final int m;
    private boolean n;
    private long o;
    private boolean p;
    private boolean q;
    private yo r;

    class a extends g9 {
        final /* synthetic */ yh d;

        a(yh r1, go r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public go.b a(int r1, go.b r2, boolean r3) {
            super.a(r1, r2, r3);
            r2.g = true;
            return r2;
        }

        @Override // com.applovin.impl.g9, com.applovin.impl.go
        public go.d a(int r1, go.d r2, long r3) {
            super.a(r1, r2, r3);
            r2.m = true;
            return r2;
        }
    }

    public static final class b implements yd {
        private final g5.a a;
        private wh.a b;
        private a7 c;
        private hc d;
        private int e;
        private String f;
        private Object g;

        public b(g5.a r2) {
            this(r2, new a6());
        }

        public b(g5.a r2, final m8 r3) {
            this(r2, new za0(r3));
        }

        public b(g5.a r1, wh.a r2) {
            this.a = r1;
            this.b = r2;
            this.c = new x5();
            this.d = new e6();
            this.e = 1048576;
        }

        private static /* synthetic */ wh a(m8 r1) {
            return new o2(r1);
        }

        public static /* synthetic */ wh b(m8 r0) {
            return a(r0);
        }

        public yh a(od r9) {
            a1.a(r9.b);
            od.g r0 = r9.b;
            boolean r2 = true;
            if (r0.g == null) goto L5;
        L7:
            boolean r1 = false;
        L9:
            if (r0.e == null) goto L11;
        L13:
            r2 = false;
        L14:
            if (r1 == false) goto L18;
            if (r2 == false) goto L18;
            od.c r10 = r9.a().a(this.g);
        L17:
            od.c r11 = r10.a(this.f);
        L20:
            r9 = r11.a();
        L23:
            od r3 = r9;
            return new yh(r3, this.a, this.b, this.c.a(r3), this.d, this.e, null);
        L18:
            if (r1 == false) goto L21;
            r11 = r9.a().a(this.g);
            goto L20
        L21:
            if (r2 == false) goto L23;
            r10 = r9.a();
            goto L17
        L11:
            if (this.f == null) goto L13;
        L5:
            if (this.g == null) goto L7;
            r1 = true;
            goto L9
        }
    }

    private yh(od r2, g5.a r3, wh.a r4, z6 r5, hc r6, int r7) {
        this.h = (od.g) a1.a(r2.b);
        this.g = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.l = r6;
        this.m = r7;
        this.n = true;
        this.o = -9223372036854775807L;
    }

    /* synthetic */ yh(od r1, g5.a r2, wh.a r3, z6 r4, hc r5, int r6, a r7) {
        this(r1, r2, r3, r4, r5, r6);
    }

    private void i() {
        go r8 = new dk(this.o, this.p, false, this.q, null, this.g);
        if (this.n == false) goto L5;
        r8 = new a(this, r8);
    L5:
        a(r8);
    }

    @Override // com.applovin.impl.wd
    public od a() {
        return this.g;
    }

    @Override // com.applovin.impl.wd
    public rd a(wd.a r15, n0 r16, long r17) {
        g5 r2 = this.i.a();
        yo r0 = this.r;
        if (r0 == null) goto L6;
        r2.a(r0);
    L6:
        return new xh(this.h.a, r2, this.j.a(), this.k, a(r15), this.l, b(r15), this, r16, this.h.e, this.m);
    }

    @Override // com.applovin.impl.xh.b
    public void a(long r4, boolean r6, boolean r7) {
        if (r4 != (-9223372036854775807L)) goto L6;
        r4 = this.o;
    L6:
        if (this.n == false) goto L8;
    L14:
        this.o = r4;
        this.p = r6;
        this.q = r7;
        this.n = false;
        i();
        return;
    L8:
        if (this.o != r4) goto L14;
        if (this.p != r6) goto L14;
        if (this.q != r7) goto L14;
    }

    @Override // com.applovin.impl.wd
    public void a(rd r1) {
        ((xh) r1).t();
    }

    @Override // com.applovin.impl.b2
    protected void a(yo r1) {
        this.r = r1;
        this.k.b();
        i();
    }

    @Override // com.applovin.impl.wd
    public void b() {
    }

    @Override // com.applovin.impl.b2
    protected void h() {
        this.k.a();
    }
}
