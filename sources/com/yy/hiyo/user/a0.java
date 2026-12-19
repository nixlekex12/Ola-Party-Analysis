package com.yy.hiyo.user;

import com.yy.appbase.kvo.moduledata.UserInfoModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.user.interest.InterestLabelService;
import com.yy.hiyo.user.interest.ui.GamePreferSettingController;
import com.yy.hiyo.user.profile.sevice.ProfileService;
import com.yy.hiyo.user.profile.t1;
import com.yy.hiyo.user.profile.userlevel.LevelUpgradeNotifyService;
import com.yy.hiyo.user.profile.x2;

/* JADX INFO: loaded from: classes9.dex */
public class a0 extends com.yy.appbase.core.a {
    private boolean a;

    class a implements Runnable {
        final /* synthetic */ a0 a;

        a(a0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.r(this.a);
        }
    }

    public a0() {
    }

    private static /* synthetic */ com.yy.appbase.kvomodule.module.c A() {
        return new x2(new UserInfoModuleData());
    }

    private static /* synthetic */ com.yy.hiyo.user.base.service.c B(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.profile.userlevel.e(r0);
    }

    private static /* synthetic */ LevelUpgradeNotifyService C(com.yy.framework.core.m r0, c0 r1) {
        return new LevelUpgradeNotifyService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.user.profile.bbs.c D(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.profile.bbs.b(r0);
    }

    private static /* synthetic */ com.yy.hiyo.user.base.photo.c E(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.profile.soloshow.o();
    }

    private void F() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.f, com.yy.hiyo.user.base.e.g, com.yy.framework.core.d.OPEN_WINDOW_EDIT_PROFILE_WHIE_OPEN_DIALOG, com.yy.hiyo.user.base.e.h}, new int[]{com.yy.framework.core.a0.B}, com.yy.hiyo.user.profile.edit.b.class, new e());
    }

    private void G() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.f996J}, null, GamePreferSettingController.class, new k());
    }

    private void H() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHOW_HONOR_GET}, null, com.yy.hiyo.user.honor.b.class, new p());
    }

    private void I() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.t, com.yy.hiyo.user.base.e.u, com.yy.hiyo.user.base.e.w, com.yy.hiyo.user.base.e.v}, null, com.yy.hiyo.user.profile.instagram.b.class, new x());
    }

    private void J() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.C}, new int[]{com.yy.framework.core.a0.C}, com.yy.hiyo.user.profile.label.d.class, new n());
    }

    private void K() {
        ServiceManagerProxy.d().a(com.yy.hiyo.user.base.service.c.class, new f());
        ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.c.class);
    }

    private void L() {
        ServiceManagerProxy.d().a(LevelUpgradeNotifyService.class, new h());
        ServiceManagerProxy.getService(LevelUpgradeNotifyService.class);
    }

    private void M() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.D}, null, com.yy.hiyo.user.profile.medal.a.class, new i());
    }

    private void N() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.z, com.yy.hiyo.user.base.e.A, com.yy.hiyo.user.base.e.B, com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW}, new int[]{com.yy.framework.core.a0.B, com.yy.framework.core.e.s, com.yy.framework.core.e.i, GameNotificationDef.GAME_MODLE_INIT, com.yy.framework.core.a0.R}, com.yy.hiyo.user.profile.o.class, new q());
    }

    private void O() {
        ServiceManagerProxy.c().a(com.yy.hiyo.user.profile.bbs.c.class, new g());
    }

    private void P() {
        int[] r0 = {com.yy.hiyo.user.base.e.K};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], t1.class, new o());
    }

    private void Q() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.i, com.yy.hiyo.user.base.e.j}, null, com.yy.hiyo.user.profile.channel.e.class, new w());
    }

    private void R() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.r, com.yy.hiyo.user.base.e.s}, null, com.yy.hiyo.user.profile.instagramphotos.d.class, new b());
    }

    private void S() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.p, com.yy.hiyo.user.base.e.q, com.yy.hiyo.user.base.e.x, com.yy.hiyo.user.base.e.y}, null, com.yy.hiyo.user.profile.leaderboard.c.class, new m());
    }

    private void T() {
        ServiceManagerProxy.d().a(com.yy.hiyo.user.base.photo.c.class, new j());
    }

    private void U() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.user.base.e.k, com.yy.hiyo.user.base.e.l, com.yy.hiyo.user.base.e.m, com.yy.hiyo.user.base.e.n, com.yy.hiyo.user.base.e.o, com.yy.framework.core.d.CLOSE_WINDOW_TEXT_EDIT, com.yy.appbase.a.d.o, com.yy.appbase.a.d.p, com.yy.appbase.a.d.v0}, null, com.yy.hiyo.user.profile.textedit.b.class, new z());
    }

    private void V() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_WINDOW_USER_LEVEL}, null, com.yy.hiyo.user.profile.userlevel.d.class, new l());
    }

    public static /* synthetic */ com.yy.hiyo.user.base.a g(com.yy.framework.core.m r0, c0 r1) {
        return y(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.base.service.a h(com.yy.framework.core.m r0, c0 r1) {
        return v(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.interest.a i(com.yy.framework.core.m r0, c0 r1) {
        return u(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.t j(com.yy.framework.core.m r0, c0 r1) {
        return w(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.base.photo.c k(com.yy.framework.core.m r0, c0 r1) {
        return E(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.kvomodule.module.c l() {
        return A();
    }

    public static /* synthetic */ LevelUpgradeNotifyService m(com.yy.framework.core.m r0, c0 r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.v n(com.yy.framework.core.m r0, c0 r1) {
        return x(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.base.service.c o(com.yy.framework.core.m r0, c0 r1) {
        return B(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.base.freeze.a p(com.yy.framework.core.m r0, c0 r1) {
        return z(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.user.profile.bbs.c q(com.yy.framework.core.m r0, c0 r1) {
        return D(r0, r1);
    }

    static /* synthetic */ void r(a0 r0) {
        r0.t();
    }

    private void s() {
        if (this.a == false) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        t();
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new a(this));
    }

    private void t() {
        if (this.a == false) goto L5;
        return;
    L5:
        this.a = true;
        com.yy.appbase.kvomodule.e.p(com.yy.appbase.kvomodule.module.c.class, new v());
    }

    private static /* synthetic */ com.yy.hiyo.user.interest.a u(com.yy.framework.core.m r0, c0 r1) {
        return new InterestLabelService();
    }

    private static /* synthetic */ com.yy.hiyo.user.base.service.a v(com.yy.framework.core.m r0, c0 r1) {
        return new ProfileService();
    }

    private static /* synthetic */ com.yy.appbase.service.t w(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.honor.d(r0);
    }

    private static /* synthetic */ com.yy.appbase.service.v x(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.profile.like.a(r0);
    }

    private static /* synthetic */ com.yy.hiyo.user.base.a y(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.profile.label.c(r0);
    }

    private static /* synthetic */ com.yy.hiyo.user.base.freeze.a z(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.user.freeze.a();
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        s();
        ServiceManagerProxy.d().a(com.yy.hiyo.user.interest.a.class, new c());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        ServiceManagerProxy.d().a(com.yy.hiyo.user.base.service.a.class, new d());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        F();
        U();
        Q();
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L6;
        ((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).bg(com.yy.appbase.account.b.n());
        return;
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        N();
        J();
        O();
        ServiceManagerProxy.d().a(com.yy.appbase.service.t.class, new s());
        ServiceManagerProxy.d().a(com.yy.appbase.service.v.class, new t());
        ServiceManagerProxy.d().a(com.yy.hiyo.user.base.a.class, new u());
        M();
        V();
        G();
        P();
        T();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        I();
        R();
        S();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        H();
        L();
        K();
        ServiceManagerProxy.d().a(com.yy.hiyo.user.base.freeze.a.class, new y());
    }

    @Override // com.yy.appbase.core.a, com.yy.appbase.core.d, com.yy.appbase.core.e, com.yy.appbase.core.b, com.yy.appbase.core.c
    public void handleTimeEvent(int r2) {
        super.handleTimeEvent(r2);
        if (r2 != com.yy.appbase.core.a.ENSURE_KVO_MODULE) goto L6;
        s();
        return;
    }
}
