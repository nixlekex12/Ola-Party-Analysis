package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class cp {
    private final int a;
    private final io b;
    private final yg c;
    private boolean d;
    private boolean e;
    private boolean f;
    private long g;
    private long h;
    private long i;

    cp(int r3) {
        this.a = r3;
        this.b = new io(0);
        this.g = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.c = new yg();
    }

    private int a(j8 r3) {
        this.c.a(yp.f);
        this.d = true;
        r3.b();
        return 0;
    }

    private long a(yg r8, int r9) {
        int r0 = r8.d();
        int r1 = r8.e();
    L4:
        if (r0 >= r1) goto L12;
        if (r8.c()[r0] != 71) goto L11;
        long r4 = fp.a(r8, r0, r9);
        if (r4 == (-9223372036854775807L)) goto L11;
        return r4;
    L11:
        r0 = r0 + 1;
        goto L4
    L12:
        return -9223372036854775807L;
    }

    private int b(j8 r9, qh r10, int r11) {
        int r1 = (int) Math.min(this.a, r9.a());
        long r4 = 0;
        if (r9.f() == r4) goto L6;
        r10.a = r4;
        return 1;
    L6:
        this.c.d(r1);
        r9.b();
        r9.c(this.c.c(), 0, r1);
        this.g = a(this.c, r11);
        this.e = true;
        return 0;
    }

    private long b(yg r9, int r10) {
        int r0 = r9.d();
        int r1 = r9.e();
        int r2 = r1 - 188;
    L4:
        if (r2 < r0) goto L12;
        if (fp.a(r9.c(), r0, r1, r2) == false) goto L11;
        long r5 = fp.a(r9, r2, r10);
        if (r5 == (-9223372036854775807L)) goto L11;
        return r5;
    L11:
        r2 = r2 - 1;
        goto L4
    L12:
        return -9223372036854775807L;
    }

    private int c(j8 r8, qh r9, int r10) {
        long r0 = r8.a();
        int r3 = (int) Math.min(this.a, r0);
        long r1 = r0 - ((long) r3);
        if (r8.f() == r1) goto L6;
        r9.a = r1;
        return 1;
    L6:
        this.c.d(r3);
        r8.b();
        r8.c(this.c.c(), 0, r3);
        this.h = b(this.c, r10);
        this.f = true;
        return 0;
    }

    public int a(j8 r7, qh r8, int r9) {
        if (r9 > 0) goto L6;
        return a(r7);
    L6:
        if (this.f == true) goto L10;
        return c(r7, r8, r9);
    L10:
        if (this.h != (-9223372036854775807L)) goto L14;
        return a(r7);
    L14:
        if (this.e == false) goto L16;
        long r10 = this.g;
        if (r10 == (-9223372036854775807L)) goto L20;
        long r0 = this.b.b(this.h) - this.b.b(r10);
        this.i = r0;
        if (r0 >= 0) goto L25;
        kc.d("TsDurationReader", "Invalid duration: " + this.i + ". Using TIME_UNSET instead.");
        this.i = -9223372036854775807L;
    L25:
        return a(r7);
    L20:
        return a(r7);
    L16:
        return b(r7, r8, r9);
    }

    public long a() {
        return this.i;
    }

    public io b() {
        return this.b;
    }

    public boolean c() {
        return this.d;
    }
}
