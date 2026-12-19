package com.yy.hiyo.wallet.coupon.net;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.g;
import com.huawei.hms.actions.SearchIntents;
import com.yy.appbase.data.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.featurelog.d;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.CouponDiscountBean;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.coupon.bean.CouponDiscountResponse;
import com.yy.hiyo.wallet.coupon.bean.CouponListResponse;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private final Map<Long, CouponDiscountResponse> a;

    class a extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ b f;

        a(b r1, com.yy.hiyo.wallet.base.pay.callback.a r2, String r3, boolean r4) {
            this.f = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        public static /* synthetic */ void c(a r0, RevenueProtoRes r1, com.yy.hiyo.wallet.base.pay.callback.a r2, boolean r3) {
            r0.d(r1, r2, r3);
        }

        private /* synthetic */ void d(RevenueProtoRes r2, com.yy.hiyo.wallet.base.pay.callback.a r3, boolean r4) {
            b.a(this.f, r2, r3, r4);
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(g r2, Exception r3, int r4) {
            d.a("FTPayCouponCouponRequest", "queryCouponListAsync onError", new Object[]{r3});
            String r5 = r3.getMessage();
            PayUtils.i(this.c, 30002, r5);
            int r6 = com.yy.base.utils.network.g.s(r3);
            com.yy.hiyo.wallet.pay.monitor.b.n(this.d, String.valueOf(r6));
            com.yy.hiyo.wallet.pay.monitor.b.h(this.d, r6, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            e((RevenueProtoRes) r1, r2);
        }

        public void e(final RevenueProtoRes r3, int r4) {
            d.b("FTPayCouponCouponRequest", "queryCouponListAsync onResponse: %s", new Object[]{r3});
            if (u.O() == false) goto L5;
            final com.yy.hiyo.wallet.base.pay.callback.a r5 = this.c;
            final boolean r0 = this.e;
            u.q(new com.yy.hiyo.wallet.coupon.net.a(this, r3, r5, r0));
            return;
        L5:
            b.a(this.f, r3, this.c, this.e);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.coupon.net.b$b, reason: collision with other inner class name */
    class C2473b extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a d;
        final /* synthetic */ String e;
        final /* synthetic */ long f;
        final /* synthetic */ b g;

        C2473b(b r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3, String r4, long r5) {
            this.g = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
        }

        public static /* synthetic */ void c(C2473b r0, RevenueProtoRes r1, String r2, long r3, com.yy.hiyo.wallet.base.pay.callback.a r5) {
            r0.d(r1, r2, r3, r5);
        }

        private /* synthetic */ void d(RevenueProtoRes r9, String r10, long r11, com.yy.hiyo.wallet.base.pay.callback.a r13) {
            CouponDiscountResponse r3 = (CouponDiscountResponse) com.yy.hiyo.wallet.pay.request.b.c(r9, CouponDiscountResponse.class);
            b.b(this.g, r9, r3, r10, r11, r13);
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(g r2, Exception r3, int r4) {
            d.b("FTPayCouponCouponRequest", "queryCouponDiscountAsync onError", new Object[]{this.c});
            String r5 = r3.getMessage();
            PayUtils.i(this.d, 30002, r5);
            int r6 = com.yy.base.utils.network.g.s(r3);
            com.yy.hiyo.wallet.pay.monitor.b.n(this.e, String.valueOf(r6));
            com.yy.hiyo.wallet.pay.monitor.b.h(this.e, r6, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            e((RevenueProtoRes) r1, r2);
        }

        public void e(final RevenueProtoRes r8, int r9) {
            d.b("FTPayCouponCouponRequest", "queryCouponDiscountAsync onResponse: %s", new Object[]{r8});
            if (u.O() == false) goto L5;
            final String r3 = this.e;
            final long r4 = this.f;
            final com.yy.hiyo.wallet.base.pay.callback.a r6 = this.d;
            u.q(new c(this, r8, r3, r4, r6));
            return;
        L5:
            b.b(this.g, r8, (CouponDiscountResponse) com.yy.hiyo.wallet.pay.request.b.c(r8, CouponDiscountResponse.class), this.e, this.f, this.d);
        }
    }

    public b() {
        this.a = new ConcurrentHashMap();
    }

    static /* synthetic */ void a(b r0, RevenueProtoRes r1, com.yy.hiyo.wallet.base.pay.callback.a r2, boolean r3) {
        r0.d(r1, r2, r3);
    }

    static /* synthetic */ void b(b r0, RevenueProtoRes r1, CouponDiscountResponse r2, String r3, long r4, com.yy.hiyo.wallet.base.pay.callback.a r6) {
        r0.c(r1, r2, r3, r4, r6);
    }

    @WorkerThread
    private void c(@Nullable RevenueProtoRes r4, CouponDiscountResponse r5, String r6, long r7, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponDiscountBean>> r9) {
        if (r5 != null) goto L8;
        PayUtils.i(r9, 30001, "maybe parse response json error");
        if (r4 == null) goto L16;
        com.yy.hiyo.wallet.pay.monitor.b.h(r6, 30001, "maybe parse response json error");
        return;
    L16:
        return;
    L8:
        if (r4 == null) goto L10;
        com.yy.hiyo.wallet.pay.monitor.b.i(r5.seq, r4.result, r5.result, new String[0]);
    L10:
        int r8 = r5.result;
        if (r8 == 1) goto L14;
        d.b("FTPayCouponCouponRequest", "queryCouponDiscountAsync error code: %d", new Object[]{Integer.valueOf(r8)});
        PayUtils.i(r9, r5.result, r5.message);
        return;
    L14:
        this.a.put(Long.valueOf(r7), r5);
        PayUtils.l(r9, r5.discountList);
    }

    @WorkerThread
    private void d(RevenueProtoRes r8, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> r9, boolean r10) {
        CouponListResponse r11 = (CouponListResponse) com.yy.hiyo.wallet.pay.request.b.c(r8, CouponListResponse.class);
        if (r11 != null) goto L6;
        PayUtils.i(r9, 30001, "maybe parse response json error");
        return;
    L6:
        int r0 = r11.result;
        if (r0 == 1) goto L10;
        d.b("FTPayCouponCouponRequest", "queryCouponListAsync error code: %d", new Object[]{Integer.valueOf(r0)});
        PayUtils.i(r9, r11.result, r11.message);
        return;
    L10:
        List<CouponBean> r1 = r11.userCouponList;
        if (r.f(r1) == true) goto L16;
        long r2 = System.currentTimeMillis();
        Iterator<CouponBean> r3 = r1.iterator();
    L14:
        if (r3.hasNext() == false) goto L16;
        CouponBean r4 = r3.next();
        r4.serverCurrentTime = r11.serverCurrentTime;
        r4.localCurrentTime = r2;
    L16:
        if (r10 == true) goto L18;
        ((m) ServiceManagerProxy.getService(m.class)).Sf().setCouponList(r1);
    L18:
        PayUtils.l(r9, r1);
    }

    public void e(long r14, List<Integer> r16, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponDiscountBean>> r17) {
        if (r.f(r16) == false) goto L7;
        com.yy.base.logger.m.d("CouponRequest", "queryCouponDiscountAsync chargeConfigIds is empty", new Object[0]);
        PayUtils.i(r17, 30002, "chargeConfigIds is empty");
        return;
    L7:
        if (this.a.containsKey(Long.valueOf(r14)) == false) goto L13;
        CouponDiscountResponse r3 = this.a.get(Long.valueOf(r14));
        if (r3 == null) goto L12;
        com.yy.base.logger.m.l("CouponRequest", "queryCouponDiscountAsync return from cache", new Object[0]);
        c(null, r3, "", r14, r17);
        return;
    L12:
        this.a.remove(Long.valueOf(r14));
    L13:
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1052);
        r0.l(com.yy.appbase.account.b.v());
        String r4 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        f r5 = com.yy.hiyo.wallet.base.revenue.proto.a.b();
        r5.f("cmd", 1052);
        r5.f("seq", r4);
        r5.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r5.f("appId", 1802);
        r5.f("userCouponId", Long.valueOf(r14));
        r5.f("usedChannel", Integer.valueOf(PayUtils.w()));
        JSONArray r1 = new JSONArray();
        Iterator<Integer> r6 = r16.iterator();
    L15:
        if (r6.hasNext() == false) goto L17;
        r1.put(r6.next());
        goto L15
    L17:
        r5.f("chargeConfigIds", r1);
        r0.m(r5.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r8 = r0.j();
        String r9 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r8.d());
        d.b("FTPayCouponCouponRequest", "queryCouponDiscountAsync userCouponId：%s ,url: %s", new Object[]{r14 + "", r9});
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r9, r8, new C2473b(this, r9, r17, r4, r14));
    }

    public void f(boolean r9, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> r10) {
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1047);
        r0.l(com.yy.appbase.account.b.v());
        String r4 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        f r5 = com.yy.hiyo.wallet.base.revenue.proto.a.b();
        r5.f("cmd", 1047);
        r5.f("seq", r4);
        r5.f("uid", Long.valueOf(com.yy.appbase.account.b.n()));
        r5.f("goodsType", 9);
        r5.f("appId", 1802);
        r5.f("usedChannel", Integer.valueOf(PayUtils.w()));
        r5.f("hasUsed", Boolean.valueOf(r9));
        r0.m(r5.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r1 = r0.j();
        String r2 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r1.d());
        d.b("FTPayCouponCouponRequest", "queryCouponListAsync url: %s", new Object[]{r2});
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r2, r1, new a(this, r10, r4, r9));
    }
}
