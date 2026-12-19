package com.applovin.impl;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class dj implements ep {
    private final cj a;
    private final yg b;
    private int c;
    private int d;
    private boolean e;
    private boolean f;

    public dj(cj r2) {
        this.a = r2;
        this.b = new yg(32);
    }

    @Override // com.applovin.impl.ep
    public void a() {
        this.f = true;
    }

    @Override // com.applovin.impl.ep
    public void a(io r2, k8 r3, ep.d r4) {
        this.a.a(r2, r3, r4);
        this.f = true;
    }

    @Override // com.applovin.impl.ep
    public void a(yg r7, int r8) {
        if ((r8 & 1) == 0) goto L5;
        boolean r9 = true;
    L7:
        if (r9 == false) goto L9;
        int r4 = r7.d() + r7.w();
    L11:
        if (this.f == false) goto L17;
        if (r9 == true) goto L14;
        return;
    L14:
        this.f = false;
        r7.f(r4);
        this.d = 0;
    L17:
        if (r7.a() <= 0) goto L45;
        int r10 = this.d;
        if (r10 < 3) goto L20;
        int r11 = Math.min(r7.a(), this.c - this.d);
        r7.a(this.b.c(), this.d, r11);
        int r3 = this.d + r11;
        this.d = r3;
        int r12 = this.c;
        if (r3 != r12) goto L17;
        if (this.e == true) goto L39;
        this.b.e(r12);
    L44:
        this.b.f(0);
        this.a.a(this.b);
        this.d = 0;
        goto L17
    L39:
        if (yp.a(this.b.c(), 0, this.c, -1) != 0) goto L40;
        this.b.e(this.c - 4);
        goto L44
    L40:
        this.f = true;
        return;
    L20:
        if (r10 != 0) goto L25;
        int r13 = r7.w();
        r7.f(r7.d() - 1);
        if (r13 != 255) goto L25;
        this.f = true;
        return;
    L25:
        int r14 = Math.min(r7.a(), 3 - this.d);
        r7.a(this.b.c(), this.d, r14);
        int r5 = this.d + r14;
        this.d = r5;
        if (r5 != 3) goto L17;
        this.b.f(0);
        this.b.e(3);
        this.b.g(1);
        int r15 = this.b.w();
        int r6 = this.b.w();
        if ((r15 & TJ.FLAG_FORCESSE3) == 0) goto L30;
        boolean r16 = true;
    L31:
        this.e = r16;
        this.c = (((r15 & 15) << 8) | r6) + 3;
        int r17 = this.b.b();
        int r18 = this.c;
        if (r17 >= r18) goto L17;
        this.b.a(Math.min(4098, Math.max(r18, this.b.b() * 2)));
        goto L17
    L30:
        r16 = false;
        goto L31
    L45:
        return;
    L9:
        r4 = -1;
        goto L11
    L5:
        r9 = false;
        goto L7
    }
}
