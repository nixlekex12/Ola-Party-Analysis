package com.yy.hiyo.wallet.base.pay.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class c {

    @SerializedName("uid")
    private long a;

    @SerializedName("amount")
    private double b;

    @SerializedName("currencyType")
    private int c;

    @SerializedName("currencyAmount")
    private long d;

    @SerializedName("chOrderId")
    private String e;

    @SerializedName("expand")
    private String f;

    @SerializedName("usedChannel")
    private int g;

    @SerializedName("payChannel")
    private String h;

    @SerializedName("payMethod")
    private String i;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_APPID)
    private int j;

    @SerializedName("bonusCurrencyAmount")
    private long k;

    @SerializedName("productType")
    private int l;

    @SerializedName("msgIntercept")
    private boolean m;
    private String n;
    private String o;
    private String p;
    private Boolean q;
    private JSONObject r;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private double b;
        private int c;
        private long d;
        private String e;
        private String f;
        private int g;
        private int h;
        private long i;
        private int j;
        private String k;
        private String l;
        private boolean m;
        private String n;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ double b(b r2) {
            return r2.b;
        }

        static /* synthetic */ String c(b r0) {
            return r0.k;
        }

        static /* synthetic */ String d(b r0) {
            return r0.l;
        }

        static /* synthetic */ boolean e(b r0) {
            return r0.m;
        }

        static /* synthetic */ String f(b r0) {
            return r0.n;
        }

        static /* synthetic */ int g(b r0) {
            return r0.c;
        }

        static /* synthetic */ long h(b r2) {
            return r2.d;
        }

        static /* synthetic */ String i(b r0) {
            return r0.e;
        }

        static /* synthetic */ String j(b r0) {
            return r0.f;
        }

        static /* synthetic */ int k(b r0) {
            return r0.g;
        }

        static /* synthetic */ int l(b r0) {
            return r0.h;
        }

        static /* synthetic */ long m(b r2) {
            return r2.i;
        }

        static /* synthetic */ int n(b r0) {
            return r0.j;
        }

        public b o(double r1) {
            this.b = r1;
            return this;
        }

        public b p(int r1) {
            this.h = r1;
            return this;
        }

        public c q() {
            return new c(this, null);
        }

        public b r(long r1) {
            this.d = r1;
            return this;
        }

        public b s(int r1) {
            this.c = r1;
            return this;
        }

        public b t(String r1) {
            this.n = r1;
            return this;
        }

        public b u(Boolean r1) {
            this.m = r1.booleanValue();
            return this;
        }

        public b v(String r1) {
            this.e = r1;
            return this;
        }

        public b w(String r1) {
            this.k = r1;
            return this;
        }

        public b x(String r1) {
            this.l = r1;
            return this;
        }

        public b y(int r1) {
            this.j = r1;
            return this;
        }

        public b z(int r1) {
            this.g = r1;
            return this;
        }
    }

    private c(b r3) {
        this.e = "";
        this.f = "";
        this.h = "";
        this.i = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = Boolean.FALSE;
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.g(r3);
        this.d = b.h(r3);
        this.e = b.i(r3);
        this.f = b.j(r3);
        this.g = b.k(r3);
        this.j = b.l(r3);
        this.k = b.m(r3);
        this.l = b.n(r3);
        this.h = b.c(r3);
        this.i = b.d(r3);
        this.m = b.e(r3);
        this.n = b.f(r3);
    }

    /* synthetic */ c(b r1, a r2) {
        this(r1);
    }

    private boolean a() {
        if (TextUtils.isEmpty(this.f) == false) goto L6;
        return false;
    L6:
        if (this.r == null) goto L13;
        return true;
    L13:
        this.r = com.yy.base.utils.json.a.f(this.f);     // Catch: JSONException -> L9
        return true;
    L9:
        e = move-exception;
        m.e("RechargeInfo", e);
        return false;
    }

    public static b t() {
        return new b(null);
    }

    public double b() {
        return this.b;
    }

    public int c() {
        return this.j;
    }

    public long d() {
        return this.k;
    }

    public String e() {
        return this.e;
    }

    public synchronized double f() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (a() == false) goto L6;
        double r0 = this.r.optDouble("chargeAmount");     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return 0.0d;
    }

    public long g() {
        return this.d;
    }

    public int h() {
        return this.c;
    }

    public String i() {
        return this.f;
    }

    public String j() {
        if (p1.E(this.n) == true) goto L7;
        return this.n;
    L7:
        if (a() == true) goto L10;
        return "";
    L10:
        String r0 = this.r.optString("chDealId");
        this.n = r0;
        return r0;
    }

    public String k() {
        if (p1.E(this.o) == true) goto L7;
        return this.o;
    L7:
        if (a() == true) goto L10;
        return "";
    L10:
        String r0 = this.r.optString("pageId");
        this.o = r0;
        return r0;
    }

    public String l() {
        return this.h;
    }

    public String m() {
        return this.i;
    }

    public int n() {
        return this.l;
    }

    public String o() {
        if (p1.E(this.p) == true) goto L7;
        return this.p;
    L7:
        if (a() == true) goto L10;
        return "";
    L10:
        String r0 = this.r.optString("traceId");
        this.p = r0;
        return r0;
    }

    public long p() {
        return this.a;
    }

    public int q() {
        return this.g;
    }

    public boolean r() {
        if (a() == true) goto L5;
        return false;
    L5:
        Boolean r0 = Boolean.valueOf(this.r.optBoolean("isConvert", false));
        this.q = r0;
        return r0.booleanValue();
    }

    public boolean s() {
        return this.m;
    }

    public String toString() {
        return "RechargeInfo{uid=" + this.a + ", amount=" + this.b + ", currencyType=" + this.c + ", currencyAmount=" + this.d + ", orderId='" + this.e + ", gpOrder='" + this.n + ", bonusCurrencyAmount='" + this.k + ", payChannel='" + this.h + '}';
    }
}
