package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class m implements o7 {
    private final xg a;
    private final yg b;
    private final String c;
    private String d;
    private ro e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private d9 k;
    private int l;
    private long m;

    public m() {
        this(null);
    }

    public m(String r3) {
        xg r0 = new xg(new byte[16]);
        this.a = r0;
        this.b = new yg(r0.a);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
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
        if (r6.a() <= 0) goto L21;
        if (this.h == false) goto L7;
        int r0 = r6.w();
        if (r0 != 172) goto L13;
        boolean r2 = true;
    L14:
        this.h = r2;
        if (r0 == 64) goto L17;
        if (r0 != 65) goto L2;
    L17:
        if (r0 != 65) goto L19;
        r1 = true;
    L19:
        this.i = r1;
        return true;
    L13:
        r2 = false;
        goto L14
    L7:
        if (r6.w() != 172) goto L9;
        r1 = true;
    L9:
        this.h = r1;
        goto L2
    L21:
        return false;
    }

    private void c() {
        this.a.c(0);
        n.b r0 = n.a(this.a);
        d9 r1 = this.k;
        if (r1 != null) goto L5;
    L10:
        d9 r2 = new d9.b().c(this.d).f("audio/ac4").c(r0.c).n(r0.b).e(this.c).a();
        this.k = r2;
        this.e.a(r2);
    L11:
        this.l = r0.d;
        this.j = (((long) r0.e) * 1000000) / ((long) this.k.A);
        return;
    L5:
        if (r0.c != r1.z) goto L10;
        if (r0.b != r1.A) goto L10;
        if ("audio/ac4".equals(r1.m) == true) goto L11;
        goto L10
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.m = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.m = r3;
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
        if (r11.a() <= 0) goto L26;
        int r0 = this.f;
        if (r0 != 0) goto L7;
        if (b(r11) == false) goto L4;
        this.f = 1;
        this.b.c()[0] = -84;
        byte[] r1 = this.b.c();
        if (this.i == false) goto L24;
        int r2 = 65;
    L25:
        r1[1] = (byte) r2;
        this.g = 2;
        goto L4
    L24:
        r2 = 64;
        goto L25
    L7:
        if (r0 != 1) goto L8;
        if (a(r11, this.b.c(), 16) == false) goto L4;
        c();
        this.b.f(0);
        this.e.a(this.b, 16);
        this.f = 2;
        goto L4
    L8:
        if (r0 != 2) goto L4;
        int r3 = Math.min(r11.a(), this.l - this.g);
        this.e.a(r11, r3);
        int r4 = this.g + r3;
        this.g = r4;
        int r7 = this.l;
        if (r4 != r7) goto L4;
        long r5 = this.m;
        if (r5 == (-9223372036854775807L)) goto L15;
        this.e.a(r5, 1, r7, 0, null);
        this.m += this.j;
    L15:
        this.f = 0;
        goto L4
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
