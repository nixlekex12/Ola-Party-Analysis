package com.yy.hiyo.app;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.hgrouter.HgRouter;
import com.yy.appbase.config.BossConfigService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.hiyo.home.base.startup.StartUpBridgeHelper;
import com.yy.hiyo.module.guide.UserGuideService;
import com.yy.hiyo.module.homeplan.UserAgeLevelService;
import com.yy.hiyo.module.setting.privacy.PrivacyService;
import com.yy.hiyo.module.socialmedia.SocialMediaService;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ServiceManager implements com.yy.appbase.service.c0 {
    private static volatile com.yy.appbase.service.o a;

    @Keep
    private final p0 notifyCenter;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements com.hgrouter.service.c<T> {
        final /* synthetic */ com.yy.base.callback.a a;
        final /* synthetic */ ServiceManager b;

        a(ServiceManager r1, com.yy.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void b(com.yy.base.callback.a r0, com.hgrouter.service.b r1) {
            c(r0, r1);
        }

        private static /* synthetic */ void c(com.yy.base.callback.a r0, com.hgrouter.service.b r1) {
            r0.onResponse(r1);
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        @Override // com.hgrouter.service.c
        public void a(@NonNull final com.hgrouter.service.b r3) {
            final com.yy.base.callback.a r0 = this.a;
            com.yy.base.taskexecutor.u.W(new o0(r0, r3));
        }
    }

    private static final class b {
        private static final ServiceManager a = null;

        static {
            a = new ServiceManager(null);
        }

        static /* synthetic */ ServiceManager a() {
            return a;
        }
    }

    private ServiceManager() {
        this.notifyCenter = new p0(this);
    }

    /* synthetic */ ServiceManager(a r1) {
        this();
    }

    private static /* synthetic */ com.yy.appbase.service.d0 A(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new SocialMediaService();
    }

    private static /* synthetic */ com.yy.appbase.service.app.a B(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.app.wrapper.b();
    }

    private static /* synthetic */ com.yy.appbase.service.h C(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.app.serverwrapper.env.a();
    }

    private static /* synthetic */ com.yy.appbase.service.o D(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        x(true);
        return a;
    }

    private static /* synthetic */ com.yy.appbase.service.userguide.a E(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new UserGuideService();
    }

    private static /* synthetic */ com.yy.appbase.service.privacy.a F(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new PrivacyService(r0);
    }

    private static /* synthetic */ com.yy.appbase.service.f0 G(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new UserAgeLevelService();
    }

    private static /* synthetic */ com.yy.appbase.service.s H(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.module.homeplan.c(r0);
    }

    private static /* synthetic */ com.yy.appbase.service.i I(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new BossConfigService(r0);
    }

    private static /* synthetic */ com.yy.hiyo.game.service.e J(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.game.audio.d(r0);
    }

    private static /* synthetic */ com.yy.appbase.abtest.m K(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.appbase.abtest.r(r0);
    }

    private static /* synthetic */ com.yy.hiyo.wallet.base.p L(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.wallet.base.privilege.a();
    }

    private static /* synthetic */ com.yy.appbase.service.h0 M(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return com.yy.hiyo.app.web.f.b();
    }

    private static /* synthetic */ com.yy.appbase.service.i0 N(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return com.yy.hiyo.module.yyuri.a.b();
    }

    private /* synthetic */ com.hgrouter.service.b O(com.yy.appbase.service.c0.a r2) {
        return (com.hgrouter.service.b) r2.a(((com.yy.framework.service.g) HgRouter.g(com.yy.framework.service.g.class)).getEnv(), this);
    }

    public static /* synthetic */ com.yy.appbase.service.i0 e(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return N(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.d0 f(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return A(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.s g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return H(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.app.a h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return B(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.e i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return J(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.c0 j(ServiceManager r0) {
        return r0.z();
    }

    public static /* synthetic */ com.yy.appbase.service.h0 k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return M(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.userguide.a l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return E(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.p m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return L(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.abtest.m n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return K(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.privacy.a o(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return F(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.o p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return D(r0, r1);
    }

    public static /* synthetic */ com.hgrouter.service.b q(ServiceManager r0, com.yy.appbase.service.c0.a r1) {
        return r0.O(r1);
    }

    public static /* synthetic */ com.yy.appbase.service.h r(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.f0 s(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return G(r0, r1);
    }

    public static /* synthetic */ com.yy.appbase.service.i t(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return I(r0, r1);
    }

    public static ServiceManager v() {
        return b.a();
    }

    public static boolean w() {
        if (a == null) goto L5;
        return true;
    L5:
        return false;
    }

    @SuppressLint({"LogUsage"})
    public static synchronized void x(boolean r5) {
        monitor-enter(ServiceManager.class);
    L51:
        th = move-exception;
        throw th;
    L5:
        if (a == null) goto L8;
        monitor-exit(ServiceManager.class);
        return;
    L8:
        com.yy.base.logger.m.l("ServiceManager", "init dbservice!", new Object[0]);     // Catch: Throwable -> L51
        Log.i("ServiceManager", "init dbservice!");     // Catch: Throwable -> L51
        if (com.yy.base.g.f == true) goto L11;
    L20:
        monitor-enter(ServiceManager.class);     // Catch: Throwable -> L51
    L27:
        th = move-exception;
        String r1 = th.toString();     // Catch: Throwable -> L48
        if (r1.contains("Could not open env for DB (30) (error code 30)") == false) goto L35;
        d1.u("hasstorageper", false);     // Catch: Throwable -> L48
        Log.e("ServiceManager", "init db error:", th);     // Catch: Throwable -> L48
        return;
    L35:
        if ((th instanceof UnsatisfiedLinkError) == false) goto L43;
        if (r1.contains("is 64-bit instead of 32-bit") == false) goto L43;
        com.yy.base.env.l.K = true;     // Catch: Throwable -> L48
        return;
    L43:
        if (com.yy.base.g.f == false) goto L45;
        com.yy.base.logger.m.e("ServiceManager", th);     // Catch: Throwable -> L48
    L47:
        throw new RuntimeException("sLastDebugVer " + com.yy.base.env.l.i0 + " new ver " + VersionUtils.f(), th);     // Catch: Throwable -> L48
    L45:
        com.yy.base.env.l.K();     // Catch: Throwable -> L48
        com.yy.base.logger.m.d("ServiceManager", "sLastDebugVer " + com.yy.base.env.l.i0 + " new ver " + VersionUtils.f(), new Object[0]);     // Catch: Throwable -> L48
        com.yy.base.logger.m.e("ServiceManager", th);     // Catch: Throwable -> L48
        Log.e("ServiceManager", "init db error:", th);     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        throw th;     // Catch: Throwable -> L51
    L22:
        if (a != null) goto L24;
        a = new com.yy.appbase.db.c();     // Catch: Throwable -> L27
    L24:
        monitor-exit(ServiceManager.class);     // Catch: Throwable -> L48
        monitor-exit(ServiceManager.class);
        return;
    L11:
        if (com.yy.base.g.o == true) goto L20;
        if (r5 == false) goto L20;
        if (com.yy.appbase.e.g() == false) goto L19;
        if (com.yy.base.taskexecutor.u.O() == false) goto L20;
        com.yy.base.logger.m.e("ServiceManager", new Exception("getDbService"));     // Catch: Throwable -> L51
        ToastUtils.q(com.yy.base.g.b, "启动未完成请不要使用getDbService", 0);     // Catch: Throwable -> L51
        goto L20
    L19:
        throw new RuntimeException("启动未完成请不要使用getDbService");     // Catch: Throwable -> L51
    }

    private /* synthetic */ com.yy.appbase.service.c0 z() {
        return this;
    }

    public void P() {
        if (com.yy.base.taskexecutor.u.O() == false) goto L11;
        if (com.yy.base.env.l.P == false) goto L8;
        com.yy.base.logger.m.d("ServiceManager", "service has initial!!!", new Object[0]);
        return;
    L8:
        com.yy.base.logger.m.l("ServiceManager", "init serviceEnv", new Object[0]);
        ServiceManagerProxy.g(new y(this));
        StartUpBridgeHelper.a.b().onBeforeRegisterServices(this);
        a(com.yy.appbase.service.f0.class, new k0());
        a(com.yy.appbase.service.s.class, new l0());
        a(com.yy.appbase.service.i.class, new m0());
        a(com.yy.hiyo.game.service.e.class, new n0());
        a(com.yy.appbase.abtest.m.class, new z());
        a(com.yy.hiyo.wallet.base.p.class, new a0());
        a(com.yy.appbase.service.h0.class, new b0());
        a(com.yy.appbase.service.i0.class, new c0());
        a(com.yy.appbase.service.d0.class, new d0());
        a(com.yy.appbase.service.app.a.class, new f0());
        a(com.yy.appbase.service.h.class, new g0());
        a(com.yy.appbase.service.o.class, new h0());
        a(com.yy.appbase.service.userguide.a.class, new i0());
        a(com.yy.appbase.service.privacy.a.class, new j0());
        com.yy.base.env.l.P = true;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.framework.core.e.g));
        com.yy.framework.core.v.r().i(com.yy.hiyo.main.msg.a.r);
        com.yy.base.logger.m.l("ServiceManager", "init serviceEnv end", new Object[0]);
        return;
    L11:
        throw new RuntimeException("registerServices should call in UI thread");
    }

    @Override // com.hgrouter.service.a
    public <T extends com.hgrouter.service.b> T U(@NonNull Class<T> r1) {
        return (T) HgRouter.g(r1);
    L4:
        e = move-exception;
        throw e;
    }

    @Override // com.yy.appbase.service.c0
    public <T extends com.hgrouter.service.b> void a(@NonNull Class<T> r3, @NonNull final com.yy.appbase.service.c0.a<T> r4) {
        HgRouter.h().h(r3, new e0(this, r4));
    }

    @Override // com.yy.appbase.service.c0
    public boolean b(Class<? extends com.hgrouter.service.b> r2) {
        return HgRouter.h().m(r2);
    }

    @Override // com.yy.appbase.service.c0
    public /* synthetic */ void c(kotlin.reflect.c r1, Function0 r2) {
        com.yy.appbase.service.b0.a(this, r1, r2);
    }

    @Override // com.yy.appbase.service.c0
    public <T extends com.hgrouter.service.b> void d(@NonNull Class<T> r3, @NonNull com.yy.base.callback.a<T> r4) {
        HgRouter.h().s(r3, new a(this, r4));     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.w("ServiceManager", "observeService: " + e.getMessage(), new Object[0]);
    }

    public com.yy.framework.service.h u() {
        return (com.yy.framework.service.h) ((com.yy.framework.service.g) HgRouter.g(com.yy.framework.service.g.class)).getBaseEnv();
    }

    public boolean y() {
        return com.yy.base.env.l.P;
    }
}
