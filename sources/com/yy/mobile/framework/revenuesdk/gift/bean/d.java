package com.yy.mobile.framework.revenuesdk.gift.bean;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {

    @NotNull
    public static final a r = null;
    private long a;
    private long b;
    private int c;
    private long d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private int j;

    @NotNull
    private String k;
    private double l;
    private double m;
    private int n;

    @NotNull
    private String o;
    private int p;

    @NotNull
    private String q;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a(@NotNull JSONObject r4) {
            Intrinsics.checkNotNullParameter(r4, "json");
            d r0 = new d();
            r0.k(r4.optLong("id"));
            r0.o(r4.optLong("uid"));
            r0.b(r4.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID));
            r0.a(r4.optLong("acquireTime"));
            r0.q(r4.optLong("validStartTime"));
            r0.p(r4.optLong("validEndTime"));
            r0.l(r4.optLong("lockReleaseTime"));
            r0.n(r4.optInt("status"));
            r0.d(r4.optInt("couponId"));
            r0.g(r4.optInt("couponType"));
            String r1 = r4.optString("couponName");
            Intrinsics.checkNotNullExpressionValue(r1, "json.optString(\"couponName\")");
            r0.f(r1);
            r0.e(r4.optDouble("couponLimitAmount"));
            r0.c(r4.optDouble("couponAmount"));
            r0.h(r4.optInt("couponUseWay"));
            r0.m(r4.optInt("srcType"));
            String r2 = r4.optString("couponUseWayInfo");
            Intrinsics.checkNotNullExpressionValue(r2, "json.optString(\"couponUseWayInfo\")");
            r0.i(r2);
            String r5 = r4.optString("humanId");
            Intrinsics.checkNotNullExpressionValue(r5, "json.optString(\"humanId\")");
            r0.j(r5);
            return r0;
        }
    }

    static {
        r = new a(null);
    }

    public d() {
        this.h = 1;
        this.j = 1;
        this.k = "";
        this.o = "";
        this.p = 9;
        this.q = "";
    }

    public final void a(long r1) {
        this.d = r1;
    }

    public final void b(int r1) {
        this.c = r1;
    }

    public final void c(double r1) {
        this.m = r1;
    }

    public final void d(int r1) {
        this.i = r1;
    }

    public final void e(double r1) {
        this.l = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void g(int r1) {
        this.j = r1;
    }

    public final void h(int r1) {
        this.n = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void k(long r1) {
        this.a = r1;
    }

    public final void l(long r1) {
        this.g = r1;
    }

    public final void m(int r1) {
        this.p = r1;
    }

    public final void n(int r1) {
        this.h = r1;
    }

    public final void o(long r1) {
        this.b = r1;
    }

    public final void p(long r1) {
        this.f = r1;
    }

    public final void q(long r1) {
        this.e = r1;
    }
}
