package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class nf implements o7 {
    private final yg a;
    private final of.a b;
    private final String c;
    private ro d;
    private String e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public nf() {
        this(null);
    }

    public nf(String r4) {
        this.f = 0;
        yg r1 = new yg(4);
        this.a = r1;
        r1.c()[0] = -1;
        this.b = new of.a();
        this.l = -9223372036854775807L;
        this.c = r4;
    }

    private void b(yg r9) {
        byte[] r0 = r9.c();
        int r1 = r9.d();
        int r2 = r9.e();
    L3:
        if (r1 >= r2) goto L19;
        byte r3 = r0[r1];
        if ((r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L7;
        boolean r4 = true;
    L9:
        if (this.i == true) goto L11;
    L13:
        boolean r5 = false;
    L14:
        this.i = r4;
        if (r5 == true) goto L16;
        r1 = r1 + 1;
        goto L3
    L16:
        r9.f(r1 + 1);
        this.i = false;
        this.a.c()[1] = r0[r1];
        this.g = 2;
        this.f = 1;
        return;
    L11:
        if ((r3 & 224) != 224) goto L13;
        r5 = true;
        goto L14
    L7:
        r4 = false;
        goto L9
    L19:
        r9.f(r2);
    }

    private void c(yg r8) {
        int r0 = Math.min(r8.a(), this.k - this.g);
        this.d.a(r8, r0);
        int r9 = this.g + r0;
        this.g = r9;
        int r4 = this.k;
        if (r9 >= r4) goto L5;
        return;
    L5:
        long r1 = this.l;
        if (r1 == (-9223372036854775807L)) goto L8;
        this.d.a(r1, 1, r4, 0, null);
        this.l += this.j;
    L8:
        this.g = 0;
        this.f = 0;
    }

    private void d(yg r8) {
        int r0 = Math.min(r8.a(), 4 - this.g);
        r8.a(this.a.c(), this.g, r0);
        int r9 = this.g + r0;
        this.g = r9;
        if (r9 >= 4) goto L5;
        return;
    L5:
        this.a.f(0);
        if (this.b.a(this.a.j()) == true) goto L9;
        this.g = 0;
        this.f = 1;
        return;
    L9:
        of.a r10 = this.b;
        this.k = r10.c;
        if (this.h == true) goto L12;
        this.j = (((long) r10.g) * 1000000) / ((long) r10.d);
        d9 r11 = new d9.b().c(this.e).f(this.b.b).i(4096).c(this.b.e).n(this.b.d).e(this.c).a();
        this.d.a(r11);
        this.h = true;
    L12:
        this.a.f(0);
        this.d.a(this.a, 4);
        this.f = 2;
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
        this.l = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.l = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r2, ep.d r3) {
        r3.a();
        this.e = r3.b();
        this.d = r2.a(r3.c(), 1);
    }

    @Override // com.applovin.impl.o7
    public void a(yg r3) {
        a1.b(this.d);
    L4:
        if (r3.a() <= 0) goto L16;
        int r0 = this.f;
        if (r0 != 0) goto L8;
        b(r3);
        goto L4
    L8:
        if (r0 != 1) goto L10;
        d(r3);
        goto L4
    L10:
        if (r0 != 2) goto L13;
        c(r3);
        goto L4
    L13:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
