package com.yy.hiyo.wallet.base.revenue.gift.param;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private long a;
    private String b;
    private String c;
    private long d;
    private String e;
    private String f;
    private int g;
    private int h;
    private String i;
    private String j;
    private int k;
    private boolean l;
    private long m;
    private String n;
    private int o;
    private int p;
    public final int q;
    private int r;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.gift.param.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2464a {
    }

    public static final class b {
        private long a;
        private String b;
        private String c;
        private long d;
        private String e;
        private String f;
        private int g;
        private int h;
        private String i;
        private int j;
        private boolean k;
        private String l;
        private int m;
        private int n;
        private int o;
        public int p;
        public long q;
        public String r;

        private b() {
        }

        /* synthetic */ b(C2464a r1) {
            this();
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ boolean c(b r0) {
            return r0.k;
        }

        static /* synthetic */ String d(b r0) {
            return r0.l;
        }

        static /* synthetic */ int e(b r0) {
            return r0.m;
        }

        static /* synthetic */ int f(b r0) {
            return r0.n;
        }

        static /* synthetic */ int g(b r0) {
            return r0.o;
        }

        static /* synthetic */ String h(b r0) {
            return r0.c;
        }

        static /* synthetic */ long i(b r2) {
            return r2.d;
        }

        static /* synthetic */ String j(b r0) {
            return r0.e;
        }

        static /* synthetic */ String k(b r0) {
            return r0.f;
        }

        static /* synthetic */ int l(b r0) {
            return r0.g;
        }

        static /* synthetic */ int m(b r0) {
            return r0.h;
        }

        static /* synthetic */ String n(b r0) {
            return r0.i;
        }

        static /* synthetic */ int o(b r0) {
            return r0.j;
        }

        public b A(String r1) {
            this.e = r1;
            return this;
        }

        public b B(long r1) {
            this.d = r1;
            return this;
        }

        public b C(String r1) {
            this.c = r1;
            return this;
        }

        public b D(String r1) {
            this.b = r1;
            return this;
        }

        public b E(long r1) {
            this.a = r1;
            return this;
        }

        public b F(int r1) {
            this.m = r1;
            return this;
        }

        public b G(int r1) {
            this.o = r1;
            return this;
        }

        public b p(int r1) {
            this.p = r1;
            return this;
        }

        public a q() {
            return new a(this, null);
        }

        public b r(int r1) {
            this.n = r1;
            return this;
        }

        public b s(int r1) {
            this.j = r1;
            return this;
        }

        public b t(int r1) {
            this.h = r1;
            return this;
        }

        public b u(String r1) {
            this.i = r1;
            return this;
        }

        public b v(int r1) {
            this.g = r1;
            return this;
        }

        public b w(String r1) {
            this.r = r1;
            return this;
        }

        public b x(long r1) {
            this.q = r1;
            return this;
        }

        public b y(String r1) {
            this.l = r1;
            return this;
        }

        public b z(boolean r1) {
            this.k = r1;
            return this;
        }
    }

    private a(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.h(r3);
        this.d = b.i(r3);
        this.e = b.j(r3);
        this.f = b.k(r3);
        this.g = b.l(r3);
        this.h = b.m(r3);
        this.i = b.n(r3);
        this.k = b.o(r3);
        this.l = b.c(r3);
        this.n = b.d(r3);
        this.o = b.e(r3);
        this.p = b.f(r3);
        this.q = r3.p;
        this.j = r3.r;
        this.m = r3.q;
        this.r = b.g(r3);
    }

    /* synthetic */ a(b r1, C2464a r2) {
        this(r1);
    }

    public static b n() {
        return new b(null);
    }

    public int a() {
        return this.p;
    }

    public int b() {
        return this.k;
    }

    public int c() {
        return this.h;
    }

    public String d() {
        return this.i;
    }

    public int e() {
        return this.g;
    }

    public String f() {
        return this.j;
    }

    public long g() {
        return this.m;
    }

    public String h() {
        return this.e;
    }

    public long i() {
        return this.d;
    }

    public long j() {
        return this.a;
    }

    public int k() {
        return this.o;
    }

    public int l() {
        return this.r;
    }

    public boolean m() {
        return this.l;
    }

    public String toString() {
        return "GiftPublicScreenParam{senderUid=" + this.a + ", sendNick='" + this.b + "', sendHeadIcon='" + this.c + "', receiverUid=" + this.d + ", receiverNick='" + this.e + "', receiverHeadIcon='" + this.f + "', giftId=" + this.g + ", count=" + this.h + ", giftIcon='" + this.i + "', giftName='" + this.j + "', comboCount=" + this.k + ", isComboFinish=" + this.l + ", giftSlogan='" + this.n + "'}";
    }
}
