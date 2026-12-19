package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class c7 implements o7 {
    private final yg a;
    private final String b;
    private String c;
    private ro d;
    private int e;
    private int f;
    private int g;
    private long h;
    private d9 i;
    private int j;
    private long k;

    public c7(String r3) {
        this.a = new yg(new byte[18]);
        this.e = 0;
        this.k = -9223372036854775807L;
        this.b = r3;
    }

    private boolean a(yg r3, byte[] r4, int r5) {
        int r0 = Math.min(r3.a(), r5 - this.f);
        r3.a(r4, this.f, r0);
        int r6 = this.f + r0;
        this.f = r6;
        if (r6 != r5) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean b(yg r6) {
    L3:
        if (r6.a() <= 0) goto L8;
        int r0 = this.g << 8;
        this.g = r0;
        int r1 = r0 | r6.w();
        this.g = r1;
        if (d7.a(r1) == false) goto L3;
        byte[] r7 = this.a.c();
        int r2 = this.g;
        r7[0] = (byte) ((r2 >> 24) & 255);
        r7[1] = (byte) ((r2 >> 16) & 255);
        r7[2] = (byte) ((r2 >> 8) & 255);
        r7[3] = (byte) (r2 & 255);
        this.f = 4;
        this.g = 0;
        return true;
    L8:
        return false;
    }

    private void c() {
        byte[] r0 = this.a.c();
        if (this.i != null) goto L5;
        d9 r1 = d7.a(r0, this.c, this.b, null);
        this.i = r1;
        this.d.a(r1);
    L5:
        this.j = d7.a(r0);
        this.h = (int) ((((long) d7.d(r0)) * 1000000) / ((long) this.i.A));
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.k = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.k = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r2, ep.d r3) {
        r3.a();
        this.c = r3.b();
        this.d = r2.a(r3.c(), 1);
    }

    @Override // com.applovin.impl.o7
    public void a(yg r11) {
        a1.b(this.d);
    L4:
        if (r11.a() <= 0) goto L24;
        int r0 = this.e;
        if (r0 != 0) goto L8;
        if (b(r11) == false) goto L4;
        this.e = 1;
        goto L4
    L8:
        if (r0 != 1) goto L9;
        if (a(r11, this.a.c(), 18) == false) goto L4;
        c();
        this.a.f(0);
        this.d.a(this.a, 18);
        this.e = 2;
        goto L4
    L9:
        if (r0 != 2) goto L17;
        int r1 = Math.min(r11.a(), this.j - this.f);
        this.d.a(r11, r1);
        int r2 = this.f + r1;
        this.f = r2;
        int r7 = this.j;
        if (r2 != r7) goto L4;
        long r4 = this.k;
        if (r4 == (-9223372036854775807L)) goto L15;
        this.d.a(r4, 1, r7, 0, null);
        this.k += this.h;
    L15:
        this.e = 0;
        goto L4
    L17:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }
}
