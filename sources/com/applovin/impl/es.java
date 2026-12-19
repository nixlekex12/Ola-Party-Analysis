package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class es implements hj {
    private final long a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final long[] f;

    private es(long r10, int r12, long r13) {
        this(r10, r12, r13, -1, null);
    }

    private es(long r1, int r3, long r4, long r6, long[] r8) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.f = r8;
        this.d = r6;
        long r5 = -1;
        if (r6 == (-1)) goto L6;
        r5 = r1 + r6;
    L6:
        this.e = r5;
    }

    private long a(int r5) {
        return (this.c * ((long) r5)) / 100;
    }

    public static es a(long r22, long r24, of.a r26, yg r27) {
        int r3 = r26.g;
        int r4 = r26.d;
        int r5 = r27.j();
        if ((r5 & 1) != 1) goto L21;
        int r6 = r27.A();
        if (r6 == 0) goto L24;
        long r17 = yp.c(r6, ((long) r3) * 1000000, r4);
        if ((r5 & 6) != 6) goto L10;
        long r19 = r27.y();
        long[] r7 = new long[100];
        int r8 = 0;
    L12:
        if (r8 >= 100) goto L15;
        r7[r8] = r27.w();
        r8 = r8 + 1;
        goto L12
    L15:
        if (r22 == (-1)) goto L20;
        long r9 = r24 + r19;
        if (r22 == r9) goto L20;
        kc.d("XingSeeker", "XING data size mismatch: " + r22 + ", " + r9);
    L20:
        return new es(r24, r26.c, r17, r19, r7);
    L10:
        return new es(r24, r26.c, r17);
    L24:
        return null;
    L21:
        return null;
    }

    @Override // com.applovin.impl.hj
    public long a(long r12) {
        long r13 = r12 - this.a;
        if (b() == true) goto L5;
        return 0;
    L5:
        if (r13 <= this.b) goto L19;
        long[] r0 = (long[]) a1.b(this.f);
        double r14 = (r13 * 256.0d) / this.d;
        int r1 = yp.b(r0, (long) r14, true, true);
        long r2 = a(r1);
        long r4 = r0[r1];
        int r6 = r1 + 1;
        long r7 = a(r6);
        if (r1 != 99) goto L10;
        long r3 = 256;
    L12:
        if (r4 != r3) goto L14;
        double r15 = 0.0d;
    L16:
        return r2 + Math.round(r15 * (r7 - r2));
    L14:
        r15 = (r14 - r4) / (r3 - r4);
        goto L16
    L10:
        r3 = r0[r6];
        goto L12
    L19:
        return 0;
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r13) {
        if (b() == false) goto L5;
        long r14 = yp.b(r13, 0, this.c);
        double r0 = (r14 * 100.0d) / this.c;
        double r4 = 0.0d;
        if (r0 <= 0.0d) goto L18;
        if (r0 < 100.0d) goto L12;
        r4 = 256.0d;
        goto L18
    L12:
        int r2 = (int) r0;
        long[] r3 = (long[]) a1.b(this.f);
        double r5 = r3[r2];
        if (r2 != 99) goto L15;
        double r8 = 256.0d;
    L16:
        r4 = r5 + ((r0 - ((double) r2)) * (r8 - r5));
        goto L18
    L15:
        r8 = r3[r2 + 1];
    L18:
        return new ej.a(new gj(r14, this.a + yp.b(Math.round((r4 / 256.0d) * this.d), this.b, this.d - 1)));
    L5:
        return new ej.a(new gj(0, this.a + ((long) this.b)));
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        if (this.f == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.hj
    public long c() {
        return this.e;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.c;
    }
}
