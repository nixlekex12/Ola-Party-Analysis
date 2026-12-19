package com.yy.hiyo.wallet.coupon.consume;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.pay.MoneyPayPush;
import net.ihago.money.api.pay.Uri;

/* JADX INFO: loaded from: classes9.dex */
class a implements com.yy.hiyo.wallet.base.revenue.consume.d, f<MoneyPayPush> {
    private com.yy.hiyo.wallet.coupon.consume.c a;
    private com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> b;
    private com.yy.hiyo.wallet.base.revenue.consume.a c;
    private com.yy.hiyo.wallet.base.revenue.pay.b d;
    private Runnable f;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.coupon.consume.a$a, reason: collision with other inner class name */
    class RunnableC2472a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2472a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("ConsumeHandler", "timeout wait for consume notify", new Object[0]);
            a.a(this.a, AdError.SERVER_ERROR_CODE, "timeout wait for consume notify");
        }
    }

    class b implements com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.consume.a a;
        final /* synthetic */ Activity b;
        final /* synthetic */ com.yy.hiyo.wallet.base.m c;
        final /* synthetic */ a d;

        b(a r1, com.yy.hiyo.wallet.base.revenue.consume.a r2, Activity r3, com.yy.hiyo.wallet.base.m r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<ProductItemInfo> r1) {
            d(r1);
        }

        public void d(@Nullable List<ProductItemInfo> r4) {
            if (a.b(this.d) == null) goto L6;
            m.l("ConsumeHandler", "is recharging", new Object[0]);
            return;
        L6:
            a.c(this.d, r4, this.a, this.b);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            m.d("ConsumeHandler", "fetchRechargeList onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
            a.c(this.d, this.c.YG(1805), this.a, this.b);
        }
    }

    class c extends com.yy.hiyo.wallet.base.pay.callback.d {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d
        public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r3) {
            m.l("ConsumeHandler", "recharge onSucceed data: %s", new Object[]{r3});
            u.r(a.d(this.a), 5000);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r4, String r5) {
            super.onFailed(r4, r5);
            m.l("ConsumeHandler", "recharge onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r5});
            a.a(this.a, r4, r5);
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.consume.c a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.consume.b b;
        final /* synthetic */ a c;

        d(a r1, com.yy.hiyo.wallet.base.revenue.consume.c r2, com.yy.hiyo.wallet.base.revenue.consume.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.consume.c a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        e(a r1, com.yy.hiyo.wallet.base.revenue.consume.c r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFailed(this.b, this.c);
        }
    }

    public a(com.yy.hiyo.wallet.coupon.consume.c r2) {
        this.f = new RunnableC2472a(this);
        this.a = r2;
    }

    static /* synthetic */ void a(a r0, int r1, String r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.pay.b b(a r0) {
        return r0.d;
    }

    static /* synthetic */ void c(a r0, List r1, com.yy.hiyo.wallet.base.revenue.consume.a r2, Activity r3) {
        r0.j(r1, r2, r3);
    }

    static /* synthetic */ Runnable d(a r0) {
        return r0.f;
    }

    private void e(int r3, String r4) {
        k();
        com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> r0 = this.b;
        this.b = null;
        if (r0 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r0.onFailed(r3, r4);
        return;
    L8:
        u.W(new e(this, r0, r3, r4));
    }

    private void f(com.yy.hiyo.wallet.base.revenue.consume.b r3) {
        k();
        com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> r0 = this.b;
        this.b = null;
        if (r0 != null) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        r0.b(r3);
        return;
    L8:
        u.W(new d(this, r0, r3));
    }

    private void g(Activity r4, com.yy.hiyo.wallet.base.revenue.consume.a r5) {
        HashMap r0 = new HashMap(1);
        r0.put("gameId", r5.d());
        r0.put("usedChannel", 1932);
        com.yy.hiyo.wallet.base.m r1 = (com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class);
        r1.Iu(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r0, new b(this, r5, r4, r1));
    }

    private com.yy.hiyo.wallet.base.revenue.consume.b h() {
        return com.yy.hiyo.wallet.base.revenue.consume.b.a().k(this.c.f()).g(this.c.a()).h(this.c.b()).i(this.c.c()).j(this.c.e()).f();
    }

    private void j(@Nullable List<ProductItemInfo> r6, com.yy.hiyo.wallet.base.revenue.consume.a r7, Activity r8) {
        int r0 = r7.e();
        if (r.f(r6) == true) goto L27;
        ProductItemInfo r1 = null;
        Iterator<ProductItemInfo> r2 = r6.iterator();
    L6:
        if (r2.hasNext() == false) goto L12;
        ProductItemInfo r3 = r2.next();
        if (r3 == null) goto L6;
        if (r3.cid != r0) goto L6;
        r1 = r3;
    L12:
        if (r1 != null) goto L21;
        Iterator<ProductItemInfo> r9 = r6.iterator();
    L15:
        if (r9.hasNext() == false) goto L21;
        ProductItemInfo r4 = r9.next();
        if (r4 == null) goto L15;
        if (r4.relatedCid() != r0) goto L15;
        r1 = r4;
    L21:
        if (r1 == null) goto L27;
        com.yy.hiyo.wallet.base.pay.bean.d r10 = i(r1, r7.d(), r7.g());
        Map<String, Object> r11 = r7.i();
        r11.put("goodsName", r1.name);
        if (r1.relatedCid() <= 0) goto L25;
        r11.put("relatedCid", Integer.valueOf(r1.relatedCid()));
    L25:
        r10.b(r11);
        m(r8, r10);
        return;
    L27:
        e(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "can not found product to recharge");
    }

    private void k() {
        com.yy.hiyo.wallet.coupon.consume.c r0 = this.a;
        if (r0 == null) goto L5;
        r0.b(this);
    L5:
        com.yy.hiyo.proto.r.o().S(this);
        this.d = null;
    }

    private void m(Activity r4, com.yy.hiyo.wallet.base.pay.bean.d r5) {
        com.yy.hiyo.proto.r.o().B(this);
        this.d = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.m.class)).Vd(PayUtils.v(), r4, r5, new c(this));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.money.api.pay";
    }

    protected com.yy.hiyo.wallet.base.pay.bean.d i(ProductItemInfo r7, String r8, String r9) {
        com.yy.hiyo.wallet.base.pay.bean.d r10 = com.yy.hiyo.wallet.base.pay.bean.d.z().u(r7.getProductId()).o(r7.cid).w(1).y(r7.getSrcAmount()).x(r7.getSrcCurrencySymbol()).z(1932).q(r7.destAmount).r(r7.isCurrencyCodeEnable()).v(r7.productType).p(r7.mOffersCurrencyType).t(r9).n();
        r10.A(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        if (TextUtils.isEmpty(r8) == true) goto L5;
        r10.a("gameId", r8);
        r10.a("clientGid", r8);
    L5:
        String r11 = l.l();
        if (TextUtils.isEmpty(r11) == true) goto L12;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L12;
        j r3 = r2.tm(r11);
        if (r3 == null) goto L12;
        int r12 = r3.R2().yf().mode;
        String r0 = r3.R2().yf().getPluginId();
        boolean r1 = r3.T2().W8();
        int r4 = r12;
        String r5 = r0;
        boolean r6 = r1;
    L13:
        if (r11 != null) goto L15;
        String r13 = "";
    L16:
        r10.c(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, r4, r6, r5, r13);
        return r10;
    L15:
        r13 = r11;
    L12:
        r5 = r8;
        r4 = -1;
        r6 = false;
        goto L13
    }

    public void l(@NonNull MoneyPayPush r3) {
        if (r3.uri != Uri.kUriDeductionNotify) goto L6;
        u.Z(this.f);
        m.l("ConsumeHandler", " consume notify: %s", new Object[]{r3.deduction_notify});
        f(h());
        return;
    }

    public void n(Activity r1, com.yy.hiyo.wallet.base.revenue.consume.a r2, com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> r3) {
        this.b = r3;
        this.c = r2;
        g(r1, r2);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
        l((MoneyPayPush) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
