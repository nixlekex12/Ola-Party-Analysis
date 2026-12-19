package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
abstract class dl {
    private final eg a;
    private ro b;
    private k8 c;
    private gg d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private b j;
    private long k;
    private boolean l;
    private boolean m;

    static /* synthetic */ class a {
    }

    static class b {
        d9 a;
        gg b;

        b() {
        }
    }

    private static final class c implements gg {
        private c() {
        }

        /* synthetic */ c(a r1) {
            this();
        }

        @Override // com.applovin.impl.gg
        public long a(j8 r3) {
            return -1;
        }

        @Override // com.applovin.impl.gg
        public ej a() {
            return new ej.b(-9223372036854775807L);
        }

        @Override // com.applovin.impl.gg
        public void a(long r1) {
        }
    }

    public dl() {
        this.a = new eg();
        this.j = new b();
    }

    private void a() {
        a1.b(this.b);
        yp.a(this.c);
    }

    private boolean a(j8 r5) {
    L3:
        if (this.a.a(r5) == false) goto L4;
        this.k = r5.f() - this.f;
        if (a(this.a.b(), this.f, this.j) == false) goto L9;
        this.f = r5.f();
        goto L3
    L9:
        return true;
    L4:
        this.h = 3;
        return false;
    }

    private int b(j8 r14) {
        if (a(r14) == true) goto L6;
        return -1;
    L6:
        d9 r0 = this.j.a;
        this.i = r0.A;
        if (this.m == true) goto L9;
        this.b.a(r0);
        this.m = true;
    L9:
        gg r1 = this.j.b;
        if (r1 == null) goto L13;
    L11:
        this.d = r1;
    L20:
        this.h = 2;
        this.a.d();
        return 0;
    L13:
        if (r14.a() != (-1)) goto L15;
        r1 = new c(null);
        goto L11
    L15:
        fg r2 = this.a.a();
        if ((r2.b & 4) == 0) goto L18;
        boolean r10 = true;
    L19:
        this.d = new h6(this, this.f, r14.a(), r2.h + r2.i, r2.c, r10);
        goto L20
    L18:
        r10 = false;
        goto L19
    }

    private int b(j8 r17, qh r18) {
        long r2 = this.d.a(r17);
        if (r2 < 0) goto L7;
        r18.a = r2;
        return 1;
    L7:
        if (r2 >= (-1)) goto L10;
        c(-(r2 + 2));
    L10:
        if (this.l == true) goto L13;
        this.c.a((ej) a1.b(this.d.a()));
        this.l = true;
    L13:
        if (this.k <= 0) goto L15;
    L19:
        this.k = 0;
        yg r1 = this.a.b();
        long r3 = a(r1);
        if (r3 < 0) goto L24;
        long r4 = this.g;
        if ((r4 + r3) < this.e) goto L24;
        long r10 = a(r4);
        this.b.a(r1, r1.e());
        this.b.a(r10, 1, r1.e(), 0, null);
        this.e = -1;
    L24:
        this.g += r3;
        return 0;
    L15:
        if (this.a.a(r17) == true) goto L19;
        this.h = 3;
        return -1;
    }

    final int a(j8 r4, qh r5) {
        a();
        int r0 = this.h;
        if (r0 == 0) goto L18;
        if (r0 == 1) goto L15;
        if (r0 != 2) goto L8;
        yp.a(this.d);
        return b(r4, r5);
    L8:
        if (r0 != 3) goto L12;
        return -1;
    L12:
        throw new IllegalStateException();
    L15:
        r4.a((int) this.f);
        this.h = 2;
        return 0;
    L18:
        return b(r4);
    }

    protected long a(long r3) {
        return (r3 * 1000000) / ((long) this.i);
    }

    protected abstract long a(yg r1);

    final void a(long r4, long r6) {
        this.a.c();
        if (r4 != 0) goto L6;
        a(!this.l);
        return;
    L6:
        if (this.h == 0) goto L10;
        this.e = b(r6);
        ((gg) yp.a(this.d)).a(this.e);
        this.h = 2;
        return;
    }

    void a(k8 r1, ro r2) {
        this.c = r1;
        this.b = r2;
        a(true);
    }

    protected void a(boolean r5) {
        if (r5 == false) goto L5;
        this.j = new b();
        this.f = 0;
        int r6 = 0;
    L6:
        this.h = r6;
        this.e = -1;
        this.g = 0;
        return;
    L5:
        r6 = 1;
        goto L6
    }

    protected abstract boolean a(yg r1, long r2, b r4);

    protected long b(long r3) {
        return (((long) this.i) * r3) / 1000000;
    }

    protected void c(long r1) {
        this.g = r1;
    }
}
