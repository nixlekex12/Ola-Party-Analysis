package com.applovin.impl;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class dk extends go {
    private static final Object q = null;
    private static final od r = null;
    private final long c;
    private final long d;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final Object n;
    private final od o;
    private final od.f p;

    static {
        q = new Object();
        r = new od.c().b("SinglePeriodTimeline").a(Uri.EMPTY).a();
    }

    public dk(long r4, long r6, long r8, long r10, long r12, long r14, long r16, boolean r18, boolean r19, boolean r20, Object r21, od r22, od.f r23) {
        this.c = r4;
        this.d = r6;
        this.f = r8;
        this.g = r10;
        this.h = r12;
        this.i = r14;
        this.j = r16;
        this.k = r18;
        this.l = r19;
        this.m = r20;
        this.n = r21;
        this.o = (od) a1.a(r22);
        this.p = r23;
    }

    public dk(long r22, long r24, long r26, long r28, boolean r30, boolean r31, boolean r32, Object r33, od r34) {
        if (r32 == false) goto L5;
        od.f r0 = r34.c;
    L6:
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, r22, r24, r26, r28, r30, r31, false, r33, r34, r0);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public dk(long r15, boolean r17, boolean r18, boolean r19, Object r20, od r21) {
        this(r15, r15, 0, 0, r17, r18, r19, r20, r21);
    }

    @Override // com.applovin.impl.go
    public int a() {
        return 1;
    }

    @Override // com.applovin.impl.go
    public int a(Object r2) {
        if (q.equals(r2) == false) goto L5;
        return 0;
    L5:
        return -1;
    }

    @Override // com.applovin.impl.go
    public go.b a(int r9, go.b r10, boolean r11) {
        a1.a(r9, 0, 1);
        if (r11 == false) goto L5;
        Object r12 = q;
    L7:
        return r10.a(null, r12, 0, this.g, -this.i);
    L5:
        r12 = null;
        goto L7
    }

    @Override // com.applovin.impl.go
    public go.d a(int r25, go.d r26, long r27) {
        a1.a(r25, 0, 1);
        long r1 = this.j;
        boolean r14 = this.l;
        if (r14 == true) goto L5;
    L14:
        long r16 = r1;
    L16:
        return r26.a(go.d.s, this.o, this.n, this.c, this.d, this.f, this.k, r14, this.p, r16, this.h, 0, 0, this.i);
    L5:
        if (this.m == true) goto L14;
        if (r27 == 0) goto L14;
        long r5 = this.h;
        if (r5 == (-9223372036854775807L)) goto L13;
        r1 = r1 + r27;
        if (r1 <= r5) goto L14;
    L13:
        r16 = -9223372036854775807L;
        goto L16
    }

    @Override // com.applovin.impl.go
    public int b() {
        return 1;
    }

    @Override // com.applovin.impl.go
    public Object b(int r3) {
        a1.a(r3, 0, 1);
        return q;
    }
}
