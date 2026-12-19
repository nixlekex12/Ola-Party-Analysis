package com.yy.hiyo.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.hgrouter.HgRouter;
import com.yy.appbase.deeplink.DeepLinkService;
import com.yy.appbase.deeplink.DeeplinkSource;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.push.NotificationManager;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.app.handleintent.HandleIntent;
import com.yy.hiyo.game.base.ITeamMatchWindow;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.login.t0;
import com.yy.hiyo.module.yyuri.l5;
import com.yy.webservice.webwindow.IWebUi;

/* JADX INFO: loaded from: classes5.dex */
public class AppController extends com.yy.framework.core.k implements com.yy.hiyo.home.base.startup.j.b {
    private FragmentActivity a;
    private com.yy.hiyo.login.base.f b;
    private com.yy.hiyo.app.push.t c;
    private com.yy.hiyo.home.base.startup.j d;
    private com.yy.hiyo.module.performancemonitor.perfcollect.c f;
    private final com.yy.hiyo.app.perf.b g;
    private Intent h;
    private boolean i;
    private boolean j;
    private volatile boolean k;

    @Keep
    private com.yy.hiyo.app.wrapper.f mCommonModuleBridger;

    @Keep
    private com.yy.hiyo.app.serverwrapper.b mWsServiceWrapper;

    class a implements com.yy.hiyo.login.base.h {
        final /* synthetic */ AppController a;

        a(AppController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.h
        public void a() {
            AppController.EO(this.a);
        }

        @Override // com.yy.hiyo.login.base.h
        public void b() {
        }

        @Override // com.yy.hiyo.login.base.h
        public void c() {
            StartUpBridgeHelper.a.b().onRequestHomepageData();
        }

        @Override // com.yy.hiyo.login.base.h
        public /* synthetic */ void f2() {
            com.yy.hiyo.login.base.g.a(this);
        }
    }

    class b implements com.yy.hiyo.login.base.a {
        final /* synthetic */ com.yy.hiyo.login.base.h a;
        final /* synthetic */ AppController b;

        b(AppController r1, com.yy.hiyo.login.base.h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.login.base.a
        public void a() {
            AppController.FO(this.b).Q6(0, false, null);
        }

        @Override // com.yy.hiyo.login.base.a
        public void b() {
            this.a.a();
        }

        @Override // com.yy.hiyo.login.base.a
        public void c() {
            AppController.FO(this.b).Q6(0, false, this.a);
        }

        @Override // com.yy.hiyo.login.base.a
        public void d() {
        }

        @Override // com.yy.hiyo.login.base.a
        public void e() {
            AppController.FO(this.b).Q6(0, false, null);
        }
    }

    class c implements com.yy.hiyo.app.serverwrapper.b.n {
        final /* synthetic */ AppController a;

        c(AppController r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.app.serverwrapper.b.n
        public com.yy.framework.core.ui.dialog.frame.h a() {
            return AppController.GO(this.a);
        }

        @Override // com.yy.hiyo.app.serverwrapper.b.n
        public Activity getActivity() {
            return AppController.IO(this.a);
        }

        @Override // com.yy.hiyo.app.serverwrapper.b.n
        public com.yy.appbase.service.c0 getServiceManager() {
            return AppController.HO(this.a);
        }
    }

    public AppController(com.yy.framework.core.m r1) {
        super(r1);
        this.g = new com.yy.hiyo.app.perf.b();
        this.i = false;
        this.j = false;
        this.k = false;
        RO();
    }

    public static /* synthetic */ void AO(AppController r0, long r1) {
        r0.aP(r1);
    }

    public static /* synthetic */ void BO(AppController r0) {
        r0.bP();
    }

    public static /* synthetic */ void CO(AppController r0, Runnable r1) {
        r0.YO(r1);
    }

    public static /* synthetic */ void DO(AppController r0) {
        r0.NO();
    }

    static /* synthetic */ void EO(AppController r0) {
        r0.cP();
    }

