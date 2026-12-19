package com.yy.hiyo.mixmodule;

import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.r;
import com.yy.appbase.ui.widget.EntranceView;
import com.yy.hiyo.mixmodule.degraded.SceneDegradedService;
import com.yy.hiyo.mixmodule.fdwatch.FdWatchController;
import com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager;
import com.yy.hiyo.mixmodule.feedback.FeedbackService;
import com.yy.hiyo.mixmodule.log.LogOptimizer;
import com.yy.hiyo.mixmodule.statusbar.StatusBarBridgeController;

/* JADX INFO: loaded from: classes8.dex */
public class z extends com.yy.appbase.core.a {
    private h0 a;
    private final LogOptimizer b;

    class a implements EntranceView.a.InterfaceC0778a {
        a() {
        }

        @Override // com.yy.appbase.ui.widget.EntranceView.a.InterfaceC0778a
        public void a(int r3) {
            com.yy.hiyo.bbs.base.a.a.w(r3, "");
        }
    }

    public z() {
        this.a = new h0();
        this.b = new LogOptimizer();
    }

    private void A() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.framework.core.e.k}, FdWatchController.class, new x());
    }

    private void B() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.mixmodule.base.b.i, com.yy.hiyo.mixmodule.base.b.j, com.yy.framework.core.d.MSG_FEED_BACK_AUTO_REPORT_LOG, com.yy.framework.core.d.MSG_FEED_BACK, com.yy.framework.core.d.APPEAL_EVENT, com.yy.framework.core.d.REPORT_FEEDBACK, com.yy.hiyo.mixmodule.base.b.k}, null, com.yy.hiyo.mixmodule.feedback.g.class, new f());
    }

    private void C() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.mixmodule.base.b.g, com.yy.hiyo.mixmodule.base.b.h}, null, com.yy.hiyo.mixmodule.feedback.q.class, new k());
    }

    private void D() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.appbase.notify.a.n}, com.yy.hiyo.mixmodule.toast.b.class, new h());
    }

    private void E() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.appbase.notify.a.l, com.yy.appbase.notify.a.m}, com.yy.hiyo.mixmodule.toast.e.class, new j());
    }

    private void F() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.GLOBAL_LAYOUT_TOAST}, null, com.yy.hiyo.mixmodule.toast.c.class, new c());
    }

    private void G() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.appbase.notify.a.o}, com.yy.hiyo.mixmodule.toast.d.class, new g());
    }

    private void H() {
        int[] r0 = {com.yy.hiyo.mixmodule.base.b.n, com.yy.hiyo.mixmodule.base.b.o};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.mixmodule.network.b.class, new v());
    }

    private void I() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.P}, null, com.yy.hiyo.mixmodule.push.a.class, new b());
    }

    private void J() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SEND_SHORTCUT_TO_DESKTOP, com.yy.framework.core.d.MSG_REMOVE_SHORTCUT_FROM_DESKTOP, com.yy.framework.core.d.MSG_CHECK_SHORTCUT_EXIST}, null, com.yy.hiyo.mixmodule.shortcut.d.class, new e());
    }

    private void K() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_INIT_STATUS_BAR_BRIDGE}, new int[]{com.yy.framework.core.e.h}, StatusBarBridgeController.class, new o());
    }

    private void L() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.appbase.notify.a.v, com.yy.appbase.notify.a.w}, com.yy.hiyo.mixmodule.websocket.a.class, new p());
    }

    public static /* synthetic */ com.yy.appbase.service.y g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return n(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.mixmodule.base.minilist.b h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return s(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.z i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return o(r0, r1);
    }

    public static /* synthetic */ r j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return q(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.degrade.a k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return r(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.audioplay.g l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return p(r0, r1);
    }

    public static void m() {
        EntranceView.setStatListener(new a());
    }

    private static /* synthetic */ com.yy.appbase.service.y n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.mixmodule.oss.i();
    }

    private static /* synthetic */ com.yy.appbase.service.z o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.mixmodule.oss.preuploadmanager.e();
    }

    private static /* synthetic */ com.yy.appbase.service.audioplay.g p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.appbase.service.audioplay.e();
    }

    private static /* synthetic */ r q(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new FeedbackService();
    }

    private static /* synthetic */ com.yy.appbase.degrade.a r(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new SceneDegradedService();
    }

    private static /* synthetic */ com.yy.hiyo.mixmodule.base.minilist.b s(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.mixmodule.minilist.d(r0);
    }

    private void t() {
        int[] r0 = {com.yy.hiyo.mixmodule.base.b.l, com.yy.hiyo.mixmodule.base.b.m};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.mixmodule.aboutus.a.class, new u());
    }

    private void u() {
        int[] r2 = {com.yy.framework.core.e.i, com.yy.framework.core.e.e | 1073741824, com.yy.framework.core.e.d | 1073741824, com.yy.framework.core.a0.L | 1073741824};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[0], r2, com.yy.hiyo.mixmodule.statusbar.a.class, new y());
    }

    private void v() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{a0.A}, null, com.yy.hiyo.mixmodule.auto.a.class, new d());
    }

    private void w() {
        int r0 = com.yy.framework.core.e.b;
    }

    private void x() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_WINDOW_CDN_TEST}, null, com.yy.hiyo.mixmodule.cdntest.a.class, new n());
    }

    private void y() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.k}, null, com.yy.hiyo.mixmodule.country.a.class, new i());
    }

    private void z() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.mixmodule.base.b.p, com.yy.hiyo.mixmodule.base.b.q, com.yy.hiyo.mixmodule.base.b.r}, null, com.yy.hiyo.mixmodule.discover.b.class, new m());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        ServiceManagerProxy.d().a(com.yy.appbase.service.y.class, new l());
        ServiceManagerProxy.d().a(com.yy.appbase.service.z.class, new q());
        ServiceManagerProxy.d().a(com.yy.appbase.service.audioplay.g.class, new s());
        ServiceManagerProxy.d().a(r.class, new t());
        if (com.yy.base.g.f == false) goto L5;
        w();
    L5:
        K();
        E();
        D();
        F();
        G();
        C();
        B();
        z();
        y();
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.MSG_INIT_STATUS_BAR_BRIDGE);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        if (com.yy.base.g.f == false) goto L7;
        L();
    L5:
        v();
    L9:
        this.a.n();
        this.b.g();
        ServiceManagerProxy.d().a(com.yy.appbase.degrade.a.class, new com.yy.hiyo.mixmodule.a());
        return;
    L7:
        if (com.yy.hiyo.mixmodule.auto.a.tO() == false) goto L9;
        goto L9
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        if (com.yy.base.g.f == false) goto L5;
        x();
    L5:
        ServiceManagerProxy.d().a(com.yy.hiyo.mixmodule.base.minilist.b.class, new w());
        J();
        this.a.e();
        if (com.yy.base.env.l.K() == false) goto L8;
    L10:
        FeedbackProxyManager.d().c();
        return;
    L8:
        if (com.yy.appbase.account.b.n() <= 0) goto L10;
        com.yy.appbase.push.l.o();
        goto L10
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        u();
        I();
        CEventReportService.a.m(true);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        t();
        H();
        this.a.g();
        if (com.yy.base.env.l.K() == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L9;
        com.yy.appbase.push.l.o();
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        com.yy.hiyo.mixmodule.fdwatch.a.e();
        if (com.yy.base.g.f == false) goto L6;
        com.yy.framework.core.v.r().a(a0.A);
        A();
    L8:
        this.a.i();
        com.yy.hiyo.mixmodule.windowconfig.b.a.b();
        return;
    L6:
        if (com.yy.hiyo.mixmodule.auto.a.tO() == false) goto L8;
        com.yy.framework.core.v.r().a(a0.A);
        goto L8
    }
}
