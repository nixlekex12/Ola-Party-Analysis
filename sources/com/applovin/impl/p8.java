package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class p8 {
    private a a;
    private a b;
    private boolean c;
    private boolean d;
    private long e;
    private int f;

    private static final class a {
        private long a;
        private long b;
        private long c;
        private long d;
        private long e;
        private long f;
        private final boolean[] g;
        private int h;

        public a() {
            this.g = new boolean[15];
        }

        private static int a(long r2) {
            return (int) (r2 % 15);
        }

        public long a() {
            long r0 = this.e;
            if (r0 != 0) goto L6;
            return 0;
        L6:
            return this.f / r0;
        }

        public long b() {
            return this.f;
        }

        public void b(long r12) {
            long r0 = this.d;
            if (r0 != 0) goto L6;
            this.a = r12;
        L17:
            this.d++;
            this.c = r12;
            return;
        L6:
            if (r0 != 1) goto L8;
            long r1 = r12 - this.a;
            this.b = r1;
            this.f = r1;
            this.e = 1;
            goto L17
        L8:
            long r4 = r12 - this.c;
            int r2 = a(r0);
            if (Math.abs(r4 - this.b) > 1000000) goto L13;
            this.e++;
            this.f += r4;
            boolean[] r5 = this.g;
            if (r5[r2] == false) goto L17;
            r5[r2] = false;
            int r3 = this.h - 1;
        L16:
            this.h = r3;
            goto L17
        L13:
            boolean[] r6 = this.g;
            if (r6[r2] == true) goto L17;
            r6[r2] = true;
            r3 = this.h + 1;
            goto L16
        }

        public boolean c() {
            long r0 = this.d;
            if (r0 != 0) goto L7;
            return false;
        L7:
            return this.g[a(r0 - 1)];
        }

        public boolean d() {
            if (this.d > 15) goto L5;
        L7:
            return false;
        L5:
            if (this.h != 0) goto L7;
            return true;
        }

        public void e() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.h = 0;
            Arrays.fill(this.g, false);
        }
    }

    public p8() {
        this.a = new a();
        this.b = new a();
        this.e = -9223372036854775807L;
    }

    public long a() {
        if (e() == true) goto L7;
        return -9223372036854775807L;
    L7:
        return this.a.a();
    }

    public void a(long r8) {
        this.a.b(r8);
        int r2 = 0;
        if (this.a.d() == false) goto L8;
        if (this.d == true) goto L8;
        this.c = false;
    L16:
        if (this.c == true) goto L18;
    L20:
        this.e = r8;
        if (this.a.d() == true) goto L24;
        r2 = this.f + 1;
    L24:
        this.f = r2;
        return;
    L18:
        if (this.b.d() == false) goto L20;
        a r0 = this.a;
        this.a = this.b;
        this.b = r0;
        this.c = false;
        this.d = false;
    L8:
        if (this.e == (-9223372036854775807L)) goto L16;
        if (this.c == true) goto L12;
    L13:
        this.b.e();
        this.b.b(this.e);
    L14:
        this.c = true;
        this.b.b(r8);
        goto L16
    L12:
        if (this.b.c() == false) goto L14;
        goto L13
    }

    public float b() {
        if (e() == true) goto L7;
        return -1.0f;
    L7:
        return (float) (1.0E9d / this.a.a());
    }

    public int c() {
        return this.f;
    }

    public long d() {
        if (e() == true) goto L7;
        return -9223372036854775807L;
    L7:
        return this.a.b();
    }

    public boolean e() {
        return this.a.d();
    }

    public void f() {
        this.a.e();
        this.b.e();
        this.c = false;
        this.e = -9223372036854775807L;
        this.f = 0;
    }
}
