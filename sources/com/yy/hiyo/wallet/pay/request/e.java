package com.yy.hiyo.wallet.pay.request;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.hiyo.grace.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.proto.PayStatus;
import com.yy.hiyo.wallet.pay.proto.bean.OrderResponse;
import com.yy.yylite.commonbase.hiido.l;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> a;
    private com.yy.hiyo.wallet.pay.monitor.a b;
    private com.yy.hiyo.wallet.base.revenue.internal.c<com.yy.hiyo.wallet.pay.proto.bean.a> c;
    private Runnable d;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PayUtils.i(e.a(this.a), 10008, "request order timeout");
        }
    }

    class b implements Runnable {
        final /* synthetic */ PayPlatform a;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a f;
        final /* synthetic */ e g;

        b(e r1, PayPlatform r2, com.yy.hiyo.wallet.base.pay.bean.d r3, String r4, String r5, com.yy.hiyo.wallet.base.pay.callback.a r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.b(this.g, this.a, this.b, this.c, this.d, this.f);
        }
    }

    class c extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a d;
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.bean.d e;
        final /* synthetic */ e f;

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
                e.e(r0.f, r0.e, this.a, r0.d);
            }
        }

        c(e r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3, com.yy.hiyo.wallet.base.pay.bean.d r4) {
            this.f = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(g r2, Exception r3, int r4) {
            m.c("FTPayRequestOrder", "requestOrderAsync", r3, new Object[0]);
            if (e.c(this.f) == null) goto L5;
            e.c(this.f).l(this.c, String.valueOf(com.yy.base.utils.network.g.s(r3)));
        L5:
            u.Z(e.d(this.f));
            String r5 = r3.getMessage();
            PayUtils.i(this.d, 41001, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            c((RevenueProtoRes) r1, r2);
        }

        public void c(RevenueProtoRes r3, int r4) {
            m.l("FTPayRequestOrder", "requestOrderAsync onResponse %s", new Object[]{r3});
            if (e.c(this.f) == null) goto L5;
            e.c(this.f).l(this.c, "0");
        L5:
            u.Z(e.d(this.f));
            if (u.O() == false) goto L8;
            u.q(new a(this, r3));
            return;
        L8:
            e.e(this.f, this.e, r3, this.d);
        }
    }

    public e(com.yy.hiyo.wallet.base.revenue.internal.c<com.yy.hiyo.wallet.pay.proto.bean.a> r7, PayPlatform r8, com.yy.hiyo.wallet.base.pay.bean.d r9, String r10, String r11, com.yy.hiyo.wallet.pay.monitor.a r12, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> r13) {
        this.d = new a(this);
        this.c = r7;
        this.a = r13;
        this.b = r12;
        j(r8, r9, r10, r11, r13);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a a(e r0) {
        return r0.a;
    }

    static /* synthetic */ void b(e r0, PayPlatform r1, com.yy.hiyo.wallet.base.pay.bean.d r2, String r3, String r4, com.yy.hiyo.wallet.base.pay.callback.a r5) {
        r0.k(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ com.yy.hiyo.wallet.pay.monitor.a c(e r0) {
        return r0.b;
    }

    static /* synthetic */ Runnable d(e r0) {
        return r0.d;
    }

    static /* synthetic */ void e(e r0, com.yy.hiyo.wallet.base.pay.bean.d r1, RevenueProtoRes r2, com.yy.hiyo.wallet.base.pay.callback.a r3) {
        r0.h(r1, r2, r3);
    }

    private String g(String r2) {
        return com.yy.base.utils.json.a.f(com.yy.base.utils.json.a.f(r2).getString("riskData")).optString("challengeExtension");
    L4:
        e = move-exception;
        m.e("FTPayRequestOrder", e);
        return "";
    }

    @WorkerThread
    private void h(com.yy.hiyo.wallet.base.pay.bean.d r5, RevenueProtoRes r6, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> r7) {
        OrderResponse r0 = (OrderResponse) i(r6, OrderResponse.class);
        if (r0 != null) goto L6;
        PayUtils.i(r7, 41001, "maybe parse response json error");
        return;
    L6:
        int r2 = r0.result;
        int r1 = 41000 + r2;
        if (r1 != 40929) goto L11;
        PayUtils.i(r7, r1, g(r0.expand));
        return;
    L11:
        if (r2 != PayStatus.OK.getCode()) goto L13;
        PayUtils.l(r7, new com.yy.hiyo.wallet.pay.proto.bean.a(r5, r0, r6.result));
        return;
    L13:
        if (r1 != 40982) goto L18;
        String r8 = r0.message;
        if (TextUtils.isEmpty(r8) == true) goto L17;
        ToastUtils.q(com.yy.base.g.b, r8, 1);
        goto L18
    L17:
        m.d("FTPayRequestOrder", "message tips is empty", new Object[0]);
    L18:
        PayStatus r9 = PayStatus.valueOf(r0.result);
        String r10 = r0.message;
        if (r10 != null) goto L22;
        r10 = r9.getMessage();
    L22:
        PayUtils.i(r7, r1, r10);
    }

    @Nullable
    @WorkerThread
    private <T> T i(RevenueProtoRes r4, Class<T> r5) {
        if (r4 != null) goto L5;
    L14:
        return null;
    L5:
        if (TextUtils.isEmpty(r4.jsonMsg) == true) goto L14;
        return (T) com.yy.base.utils.json.a.j(r4.jsonMsg, r5);
    L9:
        e = move-exception;
        m.c("FTPayRequestOrder", "parseResponse", e, new Object[0]);
        if (com.yy.base.g.f == true) goto L13;
        return null;
    L13:
        throw e;
    }

    private void j(PayPlatform r9, com.yy.hiyo.wallet.base.pay.bean.d r10, String r11, String r12, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> r13) {
        m.l("FTPayRequestOrder", "requestOrder", new Object[0]);
        u.r(this.d, 10000);
        if (u.O() == false) goto L5;
        u.q(new b(this, r9, r10, r11, r12, r13));
        return;
    L5:
        k(r9, r10, r11, r12, r13);
    }

    private void k(PayPlatform r14, com.yy.hiyo.wallet.base.pay.bean.d r15, String r16, String r17, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.pay.proto.bean.a> r18) {
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r1 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r1.i(1802);
        r1.n(0);
        r1.k(1022);
        r1.l(com.yy.appbase.account.b.v());
        com.yy.appbase.data.f r4 = com.yy.hiyo.wallet.base.revenue.proto.a.c(r15.e());
        r4.f("seq", r16);
        r4.f("cmd", 1022);
        r4.f("usedChannel", Integer.valueOf(r15.t()));
        HashMap r12 = new HashMap();
        int r3 = r15.i();
        if (r3 >= 1) goto L5;
    L7:
        r3 = 9;
    L8:
        r12.put("chargeEntry", Integer.valueOf(r3));
        if (r15.u() == 0) goto L12;
        r12.put("userCouponId", Long.valueOf(r15.u()));
    L12:
        if (TextUtils.isEmpty(r17) == true) goto L15;
        r12.put("currencyCode", r17);
    L15:
        if (r15.h() == null) goto L17;
        r12.putAll(r15.h());
    L17:
        r4.f("expand", com.yy.hiyo.wallet.pay.request.b.a(r15.o(), r15.s(), r15.m(), l.a(), r15.r(), r12));
        r4.f("payChannel", r14.getChannel());
        r4.f("payMethod", r14.getMethod());
        r4.f("amount", Double.valueOf(r15.s()));
        r4.f("chargeCurrencyConfigId", Integer.valueOf(r15.d()));
        r4.f("needUnicast", Boolean.TRUE);
        r4.f("returnUrl", "");
        r1.m(r4.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r2 = r1.j();
        String r5 = com.yy.hiyo.wallet.base.revenue.proto.a.d("api", r2.d());
        m.l("FTPayRequestOrder", "requestOrderAsync url: %s", new Object[]{r5});
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r5, r2, new c(this, r16, r18, r15));
        return;
    L5:
        if (r3 > 4) goto L7;
        goto L7
    }

    public void f() {
        u.Z(this.d);
        this.a = null;
    }
}
