package com.yy.hiyo.applicationroute;

import android.app.Application;
import android.content.Context;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.sword.downgrade.DowngradeLevel;
import com.duowan.sword.downgrade.PerfType;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.aab.DFMBridge;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.IHttpRequestPreventDuplicater;
import com.yy.appbase.http.IHttpRequestSender;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.v0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.MainActivity;
import com.yy.hiyo.aab.DFMService;
import com.yy.hiyo.apm.SwordBridge;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.game.base.helper.ModifyJsGameHelper;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.module.splash.SplashManager;
import com.yy.hiyo.proto.r;
import com.yy.yylite.commonbase.crash.CrashSdk;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class i extends com.yy.base.env.j implements com.duowan.sword.downgrade.a {

    class a implements Runnable {
        final /* synthetic */ Application a;

        a(Application r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SplashManager.INSTANCE.readLocalData();
            com.yy.hiyo.home.base.startup.d.c(this.a);
        }
    }

    class b implements ToastUtils.c {
        b() {
        }

        @Override // com.yy.base.utils.ToastUtils.c
        public boolean a() {
            return true;
        }

        @Override // com.yy.base.utils.ToastUtils.c
        public boolean b() {
            if (com.yy.framework.core.ui.dialog.frame.YYDialog.b.hasDialogShowing() == false) goto L6;
            return false;
        L6:
            return true;
        }

        @Override // com.yy.base.utils.ToastUtils.c
        public void c(CharSequence r1, int r2) {
            com.yy.appbase.ui.toast.b.b(r1, r2);
        }
    }

    class c implements com.yy.hiyo.proto.preventduplicater.d {
        c() {
        }

        @Override // com.yy.hiyo.proto.preventduplicater.d
        public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> boolean a(String r1, REQ r2, com.yy.hiyo.proto.rpc.a<REQ, RES> r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4, boolean r5) {
            return com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.d.c(r1, r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.proto.preventduplicater.d
        public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void b(String r1, REQ r2, com.yy.hiyo.proto.rpc.a<REQ, RES> r3, @Nullable com.yy.hiyo.proto.callback.d<RES> r4, boolean r5, com.yy.hiyo.proto.preventduplicater.e r6) {
            com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.d.e(r1, r2, r3, r4, r5, r6);
        }
    }

    class d implements IHttpRequestPreventDuplicater {
        d() {
        }

        @Override // com.yy.appbase.http.IHttpRequestPreventDuplicater
        public <T> void httpReq(String r1, byte[] r2, Map<String, String> r3, int r4, INetRespCallback<T> r5, Map<String, String> r6, IHttpRequestSender r7) {
            com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.d.a(r1, r2, r3, r4, r5, r6, r7);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.g.f == false) goto L5;
            Log.i("ABTestManager", "init");
            com.yy.appbase.abtest.b.s().t();
            Log.i("ABTestManager", "init end!");
            return;
        L5:
            com.yy.appbase.abtest.b.s().t();
        }
    }

    class f implements Runnable {
        final /* synthetic */ Context a;

        f(Context r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.a.b(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ Application a;

        g(Application r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(int r0, NetworkInfo r1) {
            b(r0, r1);
        }

        private static /* synthetic */ void b(int r0, NetworkInfo r1) {
            i.O(r0);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.network.g.L(this.a);
            com.yy.base.utils.network.g.m(new j());
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.t(false);
        }
    }

    public i() {
    }

    public static void A(final Application r2) {
        if (d1.g("init_fb_sdk_async", true) == false) goto L5;
        u.x(new com.yy.hiyo.applicationroute.g(r2));
        return;
    L5:
        StartUpBridgeHelper.a.b().fbSdkInitialize(r2);
    }

    private static void B() {
        HiidoStatisInit.INSTANCE.configHiidoSdk(new com.yy.appbase.util.k(), new com.yy.appbase.thirdreport.d(), new com.yy.hiyo.metric.a());
    }

    private static void C() {
        r.Q(new c());
        HttpUtil.setRequestPreventDuplicater(new d());
        HttpUtil.init();
        com.yy.hiyo.module.preconnect.b.a().d();
        com.yy.hiyo.module.performancemonitor.perfcollect.c.OO();
        if (com.yy.base.g.d == false) goto L6;
        com.yy.hiyo.url.a.h();
        return;
    }

    private static void D(Application r1) {
        u.q(new g(r1));
    }

    private static void E() {
        if (com.yy.base.env.j.c == false) goto L5;
        return;
    L5:
        com.yy.base.env.j.c = true;
        if (d1.e(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE) == false) goto L8;
        com.yy.base.g.e = d1.k(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE);
        u.A().execute(new h(), 20000);
        return;
    L8:
        R(true);
    }

    private static void F(boolean r2) {
        if (com.yy.base.env.l.D() == false) goto L5;
        return;
    L5:
        StartUpBridgeHelper.a.b().onMainAppInitPushSdk(MainActivity.class, r2);
    }

    private static void G() {
        com.yy.hiyo.module.performancemonitor.perfcollect.c.CO();
    }

    private static /* synthetic */ void H() {
        ServiceManager.x(false);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("MainApplication", "initDbService error", e, new Object[0]);
    }

    private static /* synthetic */ boolean I() {
        return com.yy.appbase.envsetting.a.j().g();
    }

    private static /* synthetic */ void J(Application r1) {
        StartUpBridgeHelper.a.b().fbSdkInitialize(r1);
    }

    private static /* synthetic */ void K(int r1) {
        y r0 = y.a(com.yy.framework.core.e.p);
        r0.b = Integer.valueOf(r1);
        z.i().l(r0);
        CommonHttpHeader.setNetTye(com.yy.base.utils.network.g.G(com.yy.base.g.b));
    }

    private static void L(Application r6) {
        com.yy.hiyo.app.wrapper.f.vO();
        if (com.yy.base.env.l.D() == true) goto L5;
        ModifyJsGameHelper.Companion.isX86Modler(true);
    L5:
        z();
        S(r6);
        C();
        y();
        B();
        x();
        StartUpBridgeHelper.a.b().onLiteAppAfterCreate(r6, new com.yy.hiyo.module.appsflyer.a());
        if (com.yy.base.g.d == true) goto L8;
    L10:
        com.yy.base.env.l.D = SystemClock.uptimeMillis() - com.yy.base.g.k;
        if (com.yy.base.g.d == true) goto L13;
        com.yy.mobile.backgroundprocess.b.h(r6, com.yy.base.g.n);
    L13:
        ToastUtils.h(new b());
        com.yy.base.env.l.k0 = true;
        com.yy.hiyo.applicationroute.statfunction.a.a();
        com.yy.base.g.l = SystemClock.uptimeMillis();
        com.yy.base.utils.u.y();
        return;
    L8:
        if (com.yy.base.env.l.D() == true) goto L10;
        u.q(new a(r6));
        goto L10
    }

    private static void M() {
        com.yy.base.utils.filestorage.b.q = "com.live.party";
        com.yy.base.g.k = SystemClock.uptimeMillis();
        com.yy.base.env.l.j0 = true;
        com.yy.hiyo.auto.a.a = com.yy.base.g.k;
    }

    public static void N(Application r0, boolean r1) {
        if (com.yy.base.g.b != null) goto L5;
        com.yy.base.g.b = r0;
    L5:
        d1.s(r0);
        v(r0);
        u(r0);
        com.yy.hiyo.a.g();
    }

    public static void O(final int r1) {
        u.W(new com.yy.hiyo.applicationroute.h(r1));
    }

    public static void Q() {
        if (d1.e("ingrayver") == false) goto L8;
        String r0 = d1.p("ingrayver", "");
        if (p1.G(r0) == false) goto L7;
        boolean r1 = p1.k(VersionUtils.g(), r0);
    L9:
        com.yy.base.env.l.a0(r1);
        return;
    L7:
        r1 = false;
        goto L9
    L8:
        r1 = com.yy.hiyo.main.a.b.booleanValue();
        goto L9
    }

    private static void R(boolean r6) {
        int r7 = v0.c(r6);
        boolean r2 = d1.g(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, false);
        if (r7 != 4) goto L6;
    L4:
        com.yy.base.g.e = 3;
    L13:
        int r8 = d1.l("ENV_DEBUG_PHONE_TYPE", 0);
        if (com.yy.base.utils.g.e() == false) goto L17;
        if (r8 <= 0) goto L17;
        com.yy.base.g.e = r8;
    L17:
        d1.w(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, com.yy.base.g.e);
        com.yy.base.logger.m.d("MainApplication", "PhoneType type:%d", new Object[]{Integer.valueOf(com.yy.base.g.e)});
        return;
    L6:
        if (r7 != 3) goto L10;
        if (r2 == true) goto L4;
    L9:
        com.yy.base.g.e = 2;
        goto L13
    L10:
        if (r7 == 1) goto L12;
        if (r7 != 0) goto L9;
    L12:
        com.yy.base.g.e = 1;
        goto L13
    }

    private static void S(Context r1) {
        u.q(new f(r1));
    }

    public static /* synthetic */ void p(int r0) {
        K(r0);
    }

    public static /* synthetic */ void q() {
        H();
    }

    public static /* synthetic */ void r(Application r0) {
        J(r0);
    }

    public static /* synthetic */ boolean s() {
        return I();
    }

    static /* synthetic */ void t(boolean r0) {
        R(r0);
    }

    public static void u(Application r3) {
        com.yy.base.timing.b.a("startup", "afterAppCreate");
        if (com.yy.base.env.j.b == true) goto L16;
        com.yy.base.env.j.b = true;
        if (com.yy.base.g.f == false) goto L7;
        com.yy.base.env.l.p0(d1.g(com.yy.appbase.d.f, false));
        com.yy.base.env.l.l0(d1.g("toast_watch", true));
    L8:
        E();
        D(r3);
        com.yy.base.env.j.j(r3);
        L(r3);
        if (com.yy.base.g.d == false) goto L12;
        u.q(new com.yy.hiyo.applicationroute.e());
    L12:
        if (com.yy.base.g.d == false) goto L14;
        Q();
        com.yy.base.utils.filestorage.b.l().F(new com.yy.hiyo.applicationroute.f());
    L14:
        F(true);
        SwordBridge.install(r3);
        return;
    L7:
        com.yy.base.env.l.p0(false);
        goto L8
    }

    public static void v(Application r2) {
        com.yy.base.timing.b.a("startup", "beforeAppCreate");
        if (com.yy.base.env.j.a == false) goto L5;
        return;
    L5:
        w(r2);
    }

    private static synchronized void w(Application r4) {
        monitor-enter(i.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.env.j.a == true) goto L7;
        DFMService.c().vv(r4);     // Catch: Throwable -> L9
        DFMBridge.c();     // Catch: Throwable -> L9
        com.yy.base.logger.perf.a.c(false);     // Catch: Throwable -> L9
        com.yy.base.logger.perf.a.d("StarupPerfActionLog", "", new Object[0]);     // Catch: Throwable -> L9
        com.yy.base.env.j.a = true;     // Catch: Throwable -> L9
        M();     // Catch: Throwable -> L9
        d1.s(r4);     // Catch: Throwable -> L9
        G();     // Catch: Throwable -> L9
        com.yy.hiyo.module.performancemonitor.perfcollect.c.HO(r4);     // Catch: Throwable -> L9
        HiidoStatisInit.INSTANCE.setDnsBridge(new com.yy.appbase.util.l());     // Catch: Throwable -> L9
        com.yy.base.env.d.k(new com.yy.hiyo.applicationroute.d());     // Catch: Throwable -> L9
        com.yy.base.env.j.k(r4);     // Catch: Throwable -> L9
        com.yy.hiyo.home.base.startup.c.c();     // Catch: Throwable -> L9
        A(r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(i.class);
    }

    private static void x() {
        u.q(new e());
    }

    private static void y() {
        com.yy.hiyo.login.account.m.q().x();
    }

    private static void z() {
        com.yy.appbase.envsetting.a.j().i();
    }

    public String P(Application r1) {
        return "com.live.party";
    }

    @Override // com.yy.base.env.i
    public void a(Application r5, int r6) {
        boolean r0 = true;
        if (d1.g("use_new_trim_mem", true) == false) goto L6;
        return;
    L6:
        if (com.yy.base.env.l.C == false) goto L8;
        com.yy.base.imageloader.g.r0(r6);
    L8:
        com.yy.base.logger.m.w("MainApplication", "onTrimMemory level " + r6, new Object[0]);
        if (r6 != 5) goto L11;
        int r7 = com.yy.base.g.e;
        if (r7 != 1) goto L25;
        return;
    L25:
        if (r7 != 2) goto L28;
        return;
    L28:
        if (com.yy.base.g.e == 1) goto L38;
    L30:
        if (r6 != 20) goto L33;
        r0 = false;
    L33:
        com.yy.base.env.l.t0 = r0;
        y r8 = y.a(com.yy.framework.core.e.o);
        r8.b = Integer.valueOf(r6);
        z.i().l(r8);
        return;
    L38:
        return;
    L11:
        if (r6 == 10) goto L28;
        if (r6 == 15) goto L30;
        if (r6 == 20) goto L30;
        if (r6 == 40) goto L30;
        if (r6 == 60) goto L30;
        if (r6 == 80) goto L30;
    }

    @Override // com.duowan.sword.downgrade.a
    public void b(@NonNull PerfType r5, @NonNull DowngradeLevel r6, int r7) {
        boolean r1 = false;
        if (r5 != PerfType.MEMORY) goto L19;
        if (r6 == DowngradeLevel.UI_HIDDEN) goto L19;
        if (com.yy.base.g.e == 3) goto L9;
    L12:
        boolean r8 = true;
    L13:
        com.yy.base.g.A = r8;
        CrashSdk r9 = CrashSdk.INSTANCE;
        if (com.yy.base.g.A == false) goto L16;
        String r0 = "1";
    L17:
        r9.addExtend("MemDowngradeWarn", r0);
        goto L19
    L16:
        r0 = "0";
        goto L17
    L9:
        if (r6 != DowngradeLevel.MODERATE) goto L12;
        r8 = false;
    L19:
        if (d1.g("use_new_trim_mem", true) == true) goto L21;
        return;
    L21:
        if (r6 != DowngradeLevel.UI_HIDDEN) goto L23;
    L26:
        com.yy.base.imageloader.g.g();
    L27:
        if (r7 > 0) goto L29;
        return;
    L29:
        if (r6 != DowngradeLevel.MODERATE) goto L31;
        return;
    L31:
        if (r7 >= 20) goto L33;
        r1 = true;
    L33:
        com.yy.base.env.l.t0 = r1;
        y r10 = y.a(com.yy.framework.core.e.o);
        r10.b = Integer.valueOf(r7);
        z.i().l(r10);
        return;
    L23:
        if (r6 == DowngradeLevel.CRITICAL) goto L26;
        com.yy.base.imageloader.g.r0(15);
        goto L27
    }

    @Override // com.duowan.sword.downgrade.a
    public void c(@NonNull PerfType r3) {
        if (r3 != PerfType.MEMORY) goto L6;
        com.yy.base.g.A = false;
        CrashSdk.INSTANCE.addExtend("MemDowngradeWarn", "0");
        return;
    }

    @Override // com.yy.base.env.i
    public void d(Application r1) {
        com.yy.base.g.b = r1;
        d1.s(r1);
        E();
    }

    @Override // com.yy.base.env.j, com.yy.base.env.i
    public void e(Application r4) {
        com.duowan.sword.downgrade.d.j(GrsBaseInfo.CountryCodeSource.APP);
        com.duowan.sword.downgrade.d.i(GrsBaseInfo.CountryCodeSource.APP, this);
        if (com.yy.base.utils.g.e() == true) goto L5;
    L7:
        d1.s(r4);
        boolean r2 = true;
        if (d1.k(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE) == 1) goto L11;
        r2 = false;
    L11:
        if (r2 == true) goto L13;
    L16:
        v(r4);
        super.e(r4);
        u(r4);
        return;
    L13:
        if (m.b(r4) == true) goto L16;
        F(false);
        return;
    L5:
        if (com.yy.hiyo.restart.a.a(r4) == false) goto L7;
        super.e(r4);
    }
}
