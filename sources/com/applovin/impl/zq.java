package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class zq extends wl {
    private final yg b;
    private final yg c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public zq(ro r2) {
        super(r2);
        this.b = new yg(uf.a);
        this.c = new yg(4);
    }

    @Override // com.applovin.impl.wl
    protected boolean a(yg r4) {
        int r5 = r4.w();
        int r0 = (r5 >> 4) & 15;
        int r6 = r5 & 15;
        if (r6 != 7) goto L10;
        this.g = r0;
        if (r0 == 5) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new wl.a("Video format not supported: " + r6);
    }

    @Override // com.applovin.impl.wl
    protected boolean b(yg r11, long r12) {
        int r0 = r11.w();
        long r4 = r12 + (((long) r11.k()) * 1000);
        if (r0 == 0) goto L5;
    L8:
        if (r0 == 1) goto L10;
    L25:
        return false;
    L10:
        if (this.e == false) goto L25;
        if (this.g != 1) goto L14;
        int r6 = 1;
    L16:
        if (this.f == true) goto L19;
        if (r6 != 0) goto L19;
        return false;
    L19:
        byte[] r1 = this.c.c();
        r1[0] = 0;
        r1[1] = 0;
        r1[2] = 0;
        int r2 = 4 - this.d;
        int r7 = 0;
    L21:
        if (r11.a() <= 0) goto L23;
        r11.a(this.c.c(), r2, this.d);
        this.c.f(0);
        int r3 = this.c.A();
        this.b.f(0);
        this.a.a(this.b, 4);
        this.a.a(r11, r3);
        r7 = (r7 + 4) + r3;
        goto L21
    L23:
        this.a.a(r4, r6, r7, 0, null);
        this.f = true;
        return true;
    L14:
        r6 = 0;
        goto L16
    L5:
        if (this.e == true) goto L8;
        yg r5 = new yg(new byte[r11.a()]);
        r11.a(r5.c(), 0, r11.a());
        v1 r13 = v1.b(r5);
        this.d = r13.b;
        d9 r14 = new d9.b().f("video/avc").a(r13.f).q(r13.c).g(r13.d).b(r13.e).a(r13.a).a();
        this.a.a(r14);
        this.e = true;
        return false;
    }
}
