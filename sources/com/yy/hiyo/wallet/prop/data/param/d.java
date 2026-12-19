package com.yy.hiyo.wallet.prop.data.param;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d {

    @SerializedName("bid")
    private String a;
    private int b;

    @SerializedName("giftBagId")
    private int c;

    @SerializedName("count")
    private int d;
    private long e;
    private String f;
    private long g;
    private boolean h;

    @SerializedName("isUsediamond")
    private boolean i;

    @SerializedName("mReceiverUserInfos")
    private List<com.yy.hiyo.wallet.prop.data.bean.c> j;

    @SerializedName("packName")
    private String k;
    private com.yy.hiyo.wallet.base.revenue.prop.bean.c l;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private int b;
        private int c;
        private int d;
        private long e;
        private String f;
        private long g;
        private boolean h;
        private boolean i;
        private List<com.yy.hiyo.wallet.prop.data.bean.c> j;
        private com.yy.hiyo.wallet.base.revenue.prop.bean.c k;
        private String l;

        private b() {
            this.h = true;
            this.i = true;
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ int b(b r0) {
            return r0.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.l;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.c d(b r0) {
            return r0.k;
        }

        static /* synthetic */ int e(b r0) {
            return r0.c;
        }

        static /* synthetic */ int f(b r0) {
            return r0.d;
        }

        static /* synthetic */ long g(b r2) {
            return r2.e;
        }

        static /* synthetic */ String h(b r0) {
            return r0.f;
        }

        static /* synthetic */ long i(b r2) {
            return r2.g;
        }

        static /* synthetic */ boolean j(b r0) {
            return r0.h;
        }

        static /* synthetic */ boolean k(b r0) {
            return r0.i;
        }

        static /* synthetic */ List l(b r0) {
            return r0.j;
        }

        public b m(long r1) {
            this.g = r1;
            return this;
        }

        public d n() {
            return new d(this, null);
        }

        public b o(int r1) {
            this.b = r1;
            return this;
        }

        public b p(int r1) {
            this.d = r1;
            return this;
        }

        public b q(com.yy.hiyo.wallet.base.revenue.prop.bean.c r1) {
            this.k = r1;
            return this;
        }

        public b r(boolean r1) {
            this.h = r1;
            return this;
        }

        public b s(boolean r1) {
            this.i = r1;
            return this;
        }

        public b t(String r1) {
            this.l = r1;
            return this;
        }

        public b u(int r1) {
            this.c = r1;
            return this;
        }

        public b v(List<com.yy.hiyo.wallet.prop.data.bean.c> r1) {
            this.j = r1;
            return this;
        }

        public b w(String r1) {
            this.a = r1;
            return this;
        }

        public b x(String r1) {
            this.f = r1;
            return this;
        }

        public b y(long r1) {
            this.e = r1;
            return this;
        }
    }

    private d(b r3) {
        this.h = true;
        this.i = true;
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.e(r3);
        this.d = b.f(r3);
        this.e = b.g(r3);
        this.f = b.h(r3);
        this.g = b.i(r3);
        this.h = b.j(r3);
        this.i = b.k(r3);
        this.j = b.l(r3);
        this.k = b.c(r3);
        this.l = b.d(r3);
    }

    /* synthetic */ d(b r1, a r2) {
        this(r1);
    }

    public static b k() {
        return new b(null);
    }

    public long a() {
        return this.g;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public com.yy.hiyo.wallet.base.revenue.prop.bean.c d() {
        return this.l;
    }

    public String e() {
        return this.k;
    }

    public int f() {
        return this.c;
    }

    public List<com.yy.hiyo.wallet.prop.data.bean.c> g() {
        return this.j;
    }

    public String h() {
        return this.a;
    }

    public boolean i() {
        return this.h;
    }

    public boolean j() {
        return this.i;
    }
}
