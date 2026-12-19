package com.yy.hiyo.wallet.pay.request;

import androidx.annotation.WorkerThread;
import com.hiyo.grace.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.proto.PayStatus;
import com.yy.hiyo.wallet.pay.proto.bean.ReportResultResponse;
import com.yy.yylite.commonbase.hiido.l;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> a;
    private com.yy.hiyo.wallet.pay.monitor.a b;
    private Runnable c;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PayUtils.i(d.a(this.a), 10010, "report pay result timeout");
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d a;
        final /* synthetic */ com.yy.billing.base.b b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;
        final /* synthetic */ int f;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a g;
        final /* synthetic */ d h;

        b(d r1, com.yy.hiyo.wallet.base.pay.bean.d r2, com.yy.billing.base.b r3, String r4, boolean r5, int r6, com.yy.hiyo.wallet.base.pay.callback.a r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.b(this.h, this.a, this.b, this.c, this.d, this.f, this.g);
        }
    }

    class c extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d e;
        final /* synthetic */ com.yy.billing.base.b f;
        final /* synthetic */ d g;

        class a implements Runnable {
            final /* synthetic */ RevenueProtoRes a;
            final /* synthetic */ c b;

            a(c r1, RevenueProtoRes r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c r0 = this.b;
                d.e(r0.g, r0.e, r0.f, this.a, r0.d);
            }
        }

        c(d r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3, com.yy.hiyo.wallet.base.pay.bean.d r4, com.yy.billing.base.b r5) {
            this.g = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(g r3, Exception r4, int r5) {
            m.c("FTPayReportPayResult", "reportPayResultAsync", r4, new Object[0]);
            int r6 = com.yy.base.utils.network.g.s(r4);
            if (d.c(this.g) == null) goto L5;
            d.c(this.g).l(this.c, String.valueOf(r6));
        L5:
            u.Z(d.d(this.g));
            String r7 = r4.getMessage();
            PayUtils.i(this.d, r6 + 51000, r7);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            c((RevenueProtoRes) r1, r2);
        }

        public void c(RevenueProtoRes r4, int r5) {
            m.l("FTPayReportPayResult", "reportPayResultAsync onResponse: %s", new Object[]{r4});
            if (d.c(this.g) == null) goto L5;
            d.c(this.g).l(this.c, "0");
        L5:
            u.Z(d.d(this.g));
            if (u.O() == false) goto L8;
            u.q(new a(this, r4));
            return;
        L8:
            d.e(this.g, this.e, this.f, r4, this.d);
        }
    }

    public d(com.yy.hiyo.wallet.base.pay.bean.d r8, com.yy.billing.base.b r9, String r10, boolean r11, com.yy.hiyo.wallet.pay.monitor.a r12, int r13, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> r14) {
        this.c = new a(this);
        this.a = r14;
        this.b = r12;
        h(r8, r9, r10, r11, r13, r14);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a a(d r0) {
        return r0.a;
    }

    static /* synthetic */ void b(d r0, com.yy.hiyo.wallet.base.pay.bean.d r1, com.yy.billing.base.b r2, String r3, boolean r4, int r5, com.yy.hiyo.wallet.base.pay.callback.a r6) {
        r0.i(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.monitor.a c(d r0) {
        return r0.b;
    }

    static /* synthetic */ Runnable d(d r0) {
        return r0.c;
    }

    static /* synthetic */ void e(d r0, com.yy.hiyo.wallet.base.pay.bean.d r1, com.yy.billing.base.b r2, RevenueProtoRes r3, com.yy.hiyo.wallet.base.pay.callback.a r4) {
        r0.g(r1, r2, r3, r4);
    }

    @WorkerThread
    private void g(com.yy.hiyo.wallet.base.pay.bean.d r4, com.yy.billing.base.b r5, RevenueProtoRes r6, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> r7) {
        ReportResultResponse r8 = (ReportResultResponse) com.yy.hiyo.wallet.pay.request.b.c(r6, ReportResultResponse.class);
        if (r8 != null) goto L6;
        PayUtils.i(r7, 51100, "maybe parse response json error");
        return;
    L6:
        PayStatus r9 = PayStatus.valueOf(r8.result);
        if (r9 != PayStatus.HAD_FINISH) goto L11;
        PayUtils.i(r7, r8.result + 51000, r8.result + " , " + r9.getMessage());
        return;
    L11:
        if (r9 == PayStatus.OK) goto L14;
        PayUtils.i(r7, r8.result + 51000, r8.result + " , " + r9.getMessage());
        return;
    L14:
        PayUtils.l(r7, new com.yy.hiyo.wallet.pay.proto.bean.b(r9, r8, r6.result));
    }

    private void h(com.yy.hiyo.wallet.base.pay.bean.d r10, com.yy.billing.base.b r11, String r12, boolean r13, int r14, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> r15) {
        m.l("FTPayReportPayResult", "reportPayResult", new Object[0]);
        u.r(this.c, 20000);
        if (u.O() == false) goto L5;
        u.q(new b(this, r10, r11, r12, r13, r14, r15));
        return;
    L5:
        i(r10, r11, r12, r13, r14, r15);
    }

    private void i(com.yy.hiyo.wallet.base.pay.bean.d r15, com.yy.billing.base.b r16, String r17, boolean r18, int r19, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.b> r20) {
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1045);
        r0.l(com.yy.appbase.account.b.v());
        com.yy.appbase.data.f r3 = com.yy.hiyo.wallet.base.revenue.proto.a.c(r15.e());
        r3.f("seq", r17);
        r3.f("cmd", 1045);
        r3.f("usedChannel", Integer.valueOf(r15.t()));
        r3.f("purchaseData", r16.a);
        r3.f("purchaseSign", r16.b);
        HashMap r13 = new HashMap();
        if (r15.u() == 0) goto L5;
        r13.put("userCouponId", Long.valueOf(r15.u()));
    L5:
        r13.put("confirm", Boolean.valueOf(r18));
        r13.put("retryType", Integer.valueOf(r19));
        r3.f("expand", com.yy.hiyo.wallet.pay.request.b.a(1, r15.s(), r15.m(), l.a(), r15.r(), r13));
        if (PayUtils.z() == false) goto L8;
        PayPlatform r2 = PayPlatform.XIAOMI;
        r3.f("channel", r2.getChannel());
        r3.f("method", r2.getMethod());
    L8:
        r0.m(r3.b());
        if (com.yy.base.utils.g.e() == false) goto L11;
        m.l("FTPayReportPayResult", "reportPayResultAsync param: " + r3.b(), new Object[0]);
    L11:
        com.yy.hiyo.wallet.base.revenue.proto.b r7 = r0.j();
        String r8 = com.yy.hiyo.wallet.base.revenue.proto.a.d("api", r7.d());
        m.l("FTPayReportPayResult", "reportPayResultAsync url: %s", new Object[]{r8});
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r8, r7, new c(this, r17, r20, r15, r16));
    }

    public void f() {
        u.Z(this.c);
        this.a = null;
    }
}
