package com.yy.hiyo.wallet.pay;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.t0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.accumulate.AccumulateManager;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.CouponDiscountBean;
import com.yy.hiyo.wallet.base.pay.bean.OrderInfoRes;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import com.yy.hiyo.wallet.pay.platform.PlatformPayFactory;
import com.yy.hiyo.wallet.pay.sku.SkuDetailManager;
import com.yy.hiyo.wallet.recharge.internal.RechargeService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
public class f implements com.yy.hiyo.wallet.base.m, com.yy.framework.core.t, com.yy.hiyo.wallet.pay.handler.c {
    private final com.yy.hiyo.wallet.base.revenue.internal.c a;
    private com.yy.hiyo.wallet.pay.b b;
    private final com.yy.hiyo.wallet.pay.request.c c;
    private final List<com.yy.hiyo.wallet.base.revenue.pay.b> d;
    private com.yy.hiyo.wallet.coupon.net.b f;
    private com.yy.hiyo.wallet.pay.request.a g;
    private com.yy.hiyo.wallet.pay.request.f h;
    private final SkuDetailManager i;
    private final q j;
    private final CurrencyChangedBro k;

    class a implements com.yy.hiyo.wallet.base.revenue.pay.c {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.pay.c
        public void mM(com.yy.hiyo.wallet.base.pay.bean.c r2) {
            f.f(this.a).b(r2);
            this.a.Sf().forceReq();
            ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.b.class)).md(true);
        }
    }

    class b implements com.yy.hiyo.wallet.base.pay.callback.c {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.c a;
        final /* synthetic */ f b;

        b(f r1, com.yy.hiyo.wallet.base.pay.callback.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.c
        public void a(com.yy.billing.base.b r2) {
            PayUtils.j(this.a, r2);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            d(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.c
        public int c() {
            com.yy.hiyo.wallet.base.pay.callback.c r0 = this.a;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.c();
        }

        public void d(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r2) {
            PayUtils.l(this.a, r2);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r2, String r3) {
            PayUtils.i(this.a, r2, r3);
        }
    }

    class c implements com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a a;
        final /* synthetic */ f b;

        c(f r1, com.yy.hiyo.wallet.base.pay.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<ProductItemInfo> r1) {
            d(r1);
        }

        public void d(@Nullable List<ProductItemInfo> r2) {
            PayUtils.l(this.a, r2);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r2, String r3) {
            PayUtils.i(this.a, r2, r3);
        }
    }

    class d implements Runnable {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.f(this.a).f();
        }
    }

    public f() {
        this.d = new ArrayList();
        z.i().p(com.yy.framework.core.e.i, this);
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
        z.i().p(com.yy.framework.core.e.p, this);
        SkuDetailManager r0 = new SkuDetailManager();
        this.i = r0;
        com.yy.hiyo.wallet.base.revenue.internal.c<com.yy.hiyo.wallet.pay.proto.bean.a> r1 = RechargeService.a.a(r0);
        this.a = r1;
        com.yy.hiyo.wallet.pay.request.c r2 = new com.yy.hiyo.wallet.pay.request.c(r1);
        this.c = r2;
        q r3 = new q();
        this.j = r3;
        r3.b(new a(this));
        this.k = new CurrencyChangedBro();
        if (com.yy.base.g.q == false) goto L5;
        r2.k();
    L5:
        AccumulateManager.INSTANCE.registerAccRechargeListener();
        PayService_GameKt.e(this);
    }

    public static /* synthetic */ void c(f r0) {
        r0.s();
    }

    public static /* synthetic */ Unit d(f r0, com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        return r0.u(r1);
    }

    public static /* synthetic */ void e(f r0) {
        r0.t();
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.c f(f r0) {
        return r0.a;
    }

    private com.yy.hiyo.wallet.coupon.net.b i() {
        if (this.f != null) goto L6;
        this.f = new com.yy.hiyo.wallet.coupon.net.b();
    L6:
        return this.f;
    }

    private com.yy.hiyo.wallet.pay.request.a l() {
        if (this.g != null) goto L6;
        this.g = new com.yy.hiyo.wallet.pay.request.a();
    L6:
        return this.g;
    }

    private com.yy.hiyo.wallet.pay.b n() {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.wallet.pay.b();
    L6:
        return this.b;
    }

    private com.yy.hiyo.wallet.pay.request.f q() {
        if (this.h != null) goto L6;
        this.h = new com.yy.hiyo.wallet.pay.request.f();
    L6:
        return this.h;
    }

    private /* synthetic */ void s() {
        this.i.l();
    }

    private /* synthetic */ void t() {
        this.c.k();
        NE();
    }

    private /* synthetic */ Unit u(com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        b((com.yy.hiyo.wallet.base.revenue.internal.b) r1);
        return null;
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void Iu(int r7, Map<String, Object> r8, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r9) {
        sF(r7, 1805, "", r8, r9);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void NE() {
        com.yy.base.taskexecutor.u.q(new d(this));
    }

    @Override // com.yy.hiyo.wallet.base.m
    public com.yy.hiyo.wallet.base.n Ot() {
        return Ym(PayUtils.v());
    }

    @Override // com.yy.hiyo.wallet.base.m
    public BalanceKvoInfo Sf() {
        return n().d();
    }

    @Override // com.yy.hiyo.wallet.base.m
    @NonNull
    public com.yy.hiyo.wallet.base.revenue.pay.b Vd(@NonNull PayPlatform r4, @NonNull Activity r5, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r6, com.yy.hiyo.wallet.base.pay.callback.c r7) {
        com.yy.base.logger.m.l("FTPayPayService", "recharge platform: %s, info: %s", new Object[]{r4, r6});
        com.yy.hiyo.wallet.pay.platform.utils.c.c(r5);
        PayService_GameKt.f(this, r6);
        com.yy.hiyo.wallet.base.revenue.pay.b r8 = h(r4, new e(this));
        r8.d(r5, r6, new b(this, r7));
        this.d.add(r8);
        return r8;
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void Xi(com.yy.hiyo.wallet.base.revenue.pay.c r2) {
        this.j.g(r2);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void Y0(com.yy.hiyo.wallet.base.pay.callback.b r2) {
        this.a.Y0(r2);
    }

    @Override // com.yy.hiyo.wallet.base.m
    @Nullable
    public List<ProductItemInfo> YG(int r2) {
        return this.c.j(r2);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public com.yy.hiyo.wallet.base.n Ym(PayPlatform r1) {
        return PlatformPayFactory.d(r1);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void Yo(boolean r2, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> r3) {
        i().f(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void ac(long r2, List<Integer> r4, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponDiscountBean>> r5) {
        i().e(r2, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.pay.handler.c
    public void b(com.yy.hiyo.wallet.base.revenue.internal.b r4) {
        com.yy.base.logger.m.l("FTPayPayService", "onHandlerFinished", new Object[0]);
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.d.remove(r4) == false) goto L9;
        r4.destroy();
        return;
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void ce(com.yy.hiyo.wallet.base.revenue.pay.a r2) {
        this.k.i(r2);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void de(com.yy.hiyo.wallet.base.pay.callback.a<SuperBeanInfo> r2) {
        q().a(r2);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void f1(String r4, @Nullable Function2<Integer, String, Unit> r5) {
        com.yy.base.logger.m.l("FTPayPayService", "checkOrderState orderId: %s", new Object[]{r4});
        this.a.f1(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void fa(com.yy.hiyo.wallet.base.revenue.pay.c r2) {
        this.j.b(r2);
    }

    public com.yy.hiyo.wallet.base.revenue.pay.b h(@NonNull PayPlatform r2, Function1<com.yy.hiyo.wallet.base.revenue.pay.b, Unit> r3) {
        return this.a.c(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void hp(com.yy.hiyo.wallet.base.revenue.pay.a r2) {
        this.k.h(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r5) {
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.i) goto L6;
        com.yy.hiyo.wallet.pay.monitor.b.b();
        t0.b("com.google.android.gms");
        t0.b("com.android.vending");
        return;
    L6:
        if (r6 != com.yy.framework.core.e.j) goto L11;
        if (com.yy.appbase.account.b.n() <= 0) goto L27;
        this.c.k();
        NE();
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.wallet.pay.c(this));
        return;
    L27:
        return;
    L11:
        if (r6 != com.yy.framework.core.e.q) goto L16;
        if (com.yy.base.g.q == false) goto L29;
        com.yy.base.taskexecutor.u.r(new com.yy.hiyo.wallet.pay.d(this), 1000);
        return;
    L29:
        return;
    L16:
        if (r6 != com.yy.framework.core.e.r) goto L19;
        this.c.i();
        return;
    L19:
        if (r6 == com.yy.framework.core.e.p) goto L21;
        return;
    L21:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L23;
        return;
    L23:
        if (com.yy.base.g.q == false) goto L34;
        this.c.m();
        return;
    }

    public com.yy.hiyo.wallet.base.revenue.internal.c p() {
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void r1(String r4) {
        com.yy.base.logger.m.l("FTPayPayService", "retryUpdateState orderId: %s", new Object[]{r4});
        this.a.r1(r4);
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void sF(int r7, int r8, String r9, Map<String, Object> r10, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r11) {
        this.c.o(r7, r8, r9, r10, new c(this, r11));
    }

    @Override // com.yy.hiyo.wallet.base.m
    public boolean we() {
        return RechargeService.a.b();
    }

    @Override // com.yy.hiyo.wallet.base.m
    public void y3(long r2, com.yy.hiyo.wallet.base.pay.callback.a<OrderInfoRes> r4) {
        l().a(r2, r4);
    }
}
