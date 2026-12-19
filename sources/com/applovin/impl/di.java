package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class di {
    private final io a;
    private final yg b;
    private boolean c;
    private boolean d;
    private boolean e;
    private long f;
    private long g;
    private long h;

    di() {
        this.a = new io(0);
        this.f = -9223372036854775807L;
        this.g = -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.b = new yg();
    }

    private int a(j8 r3) {
        this.b.a(yp.f);
        this.c = true;
        r3.b();
        return 0;
    }

    private int a(byte[] r3, int r4) {
        int r0 = (((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0;
    }

    private long a(yg r8) {
        int r0 = r8.d();
        int r1 = r8.e();
    L4:
        if (r0 >= (r1 - 3)) goto L11;
        if (a(r8.c(), r0) != 442) goto L10;
        r8.f(r0 + 4);
        long r5 = c(r8);
        if (r5 == (-9223372036854775807L)) goto L10;
        return r5;
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        return -9223372036854775807L;
    }

    private static boolean a(byte[] r3) {
        if ((r3[0] & 196) == 68) goto L6;
        return false;
    L6:
        if ((r3[2] & 4) == 4) goto L9;
        return false;
    L9:
        if ((r3[4] & 4) == 4) goto L12;
        return false;
    L12:
        if ((r3[5] & 1) == 1) goto L15;
        return false;
    L15:
        if ((r3[8] & 3) != 3) goto L18;
        return true;
    L18:
        return false;
    }

    private int b(j8 r9, qh r10) {
        int r1 = (int) Math.min(20000, r9.a());
        long r4 = 0;
        if (r9.f() == r4) goto L6;
        r10.a = r4;
        return 1;
    L6:
        this.b.d(r1);
        r9.b();
        r9.c(this.b.c(), 0, r1);
        this.f = a(this.b);
        this.d = true;
        return 0;
    }

    private long b(yg r8) {
        int r0 = r8.d();
        int r1 = r8.e() - 4;
    L4:
        if (r1 < r0) goto L11;
        if (a(r8.c(), r1) != 442) goto L10;
        r8.f(r1 + 4);
        long r4 = c(r8);
        if (r4 == (-9223372036854775807L)) goto L10;
        return r4;
    L10:
        r1 = r1 - 1;
        goto L4
    L11:
        return -9223372036854775807L;
    }

    private static long b(byte[] r14) {
        long r0 = r14[0];
        long r1 = (((r0 & 3) << 28) | (((56 & r0) >> 3) << 30)) | ((((long) r14[1]) & 255) << 20);
        long r2 = r14[2];
        return (((r1 | (((r2 & 248) >> 3) << 15)) | ((r2 & 3) << 13)) | ((((long) r14[3]) & 255) << 5)) | ((((long) r14[4]) & 248) >> 3);
    }

    private int c(j8 r8, qh r9) {
        long r0 = r8.a();
        int r3 = (int) Math.min(20000, r0);
        long r1 = r0 - ((long) r3);
        if (r8.f() == r1) goto L6;
        r9.a = r1;
        return 1;
    L6:
        this.b.d(r3);
        r8.b();
        r8.c(this.b.c(), 0, r3);
        this.g = b(this.b);
        this.e = true;
        return 0;
    }

    public static long c(yg r6) {
        int r0 = r6.d();
        if (r6.a() >= 9) goto L5;
        return -9223372036854775807L;
    L5:
        byte[] r1 = new byte[9];
        r6.a(r1, 0, 9);
        r6.f(r0);
        if (a(r1) == true) goto L9;
        return -9223372036854775807L;
    L9:
        return b(r1);
    }

    public int a(j8 r7, qh r8) {
        if (this.e == true) goto L7;
        return c(r7, r8);
    L7:
        if (this.g != (-9223372036854775807L)) goto L11;
        return a(r7);
    L11:
        if (this.d == false) goto L13;
        long r0 = this.f;
        if (r0 == (-9223372036854775807L)) goto L17;
        long r4 = this.a.b(this.g) - this.a.b(r0);
        this.h = r4;
        if (r4 >= 0) goto L22;
        kc.d("PsDurationReader", "Invalid duration: " + this.h + ". Using TIME_UNSET instead.");
        this.h = -9223372036854775807L;
    L22:
        return a(r7);
    L17:
        return a(r7);
    L13:
        return b(r7, r8);
    }

    public long a() {
        return this.h;
    }

    public io b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }
}
