package com.applovin.impl;

import java.util.Collections;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class wb implements o7 {
    private final String a;
    private final yg b;
    private final xg c;
    private ro d;
    private String e;
    private d9 f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private int t;
    private String u;

    public wb(String r3) {
        this.a = r3;
        yg r4 = new yg(Segment.SHARE_MINIMUM);
        this.b = r4;
        this.c = new xg(r4.c());
        this.k = -9223372036854775807L;
    }

    private static long a(xg r2) {
        return r2.a((r2.a(2) + 1) * 8);
    }

    private void a(int r2) {
        this.b.d(r2);
        this.c.a(this.b.c());
    }

    private void a(xg r9, int r10) {
        int r0 = r9.e();
        if ((r0 & 7) != 0) goto L5;
        this.b.f(r0 >> 3);
    L6:
        this.d.a(this.b, r10);
        long r2 = this.k;
        if (r2 == (-9223372036854775807L)) goto L10;
        this.d.a(r2, 1, r10, 0, null);
        this.k += this.s;
        return;
    L10:
        return;
    L5:
        r9.a(this.b.c(), 0, r10 * 8);
        this.b.f(0);
        goto L6
    }

    private void b(xg r3) {
        if (r3.f() == true) goto L6;
        this.l = true;
        f(r3);
    L9:
        if (this.m != 0) goto L19;
        if (this.n != 0) goto L17;
        a(r3, e(r3));
        if (this.p == false) goto L20;
        r3.d((int) this.q);
        return;
    L20:
        return;
    L17:
        throw ah.a(null, null);
    L19:
        throw ah.a(null, null);
    L6:
        if (this.l == true) goto L9;
    }

    private int c(xg r4) {
        int r0 = r4.b();
        a.b r1 = a.a(r4, true);
        this.u = r1.c;
        this.r = r1.a;
        this.t = r1.b;
        return r0 - r4.b();
    }

    private void d(xg r5) {
        int r1 = r5.a(3);
        this.o = r1;
        if (r1 != 0) goto L5;
        int r0 = 8;
    L22:
        r5.d(r0);
        return;
    L5:
        if (r1 != 1) goto L7;
        r0 = 9;
        goto L22
    L7:
        if (r1 != 3) goto L9;
    L19:
        r5.d(6);
        return;
    L9:
        if (r1 == 4) goto L19;
        if (r1 == 5) goto L19;
        if (r1 != 6) goto L14;
    L18:
        r5.d(1);
        return;
    L14:
        if (r1 == 7) goto L18;
        throw new IllegalStateException();
    }

    private int e(xg r4) {
        if (this.o != 0) goto L9;
        int r0 = 0;
    L5:
        int r1 = r4.a(8);
        r0 = r0 + r1;
        if (r1 == 255) goto L5;
        return r0;
    L9:
        throw ah.a(null, null);
    }

    private void f(xg r9) {
        int r1 = r9.a(1);
        if (r1 != 1) goto L5;
        int r3 = r9.a(1);
    L6:
        this.m = r3;
        if (r3 != 0) goto L36;
        if (r1 != 1) goto L11;
        a(r9);
    L11:
        if (r9.f() == false) goto L34;
        this.n = r9.a(6);
        int r4 = r9.a(4);
        int r5 = r9.a(3);
        if (r4 != 0) goto L32;
        if (r5 != 0) goto L32;
        if (r1 != 0) goto L20;
        int r6 = r9.e();
        int r7 = c(r9);
        r9.c(r6);
        byte[] r8 = new byte[(r7 + 7) / 8];
        r9.a(r8, 0, r7);
        d9 r2 = new d9.b().c(this.e).f("audio/mp4a-latm").a(this.u).c(this.t).n(this.r).a(Collections.singletonList(r8)).e(this.a).a();
        if (r2.equals(this.f) == true) goto L21;
        this.f = r2;
        this.s = 1024000000 / ((long) r2.A);
        this.d.a(r2);
    L21:
        d(r9);
        boolean r10 = r9.f();
        this.p = r10;
        this.q = 0;
        if (r10 == false) goto L28;
        if (r1 != 1) goto L25;
        this.q = a(r9);
    L25:
        boolean r0 = r9.f();
        this.q = (this.q << 8) + ((long) r9.a(8));
        if (r0 == true) goto L25;
    L28:
        if (r9.f() == false) goto L39;
        r9.d(8);
        return;
    L39:
        return;
    L20:
        r9.d(((int) a(r9)) - c(r9));
    L32:
        throw ah.a(null, null);
    L34:
        throw ah.a(null, null);
    L36:
        throw ah.a(null, null);
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.g = 0;
        this.k = -9223372036854775807L;
        this.l = false;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.k = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        this.d = r3.a(r4.c(), 1);
        this.e = r4.b();
    }

    @Override // com.applovin.impl.o7
    public void a(yg r7) {
        a1.b(this.d);
    L4:
        if (r7.a() <= 0) goto L30;
        int r0 = this.g;
        if (r0 != 0) goto L8;
        if (r7.w() != 86) goto L4;
        this.g = 1;
        goto L4
    L8:
        if (r0 != 1) goto L10;
        int r1 = r7.w();
        if ((r1 & 224) != 224) goto L25;
        this.j = r1;
        this.g = 2;
        goto L4
    L25:
        if (r1 == 86) goto L4;
    L15:
        this.g = 0;
        goto L4
    L10:
        if (r0 != 2) goto L11;
        int r2 = ((this.j & (-225)) << 8) | r7.w();
        this.i = r2;
        if (r2 <= this.b.c().length) goto L21;
        a(this.i);
    L21:
        this.h = 0;
        this.g = 3;
        goto L4
    L11:
        if (r0 != 3) goto L17;
        int r3 = Math.min(r7.a(), this.i - this.h);
        r7.a(this.c.a, this.h, r3);
        int r4 = this.h + r3;
        this.h = r4;
        if (r4 != this.i) goto L4;
        this.c.c(0);
        b(this.c);
        goto L15
    L17:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
