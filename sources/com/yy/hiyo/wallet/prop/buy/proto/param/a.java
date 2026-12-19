package com.yy.hiyo.wallet.prop.buy.proto.param;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.wallet.prop.data.param.d;

/* JADX INFO: loaded from: classes9.dex */
public class a {

    @SerializedName("giftBag")
    private d a;

    @SerializedName("recharge")
    private com.yy.hiyo.wallet.base.pay.bean.d b;

    @SerializedName("usedChannel")
    private int c;

    @SerializedName("expand")
    private String d;
    public int e;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.buy.proto.param.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2503a {
    }

    public static final class b {
        private d a;
        private com.yy.hiyo.wallet.base.pay.bean.d b;
        private int c;
        private String d;
        private int e;

        private b() {
        }

        /* synthetic */ b(C2503a r1) {
            this();
        }

        static /* synthetic */ d a(b r0) {
            return r0.a;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d b(b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.c;
        }

        static /* synthetic */ String d(b r0) {
            return r0.d;
        }

        static /* synthetic */ int e(b r0) {
            return r0.e;
        }

        public a f() {
            return new a(this, null);
        }

        public b g(String r1) {
            this.d = r1;
            return this;
        }

        public b h(d r1) {
            this.a = r1;
            return this;
        }

        public b i(com.yy.hiyo.wallet.base.pay.bean.d r1) {
            this.b = r1;
            return this;
        }

        public b j(int r1) {
            this.e = r1;
            return this;
        }

        public b k(int r1) {
            this.c = r1;
            return this;
        }
    }

    private a(b r2) {
        this.a = b.a(r2);
        this.b = b.b(r2);
        this.c = b.c(r2);
        this.d = b.d(r2);
        this.e = b.e(r2);
    }

    /* synthetic */ a(b r1, C2503a r2) {
        this(r1);
    }

    public static b e() {
        return new b(null);
    }

    public String a() {
        return this.d;
    }

    public d b() {
        return this.a;
    }

    public com.yy.hiyo.wallet.base.pay.bean.d c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }
}
