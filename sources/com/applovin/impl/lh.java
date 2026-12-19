package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class lh {
    private static final wd.a t = null;
    public final go a;
    public final wd.a b;
    public final long c;
    public final long d;
    public final int e;
    public final y7 f;
    public final boolean g;
    public final qo h;
    public final xo i;
    public final List j;
    public final wd.a k;
    public final boolean l;
    public final int m;
    public final mh n;
    public final boolean o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    static {
        t = new wd.a(new Object());
    }

    public lh(go r4, wd.a r5, long r6, long r8, int r10, y7 r11, boolean r12, qo r13, xo r14, List r15, wd.a r16, boolean r17, int r18, mh r19, long r20, long r22, long r24, boolean r26, boolean r27) {
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r11;
        this.g = r12;
        this.h = r13;
        this.i = r14;
        this.j = r15;
        this.k = r16;
        this.l = r17;
        this.m = r18;
        this.n = r19;
        this.q = r20;
        this.r = r22;
        this.s = r24;
        this.o = r26;
        this.p = r27;
    }

    public static lh a(xo r26) {
        go r1 = go.a;
        wd.a r13 = t;
        return new lh(r1, r13, -9223372036854775807L, 0, 1, null, false, qo.d, r26, ab.h(), r13, false, 0, mh.d, 0, 0, 0, false, false);
    }

    public static wd.a a() {
        return t;
    }

    public lh a(int r29) {
        return new lh(this.a, this.b, this.c, this.d, r29, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(go r29) {
        return new lh(r29, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(mh r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, r29, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(wd.a r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, r29, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(wd.a r28, long r29, long r31, long r33, long r35, qo r37, xo r38, List r39) {
        return new lh(this.a, r28, r31, r33, this.e, this.f, this.g, r37, r38, r39, this.k, this.l, this.m, this.n, this.q, r35, r29, this.o, this.p);
    }

    public lh a(y7 r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, r29, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(boolean r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, r29, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh a(boolean r28, int r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, r28, r29, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public lh b(boolean r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, r29, this.p);
    }

    public lh c(boolean r29) {
        return new lh(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, r29);
    }
}
