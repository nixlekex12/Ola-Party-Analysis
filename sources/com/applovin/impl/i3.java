package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class i3 implements rd, rd.a {
    public final rd a;
    private rd.a b;
    private a[] c;
    private long d;
    long f;
    long g;

    private final class a implements yi {
        public final yi a;
        private boolean b;
        final /* synthetic */ i3 c;

        public a(i3 r1, yi r2) {
            this.c = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.yi
        public int a(long r2) {
            if (this.c.c() == false) goto L7;
            return -3;
        L7:
            return this.a.a(r2);
        }

        @Override // com.applovin.impl.yi
        public int a(e9 r11, n5 r12, int r13) {
            if (this.c.c() == false) goto L6;
            return -3;
        L6:
            if (this.b == false) goto L9;
            r12.e(4);
            return -4;
        L9:
            int r14 = this.a.a(r11, r12, r13);
            if (r14 != (-5)) goto L24;
            d9 r15 = (d9) a1.a(r11.b);
            int r16 = r15.C;
            if (r16 == 0) goto L14;
        L15:
            i3 r1 = this.c;
            int r8 = 0;
            if (r1.f == 0) goto L19;
            r16 = 0;
        L19:
            if (r1.g != Long.MIN_VALUE) goto L22;
            r8 = r15.D;
        L22:
            r11.b = r15.a().e(r16).f(r8).a();
        L23:
            return -5;
        L14:
            if (r15.D == 0) goto L23;
        L24:
            i3 r17 = this.c;
            long r6 = r17.g;
            if (r6 == Long.MIN_VALUE) goto L36;
            if (r14 == (-4)) goto L28;
        L29:
            if (r14 != (-3)) goto L36;
            if (r17.e() != Long.MIN_VALUE) goto L36;
            if (r12.d == true) goto L36;
        L34:
            r12.b();
            r12.e(4);
            this.b = true;
            return -4;
        L28:
            if (r12.f >= r6) goto L34;
        L36:
            return r14;
        }

        @Override // com.applovin.impl.yi
        public void a() {
            this.a.a();
        }

        public void b() {
            this.b = false;
        }

        @Override // com.applovin.impl.yi
        public boolean d() {
            if (this.c.c() == false) goto L5;
        L7:
            return false;
        L5:
            if (this.a.d() == false) goto L7;
            return true;
        }
    }

    public i3(rd r1, boolean r2, long r3, long r5) {
        this.a = r1;
        this.c = new a[0];
        if (r2 == false) goto L5;
        long r4 = r3;
    L6:
        this.d = r4;
        this.f = r3;
        this.g = r5;
        return;
    L5:
        r4 = -9223372036854775807L;
        goto L6
    }

    private static boolean a(long r4, f8[] r6) {
        if (r4 == 0) goto L13;
        int r5 = r6.length;
        int r7 = 0;
    L5:
        if (r7 >= r5) goto L13;
        f8 r1 = r6[r7];
        if (r1 == null) goto L12;
        d9 r2 = r1.g();
        if (df.a(r2.m, r2.j) == true) goto L12;
        return true;
    L12:
        r7 = r7 + 1;
    L13:
        return false;
    }

    private fj b(long r10, fj r12) {
        long r0 = yp.b(r12.a, 0, r10 - this.f);
        long r2 = r12.b;
        long r4 = this.g;
        if (r4 != Long.MIN_VALUE) goto L5;
        long r6 = Long.MAX_VALUE;
    L6:
        long r11 = yp.b(r2, 0, r6);
        if (r0 != r12.a) goto L12;
        if (r11 != r12.b) goto L12;
        return r12;
    L12:
        return new fj(r0, r11);
    L5:
        r6 = r4 - r10;
        goto L6
    }

    @Override // com.applovin.impl.rd
    public long a(long r7) {
        this.d = -9223372036854775807L;
        a[] r0 = this.c;
        int r1 = r0.length;
        boolean r2 = false;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        a r4 = r0[r3];
        if (r4 == null) goto L7;
        r4.b();
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        long r5 = this.a.a(r7);
        if (r5 != r7) goto L11;
    L16:
        r2 = true;
    L17:
        a1.b(r2);
        return r5;
    L11:
        if (r5 < this.f) goto L17;
        long r8 = this.g;
        if (r8 == Long.MIN_VALUE) goto L16;
        if (r5 > r8) goto L17;
        goto L16
    }

    @Override // com.applovin.impl.rd
    public long a(long r4, fj r6) {
        long r0 = this.f;
        if (r4 != r0) goto L5;
        return r0;
    L5:
        fj r7 = b(r4, r6);
        return this.a.a(r4, r7);
    }

    @Override // com.applovin.impl.rd
    public long a(f8[] r13, boolean[] r14, yi[] r15, boolean[] r16, long r17) {
        this.c = new a[r15.length];
        yi[] r9 = new yi[r15.length];
        int r10 = 0;
        int r2 = 0;
    L3:
        yi r11 = null;
        if (r2 >= r15.length) goto L9;
        a[] r3 = this.c;
        a r4 = (a) r15[r2];
        r3[r2] = r4;
        if (r4 == null) goto L8;
        r11 = r4.a;
    L8:
        r9[r2] = r11;
        r2 = r2 + 1;
        goto L3
    L9:
        long r5 = this.a.a(r13, r14, r9, r16, r17);
        if (c() == false) goto L16;
        long r6 = this.f;
        if (r17 != r6) goto L16;
        if (a(r6, r13) == false) goto L16;
        long r7 = r5;
    L17:
        this.d = r7;
        if (r5 != r17) goto L20;
    L27:
        boolean r8 = true;
    L28:
        a1.b(r8);
    L30:
        if (r10 >= r15.length) goto L40;
        yi r12 = r9[r10];
        if (r12 != null) goto L34;
        this.c[r10] = null;
    L39:
        r15[r10] = this.c[r10];
        r10 = r10 + 1;
        goto L30
    L34:
        a[] r18 = this.c;
        a r19 = r18[r10];
        if (r19 != null) goto L37;
    L38:
        r18[r10] = new a(this, r12);
        goto L39
    L37:
        if (r19.a == r12) goto L39;
    L40:
        return r5;
    L20:
        if (r5 < this.f) goto L26;
        long r20 = this.g;
        if (r20 == Long.MIN_VALUE) goto L27;
        if (r5 <= r20) goto L27;
    L26:
        r8 = false;
    L16:
        r7 = -9223372036854775807L;
        goto L17
    }

    public void a(long r1, long r3) {
        this.f = r1;
        this.g = r3;
    }

    @Override // com.applovin.impl.rd
    public void a(long r2, boolean r4) {
        this.a.a(r2, r4);
    }

    @Override // com.applovin.impl.lj.a
    public /* bridge */ /* synthetic */ void a(lj r1) {
        b((rd) r1);
    }

    @Override // com.applovin.impl.rd
    public void a(rd.a r1, long r2) {
        this.b = r1;
        this.a.a(this, r2);
    }

    @Override // com.applovin.impl.rd.a
    public void a(rd r1) {
        ((rd.a) a1.a(this.b)).a(this);
    }

    @Override // com.applovin.impl.rd
    public boolean a() {
        return this.a.a();
    }

    @Override // com.applovin.impl.rd
    public qo b() {
        return this.a.b();
    }

    public void b(rd r1) {
        ((rd.a) a1.a(this.b)).a(this);
    }

    @Override // com.applovin.impl.rd
    public boolean b(long r2) {
        return this.a.b(r2);
    }

    @Override // com.applovin.impl.rd
    public void c(long r2) {
        this.a.c(r2);
    }

    boolean c() {
        if (this.d == (-9223372036854775807L)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.applovin.impl.rd
    public long e() {
        long r0 = this.a.e();
        if (r0 == Long.MIN_VALUE) goto L10;
        long r4 = this.g;
        if (r4 != Long.MIN_VALUE) goto L7;
    L9:
        return r0;
    L7:
        if (r0 < r4) goto L9;
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.impl.rd
    public void f() {
        this.a.f();
    }

    @Override // com.applovin.impl.rd
    public long g() {
        long r0 = this.a.g();
        if (r0 == Long.MIN_VALUE) goto L10;
        long r4 = this.g;
        if (r4 != Long.MIN_VALUE) goto L7;
    L9:
        return r0;
    L7:
        if (r0 < r4) goto L9;
    L10:
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.impl.rd
    public long h() {
        if (c() == false) goto L8;
        long r3 = this.d;
        this.d = -9223372036854775807L;
        long r5 = h();
        if (r5 != (-9223372036854775807L)) goto L7;
        return r3;
    L7:
        return r5;
    L8:
        long r4 = this.a.h();
        if (r4 != (-9223372036854775807L)) goto L11;
        return -9223372036854775807L;
    L11:
        boolean r2 = true;
        if (r4 < this.f) goto L14;
        boolean r0 = true;
    L15:
        a1.b(r0);
        long r1 = this.g;
        if (r1 != Long.MIN_VALUE) goto L18;
    L21:
        a1.b(r2);
        return r4;
    L18:
        if (r4 <= r1) goto L21;
        r2 = false;
        goto L21
    L14:
        r0 = false;
        goto L15
    }
}
