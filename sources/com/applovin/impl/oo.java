package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class oo {
    public j6 a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public long[] k;
    public boolean[] l;
    public boolean m;
    public boolean[] n;
    public no o;
    public final yg p;
    public boolean q;
    public long r;
    public boolean s;

    public oo() {
        this.g = new long[0];
        this.h = new int[0];
        this.i = new int[0];
        this.j = new int[0];
        this.k = new long[0];
        this.l = new boolean[0];
        this.n = new boolean[0];
        this.p = new yg();
    }

    public long a(int r6) {
        return this.k[r6] + ((long) this.j[r6]);
    }

    public void a() {
        this.e = 0;
        this.r = 0;
        this.s = false;
        this.m = false;
        this.q = false;
        this.o = null;
    }

    public void a(int r2, int r3) {
        this.e = r2;
        this.f = r3;
        if (this.h.length >= r2) goto L6;
        this.g = new long[r2];
        this.h = new int[r2];
    L6:
        if (this.i.length >= r3) goto L9;
        int r4 = (r3 * 125) / 100;
        this.i = new int[r4];
        this.j = new int[r4];
        this.k = new long[r4];
        this.l = new boolean[r4];
        this.n = new boolean[r4];
        return;
    }

    public void a(j8 r4) {
        r4.d(this.p.c(), 0, this.p.e());
        this.p.f(0);
        this.q = false;
    }

    public void a(yg r4) {
        r4.a(this.p.c(), 0, this.p.e());
        this.p.f(0);
        this.q = false;
    }

    public void b(int r2) {
        this.p.d(r2);
        this.m = true;
        this.q = true;
    }

    public boolean c(int r2) {
        if (this.m == true) goto L5;
    L7:
        return false;
    L5:
        if (this.n[r2] == false) goto L7;
        return true;
    }
}