    static /* synthetic */ com.yy.hiyo.login.base.f FO(AppController r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.frame.h GO(AppController r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ com.yy.appbase.service.c0 HO(AppController r0) {
        return r0.mServiceManager;
    }

    static /* synthetic */ FragmentActivity IO(AppController r0) {
        return r0.a;
    }

    private void JO() {
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.v);
    }

    private void KO(boolean r1) {
        if (r1 == false) goto L4;
        com.yy.hiyo.restart.a.b(this.a);
        return;
    L4:
        this.a.finish();
    }

    private void LO(Intent r6) {
        com.yy.appbase.service.userguide.a r0 = (com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class);
        if (r0 == null) goto L5;
        r0.T6(r6);
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        lP(r6);
        com.yy.base.logger.m.d("AppController", "handleIntent type: " + com.yy.base.env.l.R, new Object[0]);
        if (com.yy.base.env.a.b(r6.getScheme()) == false) goto L21;
        final Uri r7 = r6.getData();
        if (r7 == null) goto L36;
        com.yy.base.logger.m.l("AppController", "handle uri:" + r7, new Object[0]);
        if (r7.getBooleanQueryParameter("ignoreGaming", false) == true) goto L16;
        if (TO() == false) goto L16;
        return;
    L16:
        if (((com.yy.appbase.service.i0) getServiceManager().U(com.yy.appbase.service.i0.class)).FI(r7) == (-1)) goto L18;
        com.yy.appbase.useractionstat.b.y(r7.toString());
    L18:
        com.yy.base.taskexecutor.u.q(new l(r7));
        return;
    L36:
        return;
    L21:
        if (TO() == false) goto L24;
        return;
    L24:
        if (r6.hasExtra("notification_intent_back_to_channel") == false) goto L29;
        if (r6.getBooleanExtra("notification_intent_back_to_channel", false) == false) goto L29;
        sendMessage(com.yy.appbase.a.d.a);
    L32:
        if (com.yy.appbase.account.b.n() > 0) goto L34;
        return;
    L34:
        MO(r6);
        HandleIntent.a.g(r6);
        return;
    L29:
        if (r6.getBooleanExtra("intent_back_to_feedback", false) == false) goto L32;
        int r1 = r6.getIntExtra("intent_key_feedback_type", -1);
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.mixmodule.base.b.i;
        r2.arg1 = r1;
        r2.arg2 = 13;
        r2.getData().putString("feedback_perf_path", r6.getStringExtra("intent_key_feedback_perf_path"));
        sendMessage(r2);
        goto L32
    }

    private void MO(Intent r9) {
        if (r9.hasExtra("payload") == false) goto L16;
        String r3 = r9.getStringExtra("payload");
        if (r9.hasExtra("msgid") == false) goto L7;
        String r0 = r9.getStringExtra("msgid");
    L8:
        String r4 = r0;
        if ((getCurrentWindow() instanceof ITeamMatchWindow) == false) goto L12;
        return;
    L12:
        if (this.c != null) goto L14;
        this.c = new com.yy.hiyo.app.push.t(this.mEnvironment);
    L14:
        com.yy.appbase.useractionstat.b.x(r3);
        boolean r5 = r9.getBooleanExtra("is_fcm_type", true);
        boolean r6 = r9.getBooleanExtra("is_push_sdk_style", false);
        boolean r7 = r9.getBooleanExtra("offline_msg", false);
        this.c.QO(r3, r4, r5, r6, r7);
        return;
    L7:
        r0 = "";
        goto L8
    }

    private void NO() {
        com.yy.base.g.r = true;
        HgRouter.n("hgroute_app_startup_delay_5s", false);
        com.yy.base.logger.m.k();
        com.yy.hiyo.crashprotect.a.e();
        this.d.g();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.k));
        com.yy.base.logger.perf.a.b("StarupPerfActionLog", "End!", new Object[0]);
        v.a();
    }

