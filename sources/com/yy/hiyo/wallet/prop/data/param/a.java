package com.yy.hiyo.wallet.prop.data.param;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public final int a;
    public final long b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final int g;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.data.param.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2516a {
    }

    public static final class b {
        private int a;
        private long b;
        private String c;
        private long d;
        private String e;
        public String f;
        public int g;

        private b() {
        }

        /* synthetic */ b(C2516a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        static /* synthetic */ long d(b r2) {
            return r2.d;
        }

        static /* synthetic */ String e(b r0) {
            return r0.e;
        }

        public b f(long r1) {
            this.d = r1;
            return this;
        }

        public a g() {
            return new a(this, null);
        }

        public b h(int r1) {
            this.a = r1;
            return this;
        }

        public b i(String r1) {
            this.e = r1;
            return this;
        }

        public b j(int r1) {
            this.g = r1;
            return this;
        }

        public b k(String r1) {
            this.f = r1;
            return this;
        }

        public b l(String r1) {
            this.c = r1;
            return this;
        }

        public b m(long r1) {
            this.b = r1;
            return this;
        }
    }

    private a(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = r3.f;
        this.g = r3.g;
    }

    /* synthetic */ a(b r1, C2516a r2) {
        this(r1);
    }

    public static b a() {
        return new b(null);
    }

    public String toString() {
        return "LoadGiftArgv{channelId=" + this.a + ", uid=" + this.b + ", roomId='" + this.c + "', anchorUid=" + this.d + ", countryCode='" + this.e + "', expand='" + this.f + "', currencyType=" + this.g + '}';
    }
}
