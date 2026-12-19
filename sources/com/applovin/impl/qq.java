package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class qq implements hj {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;

    private qq(long[] r1, long[] r2, long r3, long r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r5;
    }

    public static qq a(long r22, long r24, of.a r26, yg r27) {
        r27.g(10);
        int r4 = r27.j();
        if (r4 > 0) goto L5;
        return null;
    L5:
        int r6 = r26.d;
        long r7 = r4;
        if (r6 < 32000) goto L8;
        int r5 = 1152;
    L9:
        long r16 = yp.c(r7, 1000000 * ((long) r5), r6);
        int r8 = r27.C();
        int r9 = r27.C();
        int r10 = r27.C();
        r27.g(2);
        long r11 = r24 + ((long) r26.c);
        long[] r14 = new long[r8];
        long[] r15 = new long[r8];
        int r2 = 0;
        long r12 = r24;
    L10:
        if (r2 >= r8) goto L27;
        int r18 = r9;
        long r20 = r11;
        r14[r2] = (((long) r2) * r16) / ((long) r8);
        r15[r2] = Math.max(r12, r20);
        if (r10 != 1) goto L14;
        int r13 = r27.w();
    L25:
        r12 = r12 + ((long) (r13 * r18));
        r2 = r2 + 1;
        r11 = r20;
        r9 = r18;
        goto L10
    L14:
        if (r10 != 2) goto L16;
        r13 = r27.C();
        goto L25
    L16:
        if (r10 != 3) goto L18;
        r13 = r27.z();
        goto L25
    L18:
        if (r10 != 4) goto L19;
        r13 = r27.A();
        goto L25
    L19:
        return null;
    L27:
        if (r22 == (-1)) goto L32;
        if (r22 == r12) goto L32;
        kc.d("VbriSeeker", "VBRI data size mismatch: " + r22 + ", " + r12);
    L32:
        return new qq(r14, r15, r16, r12);
    L8:
        r5 = 576;
        goto L9
    }

    @Override // com.applovin.impl.hj
    public long a(long r4) {
        return this.a[yp.b(this.b, r4, true, true)];
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r9) {
        int r0 = yp.b(this.a, r9, true, true);
        gj r2 = new gj(this.a[r0], this.b[r0]);
        if (r2.a >= r9) goto L10;
        if (r0 == (this.a.length - 1)) goto L10;
        int r1 = r0 + 1;
        return new ej.a(r2, new gj(this.a[r1], this.b[r1]));
    L10:
        return new ej.a(r2);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.hj
    public long c() {
        return this.d;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.c;
    }
}
