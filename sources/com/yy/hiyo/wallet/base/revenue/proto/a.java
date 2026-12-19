package com.yy.hiyo.wallet.base.revenue.proto;

import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespOriginJsonParseCallback;
import com.yy.appbase.http.f;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.revenue.RevenueUri;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private static long a;
    private static final com.yy.base.okhttp.callback.c<RevenueProtoRes> b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.proto.a$a, reason: collision with other inner class name */
    class C2466a implements INetRespOriginJsonParseCallback<RevenueProtoRes> {
        final /* synthetic */ c a;

        C2466a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public long getCacheEffectiveTime() {
            return 0;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r4, Exception r5, int r6) {
            m.d("RevenueUri", "e = " + r5, new Object[0]);
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r4, r5, r6);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<RevenueProtoRes> r4, int r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append(" sucess ");
            if (com.yy.base.g.f == true) goto L6;
            r3 = "";
        L6:
            r0.append(r3);
            m.l("RevenueUri", r0.toString(), new Object[0]);
            c r6 = this.a;
            if (r6 == null) goto L10;
            r6.b(r4.data, r5);
            return;
        }
    }

    class b implements com.yy.base.okhttp.callback.c<RevenueProtoRes> {
        b() {
        }
    }

    public static abstract class c extends com.yy.base.okhttp.callback.b<RevenueProtoRes> {
        public c() {
            super(a.a());
        }
    }

    static {
        a = System.currentTimeMillis();
        b = new b();
    }

    static /* synthetic */ com.yy.base.okhttp.callback.c a() {
        return b;
    }

    public static com.yy.appbase.data.f b() {
        return c(1805);
    }

    public static com.yy.appbase.data.f c(int r3) {
        com.yy.appbase.data.f r0 = com.yy.appbase.data.f.e();
        r0.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r0.f("sid", 0);
        r0.f("ssid", 0);
        r0.f("appId", 1802);
        if (r3 > 0) goto L6;
        r3 = 1805;
    L6:
        r0.f("currencyType", Integer.valueOf(r3));
        r0.f("seq", f());
        return r0;
    }

    public static String d(String r3, int r4) {
        return p1.p("%s/%s/%s/%s", new Object[]{RevenueUri.a(), r3, 1802, Integer.valueOf(r4)});
    }

    public static void e(String r2, com.yy.hiyo.wallet.base.revenue.proto.b r3, c r4) {
        HttpUtil.httpReq(r2, r3.f(), 2, new C2466a(r4), r3.e());
    }

    public static synchronized String f() {
        monitor-enter(a.class);
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L11
        long r3 = a;     // Catch: Throwable -> L11
        if (r1 <= r3) goto L7;
        a = r1;     // Catch: Throwable -> L11
    L8:
        String r2 = com.yy.appbase.account.b.n() + "_" + a;     // Catch: Throwable -> L11
        monitor-exit(a.class);
        return r2;
    L7:
        a = r3 + 1;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
