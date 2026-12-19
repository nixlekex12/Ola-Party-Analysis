package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class fg {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j;
    private final yg k;

    fg() {
        this.j = new int[255];
        this.k = new yg(255);
    }

    public void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean a(j8 r3) {
        return a(r3, -1);
    }

    public boolean a(j8 r9, long r10) {
        if (r9.f() != r9.d()) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        this.k.d(4);
    L8:
        if (r10 == (-1)) goto L12;
        if ((r9.f() + 4) < r10) goto L12;
    L18:
        if (r10 == (-1)) goto L22;
        if (r9.f() < r10) goto L22;
    L24:
        return false;
    L22:
        if (r9.b(1) == (-1)) goto L24;
    L12:
        if (l8.a(r9, this.k.c(), 0, 4, true) == false) goto L18;
        this.k.f(0);
        if (this.k.y() == 1332176723) goto L15;
        r9.a(1);
        goto L8
    L15:
        r9.b();
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public boolean a(j8 r7, boolean r8) {
        a();
        this.k.d(27);
        int r2 = 0;
        if (l8.a(r7, this.k.c(), 0, 27, r8) == true) goto L5;
    L21:
        return false;
    L5:
        if (this.k.y() != 1332176723) goto L21;
        int r0 = this.k.w();
        this.a = r0;
        if (r0 == 0) goto L13;
        if (r8 == false) goto L12;
        return false;
    L12:
        throw ah.a("unsupported bit stream revision");
    L13:
        this.b = this.k.w();
        this.c = this.k.n();
        this.d = this.k.p();
        this.e = this.k.p();
        this.f = this.k.p();
        int r1 = this.k.w();
        this.g = r1;
        this.h = r1 + 27;
        this.k.d(r1);
        if (l8.a(r7, this.k.c(), 0, this.g, r8) == true) goto L17;
        return false;
    L17:
        if (r2 >= this.g) goto L19;
        this.j[r2] = this.k.w();
        this.i += this.j[r2];
        r2 = r2 + 1;
        goto L17
    L19:
        return true;
    }
}
