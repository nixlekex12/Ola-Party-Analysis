package com.yy.hiyo.wallet.base.revenue.proto;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.f;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final JSONObject e;
    private final String f;
    private final Map<String, String> g;
    private final Map<String, String> h;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        a(b r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.b, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.proto.b$b, reason: collision with other inner class name */
    public static final class C2467b {
        private String a;
        private int b;
        private int c;
        private int d;
        private JSONObject e;
        private String f;
        private String g;
        private Map<String, String> h;

        private C2467b() {
            this.b = -1;
            this.c = -1;
        }

        /* synthetic */ C2467b(a r1) {
            this();
        }

        static /* synthetic */ String a(C2467b r0) {
            return r0.a;
        }

        static /* synthetic */ int b(C2467b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(C2467b r0) {
            return r0.c;
        }

        static /* synthetic */ int d(C2467b r0) {
            return r0.d;
        }

        static /* synthetic */ JSONObject e(C2467b r0) {
            return r0.e;
        }

        static /* synthetic */ String f(C2467b r0) {
            return r0.g;
        }

        static /* synthetic */ Map g(C2467b r0) {
            return r0.h;
        }

        static /* synthetic */ String h(C2467b r0) {
            return r0.f;
        }

        public C2467b i(int r1) {
            this.c = r1;
            return this;
        }

        public b j() {
            if (this.b == (-1)) goto L11;
            if (this.c == (-1)) goto L11;
            if (this.e == null) goto L11;
            this.a = f.e().f("cmd", Integer.valueOf(this.b)).f("appId", Integer.valueOf(this.c)).f("version", Integer.valueOf(this.d)).f("jsonMsg", this.e).a();
            this.g = n0.i("turnover" + this.a);
            HashMap r0 = new HashMap(2);
            this.h = r0;
            r0.put("sign", this.g);
            this.h.put(RemoteMessageConst.DATA, this.a);
            m.l("RevenueProtoReq", "cmd: %s, countryCode: %s, sign: %s, data: %s", new Object[]{Integer.valueOf(this.b), this.f, this.g, this.a});
            return new b(this, null);
        L11:
            throw new IllegalArgumentException("illegal argument");
        }

        public C2467b k(int r1) {
            this.b = r1;
            return this;
        }

        public C2467b l(String r1) {
            this.f = r1;
            return this;
        }

        public C2467b m(JSONObject r1) {
            this.e = r1;
            return this;
        }

        public C2467b n(int r1) {
            this.d = r1;
            return this;
        }
    }

    private b(C2467b r4) {
        this.a = C2467b.a(r4);
        this.b = C2467b.b(r4);
        this.c = C2467b.c(r4);
        this.d = C2467b.d(r4);
        this.e = C2467b.e(r4);
        this.f = C2467b.f(r4);
        this.g = C2467b.g(r4);
        Map<String, String> r0 = CommonHttpHeader.getRevenueHeaderMap();
        this.h = r0;
        if (TextUtils.isEmpty(C2467b.h(r4)) == true) goto L5;
        r0.put("country", c(C2467b.h(r4)));
    L5:
        b(C2467b.h(r4));
    }

    /* synthetic */ b(C2467b r1, a r2) {
        this(r1);
    }

    static /* synthetic */ void a(b r0, String r1) {
        r0.h(r1);
    }

    private void b(String r4) {
        if (r.s(r4) <= 3) goto L6;
        m.d("RevenueProtoReq", "checkCountry %s", new Object[]{r4});
        u.q(new a(this, r4));
        return;
    }

    private String c(String r2) {
        if (r2 != null) goto L6;
        return "";
    L6:
        return r2.toUpperCase(Locale.US);
    }

    public static C2467b g() {
        return new C2467b(null);
    }

    private void h(String r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "revenue_country");
        r0.h("sfield", r4);
        r0.f("ifield", this.b);
        i.M(r0);
        if (g.e() == true) goto L6;
        return;
    L6:
        throw new RuntimeException("营收请求非法国家码 " + r4);
    }

    public int d() {
        return this.b;
    }

    public Map<String, String> e() {
        return this.h;
    }

    public Map<String, String> f() {
        return this.g;
    }

    public String toString() {
        return "RevenueProtoReq{, cmd=" + this.b + ", appId=" + this.c + ", version=" + this.d + ", sign='" + this.f + "', header=" + this.h + ", jsonMsg='" + this.e + "', data='" + this.a + "', params=" + this.g + '}';
    }
}
