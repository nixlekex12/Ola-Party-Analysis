package com.yy.hiyo.wallet.prop.gift.data.bean;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private long a;
    private long b;
    private int c;
    private int d;
    private int e;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private long b;
        private int c;
        private int d;
        private int e;

        public b() {
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        public f f() {
            return new f(this, null);
        }

        public b g(long r1) {
            this.b = r1;
            return this;
        }

        public b h(int r1) {
            this.c = r1;
            return this;
        }

        public b i(int r1) {
            this.e = r1;
            return this;
        }

        public b j(int r1) {
            this.d = r1;
            return this;
        }

        public b k(long r1) {
            this.a = r1;
            return this;
        }
    }

    private f(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.e = b.d(r3);
        this.d = b.e(r3);
    }

    /* synthetic */ f(b r1, a r2) {
        this(r1);
    }

    public static b e() {
        return new b();
    }

    public long a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public long d() {
        return this.a;
    }

    public String toString() {
        return String.format("LuckyGiftUnicastInfo { uid = %s, diamonds = %s, propId = %s, ratio = %s, type = %s }", new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e)});
    }
}
