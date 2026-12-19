package com.applovin.impl;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class c6 implements fc {
    private final float a;
    private final float b;
    private final long c;
    private final float d;
    private final long e;
    private final long f;
    private final float g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private float n;
    private float o;
    private float p;
    private long q;
    private long r;
    private long s;

    static /* synthetic */ class a {
    }

    public static final class b {
        private float a;
        private float b;
        private long c;
        private float d;
        private long e;
        private long f;
        private float g;

        public b() {
            this.a = 0.97f;
            this.b = 1.03f;
            this.c = 1000;
            this.d = 1.0E-7f;
            this.e = r2.a(20);
            this.f = r2.a(500);
            this.g = 0.999f;
        }

        public c6 a() {
            return new c6(this.a, this.b, this.c, this.d, this.e, this.f, this.g, null);
        }
    }

    private c6(float r1, float r2, long r3, float r5, long r6, long r8, float r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r10;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = r1;
        this.n = r2;
        this.p = 1.0f;
        this.q = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
    }

    /* synthetic */ c6(float r1, float r2, long r3, float r5, long r6, long r8, float r10, a r11) {
        this(r1, r2, r3, r5, r6, r8, r10);
    }

    private static long a(long r0, long r2, float r4) {
        return (long) ((r0 * r4) + ((1.0f - r4) * r2));
    }

    private void b(long r11) {
        long r8 = this.r + (this.s * 3);
        if (this.m <= r8) goto L5;
        float r12 = r2.a(this.c);
        this.m = nc.a(new long[]{r8, this.j, this.m - (((long) ((this.p - 1.0f) * r12)) + ((long) ((this.n - 1.0f) * r12)))});
        return;
    L5:
        long r13 = yp.b(r11 - ((long) (Math.max(0.0f, this.p - 1.0f) / this.d)), this.m, r8);
        this.m = r13;
        long r0 = this.l;
        if (r0 != (-9223372036854775807L)) goto L8;
        return;
    L8:
        if (r13 <= r0) goto L13;
        this.m = r0;
        return;
    }

    private void b(long r4, long r6) {
        long r5 = r4 - r6;
        long r7 = this.r;
        if (r7 != (-9223372036854775807L)) goto L5;
        this.r = r5;
        long r8 = 0;
    L6:
        this.s = r8;
        return;
    L5:
        long r9 = Math.max(r5, a(r7, r5, this.g));
        this.r = r9;
        long r10 = Math.abs(r5 - r9);
        r8 = a(this.s, r10, this.g);
        goto L6
    }

    private void c() {
        long r0 = this.h;
        if (r0 == (-9223372036854775807L)) goto L17;
        long r4 = this.i;
        if (r4 == (-9223372036854775807L)) goto L7;
        r0 = r4;
    L7:
        long r5 = this.k;
        if (r5 != (-9223372036854775807L)) goto L10;
    L12:
        long r6 = this.l;
        if (r6 == (-9223372036854775807L)) goto L19;
        if (r0 <= r6) goto L19;
        r0 = r6;
    L19:
        if (this.j != r0) goto L21;
        return;
    L21:
        this.j = r0;
        this.m = r0;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.q = -9223372036854775807L;
        return;
    L10:
        if (r0 >= r5) goto L12;
        r0 = r5;
        goto L12
    L17:
        r0 = -9223372036854775807L;
        goto L19
    }

    @Override // com.applovin.impl.fc
    public float a(long r7, long r9) {
        if (this.h != (-9223372036854775807L)) goto L5;
        return 1.0f;
    L5:
        b(r7, r9);
        if (this.q != (-9223372036854775807L)) goto L8;
    L11:
        this.q = SystemClock.elapsedRealtime();
        b(r7);
        long r8 = r7 - this.m;
        if (Math.abs(r8) >= this.e) goto L14;
        this.p = 1.0f;
    L16:
        return this.p;
    L14:
        this.p = yp.a((this.d * r8) + 1.0f, this.o, this.n);
        goto L16
    L8:
        if ((SystemClock.elapsedRealtime() - this.q) >= this.c) goto L11;
        return this.p;
    }

    @Override // com.applovin.impl.fc
    public void a() {
        long r0 = this.m;
        if (r0 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        long r1 = r0 + this.f;
        this.m = r1;
        long r4 = this.l;
        if (r4 != (-9223372036854775807L)) goto L8;
    L10:
        this.q = -9223372036854775807L;
        return;
    L8:
        if (r1 <= r4) goto L10;
        this.m = r4;
        goto L10
    }

    @Override // com.applovin.impl.fc
    public void a(long r1) {
        this.i = r1;
        c();
    }

    @Override // com.applovin.impl.fc
    public void a(od.f r4) {
        this.h = r2.a(r4.a);
        this.k = r2.a(r4.b);
        this.l = r2.a(r4.c);
        float r0 = r4.d;
        if (r0 != (-3.4028235E38f)) goto L6;
        r0 = this.a;
    L6:
        this.o = r0;
        float r5 = r4.f;
        if (r5 != (-3.4028235E38f)) goto L10;
        r5 = this.b;
    L10:
        this.n = r5;
        c();
    }

    @Override // com.applovin.impl.fc
    public long b() {
        return this.m;
    }
}
