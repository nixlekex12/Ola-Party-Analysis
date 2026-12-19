package com.yy.hiyo.core.register;

import com.yy.base.utils.d1;
import com.yy.hiyo.app.AppController;
import com.yy.hiyo.app.web.WebViewXController;
import com.yy.hiyo.app.web.grace.WebDispatchController;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.module.EnvSettingsWrapper;
import com.yy.hiyo.module.splash.SplashController;
import com.yy.hiyo.module.yyuri.p5;
import com.yy.hiyo.search.dfm.SearchAabLoadingController;

/* JADX INFO: loaded from: classes5.dex */
public class a0 implements com.yy.framework.core.r.a {
    private com.yy.framework.core.r a;
    private volatile boolean b;

    public a0(com.yy.framework.core.r r1) {
        this.a = r1;
    }

    private void a() {
        this.a.a0(new int[]{com.yy.appbase.a.Z}, new int[]{com.yy.framework.core.e.l}, SearchAabLoadingController.class, new r());
    }

    private void b() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.h, com.yy.hiyo.main.msg.a.g, com.yy.framework.core.d.APP_EXIT, com.yy.framework.core.d.MIC_NOTIFYCATION_SHOW, com.yy.hiyo.main.msg.a.i, com.yy.hiyo.main.msg.a.j, com.yy.hiyo.main.msg.a.k, com.yy.hiyo.main.msg.a.l, com.yy.hiyo.main.msg.a.m, com.yy.hiyo.main.msg.a.o, com.yy.hiyo.main.msg.a.p, com.yy.hiyo.main.msg.a.n}, new int[]{com.yy.framework.core.e.h, com.yy.framework.core.e.q}, AppController.class, new s());
    }

    private void c() {
        int[] r0 = {com.yy.framework.core.d.SHOW_CENTER_TOAST};
        this.a.a0(r0, new int[0], com.yy.appbase.ui.dialog.e.class, new j());
    }

    private void e() {
        this.a.a0(null, new int[]{com.yy.framework.core.e.l}, com.yy.hiyo.module.keepalive.a.class, new u());
    }

    private void f() {
        int[] r2 = {com.yy.framework.core.e.g, com.yy.framework.core.e.q, com.yy.framework.core.a0.w};
        this.a.a0(new int[0], r2, com.yy.hiyo.app.deeplink.f.class, new b());
    }

    private void g() {
        this.a.a0(null, new int[]{com.yy.framework.core.e.l}, com.yy.hiyo.module.socialmedia.b.class, new i());
    }

    private void h() {
        this.a.a0(new int[]{com.yy.framework.core.d.ADD_FLOAT_WINDOW, com.yy.framework.core.d.REMOVE_FLOAT_WINDOW}, null, com.yy.hiyo.module.floatwindow.a.class, new e());
    }

    private void i() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.B}, null, com.yy.hiyo.module.setting.followus.a.class, new d());
    }

    private void j() {
        this.a.a0(new int[]{com.yy.framework.core.d.MSG_GAME_SCREEN_SHOT_SHARE}, null, com.yy.hiyo.module.screenshot.a.class, new q());
    }

    private void k() {
        com.yy.hiyo.app.handleintent.b r1 = com.yy.hiyo.app.handleintent.b.a;
        this.a.a0(new int[]{r1.a(), r1.b(), com.yy.hiyo.module.handlefileIntent.f.a, com.yy.hiyo.module.handlefileIntent.f.b}, null, com.yy.hiyo.module.handlefileIntent.e.class, new k());
    }

    private void l() {
        this.a.a0(new int[]{com.yy.framework.core.d.MSG_ENTER_LOGIN, com.yy.framework.core.d.MSG_ENTER_CHANNEL, com.yy.framework.core.d.MSG_ENTER_RECHARGE}, new int[]{com.yy.framework.core.e.e | 1073741824}, com.yy.hiyo.module.preconnect.a.class, new v());
    }

    private void m() {
        this.a.a0(new int[]{com.yy.hiyo.channel.b.s}, null, com.yy.hiyo.channel.listentogether.a.class, new x());
    }

    private void n() {
        this.a.a0(new int[]{com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.a, com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.b, com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.e.c}, null, com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.d.class, new y());
    }

    private void o() {
        this.a.a0(new int[]{com.yy.framework.core.d.MSG_ENTER_NETWORK_DIAGNOSE}, new int[]{com.yy.framework.core.e.i}, com.yy.hiyo.module.networkdiagnose.e.class, new l());
    }

    private void q() {
        int[] r0 = {com.yy.hiyo.main.msg.a.w, com.yy.hiyo.main.msg.a.x};
        this.a.a0(r0, new int[0], com.yy.hiyo.module.setting.notification.a.class, new w());
    }

    private void r() {
        this.a.a0(new int[]{com.yy.framework.core.d.SHOW_PANEL_DIALOG, com.yy.framework.core.d.SHOW_PANEL_DIALOG_WEB_VIEW}, null, com.yy.appbase.paneldialog.b.class, new t());
    }

    private void s() {
        this.a.a0(new int[]{com.yy.appbase.a.E}, null, com.yy.hiyo.module.setting.privacy.b.class, new c());
    }

    private void t() {
        this.a.a0(new int[]{com.yy.framework.core.d.SHOW_WINDOW_SETTING, com.yy.hiyo.main.msg.a.C}, null, com.yy.hiyo.module.setting.main.b.class, new h());
    }

    private void u() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.a, com.yy.hiyo.main.msg.a.b, com.yy.hiyo.main.msg.a.c, com.yy.hiyo.main.msg.a.d, com.yy.hiyo.main.msg.a.f, com.yy.hiyo.main.msg.a.e}, new int[]{com.yy.framework.core.e.b, com.yy.framework.core.e.q, com.yy.framework.core.e.i}, SplashController.class, new a());
    }

    private void v() {
        this.a.a0(new int[]{com.yy.framework.core.d.OPEN_USER_GUIDE_PAGE, com.yy.framework.core.d.CLOSE_USER_GUIDE_PAGE}, null, com.yy.hiyo.module.guide.f.class, new z());
    }

    private void w() {
        this.a.a0(new int[]{com.yy.hiyo.game.a.C1819a.a, com.yy.hiyo.game.a.C1819a.b}, new int[]{GameNotificationDef.GAME_MODLE_INIT, GameNotificationDef.MATCH_MODLE_INIT}, com.yy.hiyo.module.hagoactivity.b.class, new g());
    }

    private void x() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.O}, new int[0], com.yy.hiyo.app.web.preload.b.class, new m());
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.P}, new int[0], WebDispatchController.class, new n());
        this.a.a0(new int[]{com.yy.framework.core.d.MSG_WEB_WEBVIEWX_INIT}, new int[0], WebViewXController.class, new o());
    }

    private void y() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.E, com.yy.hiyo.main.msg.a.F, com.yy.hiyo.main.msg.a.L, com.yy.hiyo.main.msg.a.M, com.yy.hiyo.main.msg.a.H, com.yy.hiyo.main.msg.a.f989J, com.yy.hiyo.main.msg.a.I, com.yy.hiyo.main.msg.a.G, com.yy.hiyo.main.msg.a.K, com.yy.hiyo.main.msg.a.N}, new int[]{com.yy.framework.core.e.r | 1073741824, com.yy.framework.core.e.q, com.yy.framework.core.e.j, com.yy.framework.core.e.e | 1073741824, com.yy.framework.core.e.l}, com.yy.hiyo.app.web.j.class, new f());
    }

    private void z() {
        this.a.a0(new int[]{com.yy.hiyo.main.msg.a.Q, com.yy.hiyo.main.msg.a.S, com.yy.hiyo.main.msg.a.R, com.yy.framework.core.d.MSG_GET_GAME_INVITE_LINK, com.yy.hiyo.mixmodule.base.b.e}, new int[]{com.yy.framework.core.e.r, com.yy.framework.core.a0.w, com.yy.framework.core.a0.z, com.yy.framework.core.e.q, com.yy.framework.core.a0.N, com.yy.framework.core.a0.O}, p5.class, new p());
    }

    public void d() {
        b();
        y();
        x();
        z();
        l();
        if (com.yy.base.env.l.F() == false) goto L5;
    L11:
        EnvSettingsWrapper.INSTANCE.registerEnvSettingController(this.a);
    L13:
        if (com.yy.base.g.f == false) goto L15;
        n();
    L15:
        u();
        f();
        StartUpBridgeHelper.a.b().onRegisterCoreControllers(this.a);
        if (d1.g("delay_register_non_core_controllers", true) == true) goto L19;
        p();
        return;
    L19:
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L11;
        if (com.yy.base.env.m.e == true) goto L11;
        if (com.yy.base.utils.g.d() == false) goto L13;
        goto L11
    }

    @Override // com.yy.framework.core.r.a
    public void onMsgHanderNotFind(int r3) {
        p();
        com.yy.framework.core.v.r().j(com.yy.framework.core.d.ON_MSG_HANDLER_NOT_FIND, r3);
    }

    public void p() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.b = true;
        q();
        t();
        s();
        j();
        w();
        i();
        h();
        v();
        r();
        k();
        g();
        m();
        if (com.yy.base.g.f == false) goto L8;
    L11:
        EnvSettingsWrapper r0 = EnvSettingsWrapper.INSTANCE;
        r0.registerScanController(this.a);
        r0.registerDebugRoutingController(this.a);
        r0.registerDebugSvgaController(this.a);
    L13:
        if (d1.g("dark_mode_report_switch", false) == false) goto L15;
        e();
    L15:
        o();
        c();
        a();
        return;
    L8:
        if (com.yy.base.env.m.e == true) goto L11;
        if (com.yy.base.utils.g.d() == false) goto L13;
        goto L11
    }
}
