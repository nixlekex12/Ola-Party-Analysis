package com.yy.hiyo.wallet.base.revenue.gift.bean;

/* JADX INFO: loaded from: classes9.dex */
public class f {
    private long a;
    private String b;

    public static final class a {
        private long a;
        private String b;

        public a() {
        }

        static /* synthetic */ long a(a r2) {
            return r2.a;
        }

        static /* synthetic */ String b(a r0) {
            return r0.b;
        }

        public f c() {
            return new f(this);
        }

        public a d(String r1) {
            this.b = r1;
            return this;
        }

        public a e(long r1) {
            this.a = r1;
            return this;
        }
    }

    public f(a r3) {
        this.a = a.a(r3);
        this.b = a.b(r3);
    }

    public static a c() {
        return new a();
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }
}
