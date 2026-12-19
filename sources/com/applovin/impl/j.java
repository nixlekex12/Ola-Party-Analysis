package com.applovin.impl;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class j implements o7 {
    private final xg a;
    private final yg b;
    private final String c;
    private String d;
    private ro e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private d9 j;
    private int k;
    private long l;

    public j() {
        this(null);
    }

    public j(String r3) {
        xg r0 = new xg(new byte[TJ.FLAG_FORCESSE3]);
        this.a = r0;
        this.b = new yg(r0.a);
        this.f = 0;
        this.l = -9223372036854775807L;
        this.c = r3;
    }

    private boolean a(yg r3, byte[] r4, int r5) {
        int r0 = Math.min(r3.a(), r5 - this.g);
        r3.a(r4, this.g, r0);
        int r6 = this.g + r0;
        this.g = r6;
        if (r6 != r5) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean b(yg r6) {
    L2:
        boolean r1 = false;
        if (r6.a() <= 0) goto L16;
        if (this.h == false) goto L7;
        int r0 = r6.w();
        if (r0 == 119) goto L12;
        if (r0 != 11) goto L9;
    L8:
        r1 = true;
    L9:
        this.h = r1;
        goto L2
    L12:
        this.h = false;
        return true;
    L7:
        if (r6.w() != 11) goto L9;
    L16:
        return false;
    }

    private void c() {
        this.a.c(0);
        k.b r0 = k.a(this.a);
        d9 r1 = this.j;
        if (r1 != null) goto L5;
    L10:
        d9 r2 = new d9.b().c(this.d).f(r0.a).c(r0.d).n(r0.c).e(this.c).a();
        this.j = r2;
        this.e.a(r2);
    L11:
        this.k = r0.e;
        this.i = (((long) r0.f) * 1000000) / ((long) this.j.A);
        return;
    L5:
        if (r0.d != r1.z) goto L10;
        if (r0.c != r1.A) goto L10;
        if (yp.a(r0.a, r1.m) == true) goto L11;
        goto L10
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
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
        this.d = r3.b();
        this.e = r2.a(r3.c(), 1);
    }

    @Override // com.applovin.impl.o7
    public void a(yg r11) {
        a1.b(this.e);
    L4:
        if (r11.a() <= 0) goto L22;
        int r0 = this.f;
        if (r0 != 0) goto L7;
        if (b(r11) == false) goto L4;
        this.f = 1;
        this.b.c()[0] = 11;
        this.b.c()[1] = 119;
        this.g = 2;
        goto L4
    L7:
        if (r0 != 1) goto L8;
        if (a(r11, this.b.c(), TJ.FLAG_FORCESSE3) == false) goto L4;
        c();
        this.b.f(0);
        this.e.a(this.b, TJ.FLAG_FORCESSE3);
        this.f = 2;
        goto L4
    L8:
        if (r0 != 2) goto L4;
        int r1 = Math.min(r11.a(), this.k - this.g);
        this.e.a(r11, r1);
        int r2 = this.g + r1;
        this.g = r2;
        int r7 = this.k;
        if (r2 != r7) goto L4;
        long r4 = this.l;
        if (r4 == (-9223372036854775807L)) goto L15;
        this.e.a(r4, 1, r7, 0, null);
        this.l += this.i;
    L15:
        this.f = 0;
        goto L4
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
