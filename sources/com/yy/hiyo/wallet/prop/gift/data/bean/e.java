package com.yy.hiyo.wallet.prop.gift.data.bean;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private String a;
    private long b;
    private long c;
    private int d;
    private int e;
    private int f;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private long b;
        private long c;
        private int d;
        private int e;
        private int f;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ long c(b r2) {
            return r2.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        static /* synthetic */ int f(b r0) {
            return r0.f;
        }

        public e g() {
            return new e(this, null);
        }

        public b h(long r1) {
            this.c = r1;
            return this;
        }

        public b i(String r1) {
            this.a = r1;
            return this;
        }

        public b j(int r1) {
            this.d = r1;
            return this;
        }

        public b k(int r1) {
            this.f = r1;
            return this;
        }

        public b l(int r1) {
            this.e = r1;
            return this;
        }

        public b m(long r1) {
            this.b = r1;
            return this;
        }
    }

    private e(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.f = b.e(r3);
        this.e = b.f(r3);
    }

    /* synthetic */ e(b r1, a r2) {
        this(r1);
    }

    public static b d() {
        return new b(null);
    }

    public long a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public long c() {
        return this.b;
    }

    public String toString() {
        return String.format("LuckyGiftUnicastInfo { nick = %s, winner = %s, diamonds = %s, propId = %s, ratio = %s, type = %s }", new Object[]{this.a, Long.valueOf(this.b), Long.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f)});
    }
}