    private void OO() {
        com.yy.base.g.p = true;
        HgRouter.n("hgroute_app_startup_delay_1s", false);
        this.d.h();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.i));
        com.yy.appbase.thirdreport.h.a.d();
        if (com.yy.base.utils.g.e() == true) goto L6;
        this.f.MO();
        return;
    }

    private void PO() {
        com.yy.base.g.s = true;
        HgRouter.n("hgroute_app_startup_delay_10s", false);
        this.d.i();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.l));
    }

    private void QO() {
        com.yy.base.g.q = true;
        HgRouter.n("hgroute_app_startup_delay_3s", false);
        this.d.j();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.j));
        this.g.r();
    }

    private void RO() {
        this.mWsServiceWrapper = new com.yy.hiyo.app.serverwrapper.b(new c(this));
    }

    private boolean SO(Intent r4) {
        if (p1.k(r4.getAction(), "yylitepushinfo") == false) goto L7;
        Object r0 = com.yy.framework.core.v.r().m(com.yy.appbase.growth.l.a, r4);
        if ((r0 instanceof Boolean) == false) goto L7;
        boolean r1 = ((Boolean) r0).booleanValue();
    L8:
        if (r1 == false) goto L11;
        MO(r4);
        return true;
    L11:
        return false;
    L7:
        r1 = false;
        goto L8
    }

    private boolean TO() {
        if (getCurrentWindow() == null) goto L10;
        int r0 = getCurrentWindow().getWindowType();
        if (r0 != 101) goto L7;
    L8:
        return true;
    L7:
        if (r0 == 103) goto L8;
        return false;
    L10:
        return false;
    }

    private void UO() {
        com.yy.base.logger.m.l("AppController", "killProcess()", new Object[0]);
        if (d1.g("key_system_exit", false) == false) goto L6;
        com.yy.base.logger.m.l("AppController", "killProcess() System.exit(0)", new Object[0]);     // Catch: Throwable -> L8
        System.exit(0);     // Catch: Throwable -> L8
    L6:
        Process.killProcess(Process.myPid());
    }

    private static /* synthetic */ void VO(Uri r3) {
        com.yy.appbase.deeplink.f.d(r3, new DeepLinkBundle(DeeplinkSource.APP_INTENT, r3, ""));
    }

    private /* synthetic */ void WO() {
        if (com.yy.appbase.account.b.r() == true) goto L6;
        this.b.XJ();
        return;
    }

    private /* synthetic */ void XO() {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.o();
    L5:
        com.yy.base.g.o = true;
        this.d.f();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.h));
        if (com.yy.base.g.f == false) goto L9;
        com.yy.base.logger.m.o();
        return;
    }

    private /* synthetic */ void YO(Runnable r1) {
        mP(r1);
    }

    private /* synthetic */ void ZO() {
        com.yy.hiyo.login.stat.b.v();
        eP();
    }

    private /* synthetic */ void aP(long r7) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("AppController", "showSplash, ensure window and show splash, %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r7)});
    L5:
        JO();
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.a);
        this.d.p();
        if (com.yy.base.utils.g.e() == false) goto L9;
        com.yy.base.logger.m.l("AppController", "showSplash, after ensure window and show splash, %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r7)});
        return;
    }

    private /* synthetic */ void bP() {
        if (com.yy.base.utils.g.e() == false) goto L5;
        final long r0 = System.currentTimeMillis();
    L6:
        boolean r2 = ((Boolean) com.yy.framework.core.v.r().m(com.yy.hiyo.main.msg.a.c, Boolean.FALSE)).booleanValue();
        if (com.yy.base.utils.g.e() == false) goto L9;
        com.yy.base.logger.m.l("AppController", "showSplash shouldShowSplash: %b, %d ms", new Object[]{Boolean.valueOf(r2), Long.valueOf(System.currentTimeMillis() - r0)});
    L9:
        if (r2 == false) goto L15;
        Runnable r3 = new g(this, r0);
        if (com.yy.base.taskexecutor.u.O() == false) goto L13;
        r3.run();
    L18:
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L22;
        r1.d(com.yy.appbase.service.userguide.a.class, new h());
        return;
    L22:
        return;
    L13:
        com.yy.base.taskexecutor.u.W(r3);
        goto L18
    L15:
        if (com.yy.base.utils.g.e() == false) goto L17;
        com.yy.base.logger.m.l("AppController", "showSplash, no splash, postIdle %d ms", new Object[]{Long.valueOf(System.currentTimeMillis() - r0)});
    L17:
        this.d.p();
        goto L18
    L5:
        r0 = -1;
        goto L6
    }

    private void cP() {
        com.yy.base.logger.m.l("AppController", "login window finish", new Object[0]);
        pP();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.w));
    }

    private boolean dP() {
        return d1.g("starupidlequeue", true);
    }

    private void eP() {
        if (this.i == false) goto L6;
        return;
    L6:
        if (this.k == true) goto L11;
        this.k = true;
        if (com.yy.base.g.f == false) goto L10;
        System.currentTimeMillis();
    L10:
        com.yy.appbase.useractionstat.b.C();
        com.yy.appbase.kvomodule.e.m();
        x.e();
        LO(this.h);
        com.yy.base.taskexecutor.u.X(new o(this), 600);
        nP(new p(this), 1500);
        nP(new q(this), 3000);
        nP(new r(this), 5000);
        nP(new f(this), 10000);
    L11:
        HgRouter.n("hgroute_app_startup", false);
    }

    private com.yy.hiyo.home.base.startup.n kP(Intent r4) {
        com.yy.hiyo.home.base.startup.n r0 = new com.yy.hiyo.home.base.startup.n();
        if (r4 != null) goto L6;
        return r0;
    L6:
        if (p1.m(r4.getAction(), "yylitepushinfo") == false) goto L10;
        r0.c(2);
    L8:
        r0.d(2);
        r0.b(r4.getExtras());
    L14:
        return r0;
    L10:
        if (com.yy.base.env.a.b(r4.getScheme()) == false) goto L14;
        if (r4.getData() == null) goto L14;
        r0.c(3);
        goto L8
    }

    private void lP(Intent r2) {
        com.yy.base.env.l.R = 1;
        if (r2.hasExtra("payload") == false) goto L7;
        int r3 = 2;
    L5:
        com.yy.base.env.l.R = r3;
        return;
    L7:
        if (com.yy.base.env.a.b(r2.getScheme()) == false) goto L10;
        r3 = 3;
        goto L5
    }

    private void mP(Runnable r2) {
        if (dP() == false) goto L5;
        com.yy.base.taskexecutor.u.U(r2);
        return;
    L5:
        r2.run();
    }

    private void nP(final Runnable r4, long r5) {
        if (r5 <= 0) goto L5;
        com.yy.base.taskexecutor.u.X(new i(this, r4), r5);
        return;
    L5:
        mP(r4);
    }

    private void oP() {
        this.k = false;
    }

    private void pP() {
        com.yy.base.env.l.T();
        com.yy.base.timing.b.a("startup", "Show Homepage");
        com.yy.appbase.useractionstat.a.h();
        com.yy.base.logger.m.l("AppController", "showHomePage", new Object[0]);
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.u);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "show"));
        Runnable r0 = new m(this);
        if (com.yy.base.env.l.D() == true) goto L5;
        com.yy.base.taskexecutor.u.W(r0);
        return;
    L5:
        r0.run();
        if (com.yy.base.env.l.D() == false) goto L10;
        LO(this.h);
        return;
    }

    private boolean qP() {
        if (com.yy.base.env.l.D() == false) goto L5;
        return false;
    L5:
        com.yy.hiyo.login.base.f r0 = this.b;
        if (r0 == null) goto L8;
        r0.Nk();
        this.b.N4(com.yy.hiyo.auto.a.e());
    L8:
        AccountInfo r1 = com.yy.hiyo.login.account.m.q().n();
        if (r1 != null) goto L11;
    L14:
        com.yy.base.logger.m.l("AppController", "openLoginSelectWindow", new Object[0]);
        com.yy.base.taskexecutor.u.W(new e());
        a r2 = new a(this);
        this.b.Gg(new b(this, r2));
        return true;
    L11:
        if (r1.uuid <= 0) goto L14;
        return false;
    }

    public static /* synthetic */ void tO(AppController r0) {
        r0.OO();
    }

    public static /* synthetic */ void uO(AppController r0) {
        r0.ZO();
    }

    public static /* synthetic */ void vO(AppController r0) {
        r0.PO();
    }

    public static /* synthetic */ void wO(AppController r0) {
        r0.QO();
    }

    private boolean webViewWindowAboveChannelWindow() {
        AbstractWindow r0 = getCurrentWindow();
        if ((r0 instanceof IWebUi) == true) goto L5;
        return false;
    L5:
        AbstractWindow r1 = getEnvironment().k2().h(r0);
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.getName().equals("ChannelWindow");
    }

    public static /* synthetic */ void xO(AppController r0) {
        r0.XO();
    }

    public static /* synthetic */ void yO(AppController r0) {
        r0.WO();
    }

    public static /* synthetic */ void zO(Uri r0) {
        VO(r0);
    }

    @Override // com.yy.hiyo.home.base.startup.j.b
    public void cn() {
        com.yy.framework.core.m r0 = getEnvironment();
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("AppController", "initBaseEnv start", new Object[0]);
    L5:
        new com.yy.hiyo.app.startup.a(r0).a();
        this.f = new com.yy.hiyo.module.performancemonitor.perfcollect.c(r0);
        if (com.yy.base.utils.g.e() == false) goto L8;
        this.f.MO();
    L8:
        this.b = StartUpBridgeHelper.a.b().createLoginController(r0);
        this.d.n();
        this.mCommonModuleBridger = new com.yy.hiyo.app.wrapper.f(getEnvironment());
        if (ServiceManager.w() == false) goto L12;
        this.d.e();
        this.j = true;
    L12:
        if (com.yy.base.g.f == false) goto L15;
        com.yy.base.logger.m.l("AppController", "initBaseEnv end", new Object[0]);
        return;
    }

    public void fP(int r4, int r5, Intent r6) {
        com.yy.base.logger.m.l("AppController", "onActivityResult mDestroyed: " + this.i + ", sIsServicesInited: " + com.yy.base.env.l.P, new Object[0]);
        if (this.i == false) goto L5;
        return;
    L5:
        if (com.yy.base.env.l.P == false) goto L10;
        d.d(this.d, r4, r5, r6);
        return;
    }

    public void gP() {
        com.yy.base.logger.m.l("AppController", "onAppDestroy()", new Object[0]);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.b));
        j1.d();
        com.yy.hiyo.home.base.startup.j r0 = this.d;
        if (r0 == null) goto L5;
        r0.o();
    L5:
        com.yy.appbase.kvomodule.e.g();
        com.yy.appbase.useractionstat.a.c();
        oP();
        t0.a();
        this.i = true;
        if (com.yy.base.env.l.D() == true) goto L8;
        s.a();
        UO();
    L8:
        SwordHelper.destroy();
        com.yy.base.env.l.L();
    }

    @Override // com.yy.hiyo.home.base.startup.j.b
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return getActivity();
    }

    @Override // com.yy.framework.core.k, com.yy.hiyo.home.base.startup.j.b
    public FragmentActivity getActivity() {
        return this.a;
    }

    public void hP(FragmentActivity r7, Intent r8) {
        com.yy.appbase.useractionstat.a.b();
        com.yy.base.logger.m.l("AppController", "onCreate!", new Object[0]);
        if (this.d != null) goto L5;
        this.d = new com.yy.hiyo.home.base.startup.j(this);
    L5:
        DeepLinkService r1 = DeepLinkService.a;
        r1.K(new l5());
        com.yy.base.timing.b.a("startup", "AppController onCreate");
        this.d.m(r7);
        if (a1.h() != 2) goto L8;
        a1.t(r7, 3, true);
    L8:
        com.yy.base.env.l.O = true;
        this.i = false;
        this.a = r7;
        this.h = r8;
        r1.G(r8);
        com.yy.hiyo.home.base.startup.n r9 = kP(this.h);
        this.d.s(r9);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.v));
        com.yy.base.logger.m.l("AppController", "onCreate end!", new Object[0]);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.main.msg.a.h) goto L8;
        com.yy.appbase.useractionstat.a.m();
        if (qP() == true) goto L16;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.w));
        return;
    L16:
        return;
    L8:
        if (r0 != com.yy.framework.core.d.MIC_NOTIFYCATION_SHOW) goto L13;
        if ((r3.obj instanceof String) == false) goto L18;
        NotificationManager.Instance.showMicNotification(this.mContext);
        return;
    L18:
        return;
    L13:
        if (com.yy.hiyo.main.msg.a.o != r0) goto L20;
        getActivity().moveTaskToBack(true);
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r7) {
        int r0 = r7.what;
        if (r0 != com.yy.hiyo.main.msg.a.g) goto L16;
        com.yy.base.logger.m.l("AppController", "ROOT_SPLASH_FINISH", new Object[0]);
        com.yy.base.env.l.U();
        JO();
        if (com.yy.base.env.l.D() == true) goto L11;
        AccountInfo r8 = com.yy.hiyo.login.account.m.q().n();
        if (r8 != null) goto L9;
    L12:
        com.yy.hiyo.home.base.startup.j r9 = this.d;
        if (r9 == null) goto L54;
        r9.q();
        return null;
    L54:
        return null;
    L9:
        if (r8.uuid <= 0) goto L12;
        com.yy.base.taskexecutor.u.q(new j(this));
    L11:
        pP();
        goto L12
    L16:
        if (r0 != com.yy.framework.core.d.APP_EXIT) goto L19;
        KO(Boolean.TRUE.equals(r7.obj));
        return null;
    L19:
        if (com.yy.hiyo.main.msg.a.i != r0) goto L26;
        Object r10 = r7.obj;
        if ((r10 instanceof Object[]) == false) goto L57;
        Object[] r11 = (Object[]) r10;
        if (r11.length != 2) goto L58;
        hP((FragmentActivity) r11[0], (Intent) r11[1]);
        return null;
    L58:
        return null;
    L57:
        return null;
    L26:
        if (com.yy.hiyo.main.msg.a.k != r0) goto L29;
        jP();
        return null;
    L29:
        if (com.yy.hiyo.main.msg.a.l != r0) goto L33;
        return Boolean.valueOf(onBackPress());
    L33:
        if (com.yy.hiyo.main.msg.a.j != r0) goto L38;
        Object r12 = r7.obj;
        if ((r12 instanceof Intent) == false) goto L61;
        iP((Intent) r12);
        return null;
    L61:
        return null;
    L38:
        if (com.yy.hiyo.main.msg.a.m != r0) goto L41;
        gP();
        return null;
    L41:
        if (com.yy.hiyo.main.msg.a.n != r0) goto L48;
        com.yy.base.logger.m.l("AppController", "handleMessageSync ROOT_ONACTIVITYRESULT", new Object[0]);
        Object r13 = r7.obj;
        if ((r13 instanceof Object[]) == false) goto L64;
        Object[] r14 = (Object[]) r13;
        if (r14.length != 3) goto L65;
        fP(((Integer) r14[0]).intValue(), ((Integer) r14[1]).intValue(), (Intent) r14[2]);
        return null;
    L65:
        return null;
    L64:
        return null;
    L48:
        if (com.yy.hiyo.main.msg.a.p != r0) goto L67;
        Object r15 = r7.obj;
        if ((r15 instanceof com.yy.hiyo.login.base.d) == false) goto L68;
        this.b.iK((com.yy.hiyo.login.base.d) r15);
        return null;
    L68:
        return null;
    L67:
        return null;
    }

    @Override // com.yy.hiyo.home.base.startup.j.b
    public void he() {
        if (this.j == true) goto L5;
        this.d.e();
        this.j = true;
    L5:
        com.yy.appbase.kvomodule.e.f();
    }

    public void iP(Intent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.h = r4;
        com.yy.base.logger.m.l("AppController", "onNewIntent!", new Object[0]);
        DeepLinkService.a.G(r4);
        com.yy.framework.core.v.r().e(s0.v, r4);
        if (SO(r4) == false) goto L8;
        return;
    L8:
        if (com.yy.base.g.o == false) goto L10;
    L11:
        LO(this.h);
        return;
    L10:
        if (this.k == true) goto L11;
    }

    @Override // com.yy.hiyo.home.base.startup.j.b
    public void jE() {
        if (com.yy.base.env.l.D() == false) goto L6;
        this.d.p();
        return;
    L6:
        int r0 = y0.c();
        if (r0 > 0) goto L9;
    L13:
        boolean r1 = false;
    L14:
        com.yy.base.logger.m.l("AppController", "showSplash:%b", new Object[]{Boolean.valueOf(r1)});
        Runnable r2 = new n(this);
        if (r1 == false) goto L17;
        r2.run();
        return;
    L17:
        com.yy.base.taskexecutor.u.q(r2);
        return;
    L9:
        if (com.yy.base.g.k <= 0) goto L13;
        if ((SystemClock.uptimeMillis() - com.yy.base.g.k) >= r0) goto L13;
        r1 = true;
        goto L14
    }

    public void jP() {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.h) goto L10;
        com.yy.base.timing.b.c("startup");
        com.yy.base.logger.m.l("AppStart", "consume time:%d", new Object[]{Long.valueOf((SystemClock.uptimeMillis() - com.yy.base.g.g) + com.yy.base.env.l.D)});
        if (d1.g("key_show_birth_dialog", false) == false) goto L13;
        com.yy.base.logger.m.l("AppController", "user isAgeInValid ", new Object[0]);
        ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.dialog.d.class, new k());
        return;
    L13:
        return;
    L10:
        if (r6 != com.yy.framework.core.e.q) goto L15;
        com.yy.appbase.kvomodule.e.m();
        return;
    }

    public boolean onBackPress() {
        if (com.yy.base.g.o == false) goto L9;
        Object r0 = sendMessageSync(com.yy.hiyo.channel.b.w);
        com.yy.base.logger.m.l("AppController", "onBack click channel handled:%s", new Object[]{r0});
        if ((r0 instanceof Boolean) == false) goto L9;
        if (((Boolean) r0).booleanValue() == false) goto L9;
        return true;
    L9:
        com.yy.framework.core.ui.f r1 = this.mWindowMgr;
        if (r1 != null) goto L12;
    L33:
        com.yy.base.logger.m.l("AppController", "onBackPress Handled:false", new Object[0]);
        return false;
    L12:
        if (r1.f() == null) goto L33;
        if (this.mWindowMgr.f() != this.mWindowMgr.e()) goto L16;
    L22:
        AbstractWindow r2 = this.mWindowMgr.f();
        if ((r2 instanceof EmptyWindow) == true) goto L25;
    L27:
        com.yy.hiyo.login.base.f r3 = this.b;
        if (r3 == null) goto L33;
        if (r3.Te() == false) goto L33;
        com.yy.base.logger.m.l("AppController", "onBackPress handled:login interceptBackEvent", new Object[0]);
        return true;
    L25:
        if (((EmptyWindow) r2).wc() == false) goto L27;
        return true;
    L16:
        if (this.mWindowMgr.f().isCanPopByBackKey() == false) goto L22;
        if (webViewWindowAboveChannelWindow() == false) goto L20;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.a0.Q));
    L20:
        this.mWindowMgr.o(true);
        com.yy.base.logger.m.l("AppController", "onBackPress handled:popwindow", new Object[0]);
        return true;
    }

    @Override // com.yy.hiyo.home.base.startup.j.b
    public void onFinished() {
        com.yy.hiyo.login.stat.b.H();
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.b);
    }
}
