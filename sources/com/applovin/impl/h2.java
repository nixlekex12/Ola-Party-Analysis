package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class h2 {
    protected final a a;
    protected final f b;
    protected c c;
    private final int d;

    public static class a implements ej {
        private final d a;
        private final long b;
        private final long c;
        private final long d;
        private final long e;
        private final long f;
        private final long g;

        public a(d r1, long r2, long r4, long r6, long r8, long r10, long r12) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r6;
            this.e = r8;
            this.f = r10;
            this.g = r12;
        }

        static /* synthetic */ long a(a r2) {
            return r2.c;
        }

        static /* synthetic */ long b(a r2) {
            return r2.d;
        }

        static /* synthetic */ long c(a r2) {
            return r2.e;
        }

        static /* synthetic */ long d(a r2) {
            return r2.f;
        }

        static /* synthetic */ long e(a r2) {
            return r2.g;
        }

        @Override // com.applovin.impl.ej
        public ej.a b(long r14) {
            return new ej.a(new gj(r14, c.a(this.a.a(r14), this.c, this.d, this.e, this.f, this.g)));
        }

        @Override // com.applovin.impl.ej
        public boolean b() {
            return true;
        }

        public long c(long r2) {
            return this.a.a(r2);
        }

        @Override // com.applovin.impl.ej
        public long d() {
            return this.b;
        }
    }

    public static final class b implements d {
        public b() {
        }

        @Override // com.applovin.impl.h2.d
        public long a(long r1) {
            return r1;
        }
    }

    protected static class c {
        private final long a;
        private final long b;
        private final long c;
        private long d;
        private long e;
        private long f;
        private long g;
        private long h;

        protected c(long r1, long r3, long r5, long r7, long r9, long r11, long r13) {
            this.a = r1;
            this.b = r3;
            this.d = r5;
            this.e = r7;
            this.f = r9;
            this.g = r11;
            this.c = r13;
            this.h = a(r3, r5, r7, r9, r11, r13);
        }

        private long a() {
            return this.g;
        }

        protected static long a(long r7, long r9, long r11, long r13, long r15, long r17) {
            if ((r13 + 1) < r15) goto L5;
        L9:
            return r13;
        L5:
            if ((r9 + 1) >= r11) goto L9;
            long r2 = (long) ((r7 - r9) * ((r15 - r13) / (r11 - r9)));
            return yp.b(((r2 + r13) - r17) - (r2 / 20), r13, r15 - 1);
        }

        static /* synthetic */ long a(c r2) {
            return r2.d();
        }

        private void a(long r1, long r3) {
            this.e = r1;
            this.g = r3;
            f();
        }

        static /* synthetic */ void a(c r0, long r1, long r3) {
            r0.a(r1, r3);
        }

        private long b() {
            return this.f;
        }

        static /* synthetic */ long b(c r2) {
            return r2.b();
        }

        private void b(long r1, long r3) {
            this.d = r1;
            this.f = r3;
            f();
        }

        static /* synthetic */ void b(c r0, long r1, long r3) {
            r0.b(r1, r3);
        }

        private long c() {
            return this.h;
        }

        static /* synthetic */ long c(c r2) {
            return r2.a();
        }

        private long d() {
            return this.a;
        }

        static /* synthetic */ long d(c r2) {
            return r2.c();
        }

        private long e() {
            return this.b;
        }

        static /* synthetic */ long e(c r2) {
            return r2.e();
        }

        private void f() {
            this.h = a(this.b, this.d, this.e, this.f, this.g, this.c);
        }
    }

    protected interface d {
        long a(long r1);
    }

    public static final class e {
        public static final e d = null;
        private final int a;
        private final long b;
        private final long c;

        static {
            d = new e(-3, -9223372036854775807L, -1);
        }

        private e(int r1, long r2, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        static /* synthetic */ int a(e r0) {
            return r0.a;
        }

        public static e a(long r7) {
            return new e(0, -9223372036854775807L, r7);
        }

        public static e a(long r7, long r9) {
            return new e(-1, r7, r9);
        }

        static /* synthetic */ long b(e r2) {
            return r2.b;
        }

        public static e b(long r7, long r9) {
            return new e(-2, r7, r9);
        }

        static /* synthetic */ long c(e r2) {
            return r2.c;
        }
    }

    protected interface f {
        e a(j8 r1, long r2);

        void a();
    }

    protected h2(d r17, f r18, long r19, long r21, long r23, long r25, long r27, long r29, int r31) {
        this.b = r18;
        this.d = r31;
        this.a = new a(r17, r19, r21, r23, r25, r27, r29);
    }

    protected final int a(j8 r3, long r4, qh r6) {
        if (r4 != r3.f()) goto L6;
        return 0;
    L6:
        r6.a = r4;
        return 1;
    }

    public int a(j8 r12, qh r13) {
    L2:
        c r0 = (c) a1.b(this.c);
        long r1 = c.b(r0);
        long r3 = c.c(r0);
        long r5 = c.d(r0);
        if ((r3 - r1) <= this.d) goto L4;
        if (a(r12, r5) == false) goto L9;
        r12.b();
        e r2 = this.b.a(r12, c.e(r0));
        int r4 = e.a(r2);
        if (r4 == (-3)) goto L23;
        if (r4 != (-2)) goto L15;
        c.b(r0, e.b(r2), e.c(r2));
        goto L2
    L15:
        if (r4 != (-1)) goto L16;
        c.a(r0, e.b(r2), e.c(r2));
        goto L2
    L16:
        if (r4 != 0) goto L20;
        a(r12, e.c(r2));
        a(true, e.c(r2));
        return a(r12, e.c(r2), r13);
    L20:
        throw new IllegalStateException("Invalid case");
    L23:
        a(false, r5);
        return a(r12, r5, r13);
    L9:
        return a(r12, r5, r13);
    L4:
        a(false, r1);
        return a(r12, r1, r13);
    }

    public final ej a() {
        return this.a;
    }

    protected c a(long r18) {
        return new c(r18, this.a.c(r18), a.a(this.a), a.b(this.a), a.c(this.a), a.d(this.a), a.e(this.a));
    }

    protected final void a(boolean r2, long r3) {
        this.c = null;
        this.b.a();
        b(r2, r3);
    }

    protected final boolean a(j8 r4, long r5) {
        long r6 = r5 - r4.f();
        if (r6 >= 0) goto L5;
        return false;
    L5:
        if (r6 > 262144) goto L10;
        r4.a((int) r6);
        return true;
    L10:
        return false;
    }

    public final void b(long r4) {
        c r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        this.c = a(r4);
        return;
    L5:
        if (c.a(r0) != r4) goto L7;
    }

    protected void b(boolean r1, long r2) {
    }

    public final boolean b() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }
}
