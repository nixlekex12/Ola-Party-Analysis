package com.yy.billing.base;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final long e;
    private final String f;
    private final String g;
    private final boolean h;

    /* JADX INFO: renamed from: com.yy.billing.base.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0852a {
    }

    public static class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private long e;
        private String f;
        private String g;
        private boolean h;

        b(String r2, String r3) {
            this.c = "";
            this.d = "";
            this.f = "";
            this.g = "";
            this.h = true;
            this.a = r2;
            this.b = r3;
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.c;
        }

        static /* synthetic */ String d(b r0) {
            return r0.d;
        }

        static /* synthetic */ long e(b r2) {
            return r2.e;
        }

        static /* synthetic */ String f(b r0) {
            return r0.f;
        }

        static /* synthetic */ String g(b r0) {
            return r0.g;
        }

        static /* synthetic */ boolean h(b r0) {
            return r0.h;
        }

        public a i() {
            return new a(this, null);
        }

        public b j(boolean r1) {
            this.h = r1;
            return this;
        }

        public b k(String r1) {
            this.c = r1;
            return this;
        }

        public b l(String r1) {
            this.g = r1;
            return this;
        }

        public b m(String r1) {
            this.d = r1;
            return this;
        }

        public b n(long r1) {
            this.e = r1;
            return this;
        }

        public b o(String r1) {
            this.f = r1;
            return this;
        }
    }

    private a(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = b.f(r3);
        this.g = b.g(r3);
        this.h = b.h(r3);
    }

    /* synthetic */ a(b r1, C0852a r2) {
        this(r1);
    }

    public static b h(String r1, String r2) {
        return new b(r1, r2);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.a;
    }

    public boolean g() {
        return this.h;
    }

    public String toString() {
        return "PurchaseInfo{, orderId='" + this.c + "', productId='" + this.d + "', isAcknowledged='" + this.h + "', purchaseToken='" + this.f + "', payload='" + this.g + "'}";
    }
}
