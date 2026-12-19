package com.yy.hiyo.wallet;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.ad.appopen.AppOpenAdService;
import com.yy.hiyo.wallet.ai.AiCimService;
import com.yy.hiyo.wallet.floatplay.FloatPlayService;
import com.yy.hiyo.wallet.gold.GameGoldService;
import com.yy.hiyo.wallet.moneyreport.MoneyReportService;
import com.yy.hiyo.wallet.notify.RevenueComNotifyService;
import com.yy.hiyo.wallet.prop.common.pannel.expiration.ChangeFaceService;
import com.yy.hiyo.wallet.revenuead.AdRevenueService;
import net.ihago.money.api.rechargepage.RechargeScene;

/* JADX INFO: loaded from: classes9.dex */
public class c0 extends com.yy.appbase.core.a {
    public c0() {
    }

    private static /* synthetic */ void A() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class);
        return;
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.k B(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.prop.service.b();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.m C(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.pay.f();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.s D(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new RevenueComNotifyService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.floatplay.c E(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new FloatPlayService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.gold.c F(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new GameGoldService();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.revenue.moneyreport.a G(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new MoneyReportService();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.expiration.a H(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ChangeFaceService();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.revenue.ad.c I(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new AdRevenueService();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.l J(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return com.yy.hiyo.wallet.paylevel.h.a;
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.e K(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.activity.c();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.t L(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.vid.d();
    }

    private static /* synthetic */ void M() {
        ((com.yy.hiyo.wallet.base.l) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.l.class)).Kw(RechargeScene.RechargeSceneStarted);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.q N(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.redpacket.room.a();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.j O(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.coupon.consume.b();
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.ai.a P(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new AiCimService();
    }

    private void Q() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.Y}, null, com.yy.hiyo.wallet.ai.ui.g.class, new b());
    }

    private void R() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.o}, null, com.yy.hiyo.wallet.coupon.ui.a.class, new x());
    }

    private void S() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.p}, null, com.yy.hiyo.wallet.coupon.ui.popupwindow.d.class, new h());
    }

    private void T() {
        int[] r1 = {com.yy.framework.core.e.k};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.wallet.base.w.a}, r1, com.yy.hiyo.wallet.moneyfloating.f.class, new s());
    }

    private void U() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.f, com.yy.appbase.a.g}, null, com.yy.hiyo.wallet.module.recharge.j.class, new i());
    }

    private void V() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.a, com.yy.appbase.a.e}, null, com.yy.hiyo.wallet.module.recharge.dialog.j.class, new j());
    }

    private void W() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.c, com.yy.appbase.a.d}, null, com.yy.hiyo.wallet.module.recharge.panel.c.class, new m());
    }

    private void X() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.wallet.base.w.d}, null, com.yy.hiyo.wallet.pay.v.class, new t());
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.e g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return K(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.l h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return J(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.revenue.moneyreport.a i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return G(r0, r1);
    }

    public static /* synthetic */ void j() {
        A();
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.t k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return L(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.h l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return y(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.q m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return N(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.k n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return B(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.m o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.s p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return D(r0, r1);
    }

    public static /* synthetic */ void q() {
        M();
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.gold.c r(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return F(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.revenue.ad.c s(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return I(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.expiration.a t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return H(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.i u(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return z(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.ai.a v(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return P(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.floatplay.c w(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return E(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.j x(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return O(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.h y(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.ad.e(r0);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.i z(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new AppOpenAdService();
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.h.class, new p());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.i.class, new q());
        ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.i.class);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.k.class, new y());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.m.class, new z());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.s.class, new a0());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.floatplay.c.class, new b0());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.gold.c.class, new c());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class, new d());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.expiration.a.class, new e());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.revenue.ad.c.class, new f());
        ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.s.class);
        com.yy.base.taskexecutor.u.X(new g(), 500);
        X();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        U();
        W();
        V();
        ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.h.class);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class)).i7().g();
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.l.class, new k());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.e.class, new l());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.t.class, new n());
        com.yy.base.taskexecutor.u.X(new o(), 4000);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        R();
        S();
        Q();
        a.a();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.q.class, new u());
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.j.class, new v());
        T();
        ServiceManagerProxy.d().a(com.yy.hiyo.wallet.base.ai.a.class, new w());
    }
}
