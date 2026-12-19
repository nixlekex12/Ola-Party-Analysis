package com.yy.hiyo.wallet.base.pay.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.data.RechargeDbBean;
import com.yy.base.utils.r;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class d {

    @SerializedName("quantity")
    private int a;

    @SerializedName("unitPrice")
    private double b;

    @SerializedName("product_id")
    private String c;

    @SerializedName("srcCurrencySymbol")
    private String d;

    @SerializedName("chargeConfigId")
    private int e;

    @SerializedName("usedChannel")
    private int f;

    @SerializedName("currencyAmount")
    private long g;

    @SerializedName("productType")
    private int h;

    @SerializedName("currencyCodeDisable")
    private int i;

    @SerializedName("expand")
    private String j;

    @SerializedName("msgIntercept")
    private boolean k;

    @SerializedName("pageId")
    private String l;

    @SerializedName("currencyType")
    private int m;

    @SerializedName("payChannel")
    private String n;

    @SerializedName("payMethod")
    private String o;

    @SerializedName("payWay")
    private int p;
    private long q;
    private int r;
    private boolean s;
    private Map<String, Object> t;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private double b;
        private String c;
        private String d;
        private int e;
        private int f;
        private long g;
        private long h;
        private int i;
        private boolean j;
        private boolean k;
        private String l;
        private int m;

        private b() {
            this.a = 1;
            this.j = true;
            this.l = "";
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ double b(b r2) {
            return r2.b;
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

        static /* synthetic */ String f(b r0) {
            return r0.c;
        }

        static /* synthetic */ String g(b r0) {
            return r0.d;
        }

        static /* synthetic */ int h(b r0) {
            return r0.e;
        }

        static /* synthetic */ int i(b r0) {
            return r0.f;
        }

        static /* synthetic */ long j(b r2) {
            return r2.g;
        }

        static /* synthetic */ long k(b r2) {
            return r2.h;
        }

        static /* synthetic */ int l(b r0) {
            return r0.i;
        }

        static /* synthetic */ boolean m(b r0) {
            return r0.j;
        }

        public b A(long r1) {
            this.h = r1;
            return this;
        }

        public d n() {
            return new d(this, null);
        }

        public b o(int r1) {
            this.e = r1;
            return this;
        }

        public b p(int r1) {
            this.m = r1;
            return this;
        }

        public b q(long r1) {
            this.g = r1;
            return this;
        }

        public b r(boolean r1) {
            this.j = r1;
            return this;
        }

        public b s(boolean r1) {
            this.k = r1;
            return this;
        }

        public b t(String r1) {
            this.l = r1;
            return this;
        }

        public b u(String r1) {
            this.c = r1;
            return this;
        }

        public b v(int r1) {
            this.i = r1;
            return this;
        }

        public b w(int r1) {
            this.a = r1;
            return this;
        }

        public b x(String r1) {
            this.d = r1;
            return this;
        }

        public b y(double r1) {
            this.b = r1;
            return this;
        }

        public b z(int r1) {
            this.f = r1;
            return this;
        }
    }

    private d(b r4) {
        this.a = 1;
        this.n = "";
        this.o = "";
        this.p = -1;
        this.s = true;
        this.a = b.a(r4);
        this.b = b.b(r4);
        this.c = b.f(r4);
        this.d = b.g(r4);
        this.e = b.h(r4);
        this.f = b.i(r4);
        this.g = b.j(r4);
        this.q = b.k(r4);
        this.h = b.l(r4);
        this.i = 1 ^ (b.m(r4) ? 1 : 0);
        this.k = b.c(r4);
        this.l = b.d(r4);
        this.m = b.e(r4);
    }

    /* synthetic */ d(b r1, a r2) {
        this(r1);
    }

    public static d p(RechargeDbBean r8) {
        d r0 = z().u(r8.j()).o(r8.a()).w(1).y(r8.i()).x(r8.p()).z(r8.s()).q(r8.c()).v(r8.k()).s(r8.v()).p(r8.b()).n();
        r0.A(103);
        r0.B(true);
        String r6 = r8.d();
        if (TextUtils.isEmpty(r6) == true) goto L5;
        r0.a("gameId", r6);
    L5:
        r0.c(103, -1, false, r6, "");
        return r0;
    }

    public static com.yy.billing.base.b q(RechargeDbBean r7) {
        return new com.yy.billing.base.b(r7.l(), r7.m(), r7.e(), r7.h(), r7.n());
    }

    public static b z() {
        return new b(null);
    }

    public void A(int r1) {
        this.r = r1;
    }

    public void B(boolean r1) {
        this.s = r1;
    }

    public synchronized void a(String r2, Object r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L13;
        if (r3 == null) goto L13;
        if (this.t != null) goto L10;
        this.t = new HashMap();     // Catch: Throwable -> L15
    L10:
        this.t.put(r2, r3);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L13:
        monitor-exit(this);
    }

    public synchronized void b(Map<String, Object> r2) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (r.g(r2) == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.t != null) goto L10;
        this.t = new HashMap();     // Catch: Throwable -> L13
    L10:
        this.t.putAll(r2);     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public void c(int r4, int r5, boolean r6, String r7, String r8) {
        if (r5 <= 0) goto L16;
        if (v("plugin") == true) goto L7;
        a("plugin", "" + r5);
    L7:
        if (v("inSeat") == true) goto L10;
        a("inSeat", "" + r6);
    L10:
        if (v("roomGid") == true) goto L13;
        a("roomGid", r7);
    L13:
        if (v("cid") == true) goto L16;
        a("cid", r8);
    L16:
        if (v("fromType") == true) goto L19;
        a("fromType", Integer.valueOf(r4));
    L19:
        if (v("clientGid") == false) goto L21;
        return;
    L21:
        if (TextUtils.isEmpty(r7) == true) goto L25;
        a("clientGid", r7);
        return;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.m;
    }

    public long f() {
        return this.g;
    }

    public synchronized Object g(String r2) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.t == null) goto L11;
        if (TextUtils.isEmpty(r2) == true) goto L11;
        Object r3 = this.t.get(r2);     // Catch: Throwable -> L13
        monitor-exit(this);
        return r3;
    L11:
        monitor-exit(this);
        return null;
    }

    public Map<String, Object> h() {
        if (this.t != null) goto L5;
        return null;
    L5:
        return new HashMap(this.t);
    }

    public int i() {
        return this.r;
    }

    public String j() {
        return this.j;
    }

    public String k() {
        return this.l;
    }

    public int l() {
        return this.p;
    }

    public String m() {
        return this.c;
    }

    public int n() {
        return this.h;
    }

    public int o() {
        return this.a;
    }

    public String r() {
        return this.d;
    }

    public double s() {
        return this.b;
    }

    public int t() {
        return this.f;
    }

    public String toString() {
        return "RechargeParam{quantity=" + this.a + ", unitPrice=" + this.b + ", productId='" + this.c + "', srcCurrencySymbol='" + this.d + "', chargeConfigId=" + this.e + ", useChannel=" + this.f + ", userCouponId=" + this.q + ", productType=" + this.h + ", currencyType=" + this.m + '}';
    }

    public long u() {
        return this.q;
    }

    public synchronized boolean v(String r3) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L13;
        boolean r4 = this.t.containsKey(r3);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r4;
    L13:
        monitor-exit(this);
        return false;
    }

    public boolean w() {
        if (this.i != 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean x() {
        if (this.h != 1) goto L5;
    L7:
        return false;
    L5:
        if (this.s == false) goto L7;
        return true;
    }

    public boolean y() {
        return this.k;
    }
}
