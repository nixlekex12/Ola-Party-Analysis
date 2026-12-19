package com.yy.hiyo.wallet.base.revenue.gift.bean;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g {
    private f a;
    private List<f> b;
    private int c;
    private int d;
    private long e;
    private int f;
    private long g;
    private int h;
    private i i;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private int b;
        private long c;
        private int d;
        private long e;
        private i f;
        private f g;
        private List<f> h;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ f a(b r0) {
            return r0.g;
        }

        static /* synthetic */ List b(b r0) {
            return r0.h;
        }

        static /* synthetic */ int c(b r0) {
            return r0.a;
        }

        static /* synthetic */ int d(b r0) {
            return r0.b;
        }

        static /* synthetic */ long e(b r2) {
            return r2.c;
        }

        static /* synthetic */ int f(b r0) {
            return r0.d;
        }

        static /* synthetic */ long g(b r2) {
            return r2.e;
        }

        static /* synthetic */ i h(b r0) {
            return r0.f;
        }

        public g i() {
            return new g(this, null);
        }

        public b j(i r1) {
            this.f = r1;
            return this;
        }

        public b k(int r1) {
            this.b = r1;
            return this;
        }

        public b l(long r1) {
            this.c = r1;
            return this;
        }

        public b m(int r1) {
            this.a = r1;
            return this;
        }

        public b n(List<f> r1) {
            this.h = r1;
            return this;
        }

        public b o(f r1) {
            this.g = r1;
            return this;
        }

        public b p(int r1) {
            this.d = r1;
            return this;
        }

        public b q(long r1) {
            this.e = r1;
            return this;
        }
    }

    private g(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = b.f(r3);
        this.g = b.g(r3);
        this.i = b.h(r3);
    }

    /* synthetic */ g(b r1, a r2) {
        this(r1);
    }

    public static b n() {
        return new b(null);
    }

    public int a() {
        return this.h;
    }

    public i b() {
        return this.i;
    }

    public int c() {
        return this.d;
    }

    public long d() {
        return this.e;
    }

    public int e() {
        return this.c;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == false) goto L30;
        g r9 = (g) r8;
        if (r9.j() == j()) goto L10;
    L16:
        boolean r1 = false;
    L18:
        if (this.i == null) goto L20;
    L22:
        if (r1 == true) goto L24;
        return r1;
    L24:
        if (this.i.c() == r9.b().c()) goto L31;
        return false;
    L31:
        return true;
    L20:
        if (r9.b() != null) goto L22;
        return r1;
    L10:
        if (r9.g() != g()) goto L16;
        if (r9.e() != this.c) goto L16;
        if (r9.c() != this.d) goto L16;
        r1 = true;
        goto L18
    L30:
        return super.equals(r8);
    }

    public String f() {
        List<f> r0 = this.b;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.isEmpty() == false) goto L7;
        return "";
    L7:
        return this.b.get(0).a();
    }

    public long g() {
        List<f> r0 = this.b;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.isEmpty() == false) goto L7;
        return 0;
    L7:
        return this.b.get(0).b();
    }

    public List<f> h() {
        return this.b;
    }

    public int hashCode() {
        int r0 = (323 + ((int) j())) * 23;
        f r1 = this.a;
        if (r1 != null) goto L5;
        long r2 = 0;
    L7:
        return ((((r0 + ((int) r2)) * 27) + this.c) * 29) + this.d;
    L5:
        r2 = r1.b();
        goto L7
    }

    public f i() {
        return this.a;
    }

    public long j() {
        f r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.b();
    }

    public int k() {
        return this.f;
    }

    public long l() {
        return this.g;
    }

    public String m() {
        f r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.a();
    }

    public String toString() {
        return "GiftBroadcastInfo{, mPropsCount=" + this.d + ", mPropsCurrencyAmount=" + this.e + ", mUsedTime=" + this.g + ", mPropsId=" + this.c + ", mUsedChannel=" + this.f + '}';
    }
}
