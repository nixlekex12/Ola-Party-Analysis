package com.yy.hiyo.moduleloader.startup;

import android.app.Application;
import android.content.Intent;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.kvo.moduledata.PlatformPermissionModuleData;
import com.yy.appbase.risk.RiskSdk;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.m;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.gamelist.desktopredpoint.r;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import com.yy.hiyo.login.g0;
import com.yy.hiyo.moduleloader.i;
import com.yy.hiyo.moduleloader.p;
import com.yy.hiyo.newchannellist.NewChannelListService;
import com.yy.hiyo.proto.o;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Keep
@SourceDebugExtension
public final class StartUpBridge implements com.yy.hiyo.main.base.startup.a {

    @NotNull
    private final j controllerRegister$delegate;
    private i moduleLoadersManager;
    private volatile boolean sPushSDKInited;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ StartUpBridge a;

        public a(StartUpBridge r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StartUpBridge.access$asyncPcid(this.a);
        }
    }

    public static final class b implements com.yy.hiyo.push.base.e {
        b() {
        }

        @Override // com.yy.hiyo.push.base.e
        public void a(@Nullable JSONObject r2) {
            r.i().u(r2);
        }

        @Override // com.yy.hiyo.push.base.e
        public void init() {
            r.i().l();
        }
    }

    public StartUpBridge() {
        this.controllerRegister$delegate = k.b(StartUpBridge$controllerRegister$2.INSTANCE);
    }

    public static /* synthetic */ com.yy.appbase.kvomodule.module.b a() {
        return onBeforeInitKvoModule$lambda$2();
    }

    public static final /* synthetic */ void access$asyncPcid(StartUpBridge r0) {
        r0.asyncPcid();
    }

    private final void asyncPcid() {
        RiskSdk.a.d();
        o.b(new c());
    }

    private static final String asyncPcid$lambda$5() {
        return RiskSdk.a.i();
    }

    public static /* synthetic */ String b() {
        return asyncPcid$lambda$5();
    }

    public static /* synthetic */ com.yy.hiyo.game.kvomodule.b c() {
        return onBeforeInitKvoModule$lambda$3();
    }

    public static /* synthetic */ com.yy.hiyo.game.service.i d(m r0, c0 r1) {
        return onBeforeRegisterServices$lambda$4(r0, r1);
    }

    public static /* synthetic */ void e() {
        onAudienceInit$lambda$1();
    }

    private final com.yy.hiyo.moduleloader.startup.b getControllerRegister() {
        return (com.yy.hiyo.moduleloader.startup.b) this.controllerRegister$delegate.getValue();
    }

    private static final void onAudienceInit$lambda$1() {
        com.yy.hiyo.moduleloader.wrapper.g.f();
    }

    private static final com.yy.appbase.kvomodule.module.b onBeforeInitKvoModule$lambda$2() {
        return new com.yy.hiyo.login.findfriend.a(new PlatformPermissionModuleData());
    }

    private static final com.yy.hiyo.game.kvomodule.b onBeforeInitKvoModule$lambda$3() {
        return p.a.b(new GameInfoModuleData());
    }

    private static final com.yy.hiyo.game.service.i onBeforeRegisterServices$lambda$4(m r0, c0 r1) {
        return p.a.d(r0);
    }

    @Override // com.yy.hiyo.main.base.a
    public void afterEnvInit() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.afterEnvInit();
    }

    @Override // com.yy.hiyo.main.base.startup.a
    @NotNull
    public com.yy.hiyo.login.base.f createLoginController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "baseEnv");
        return new g0(r2);
    }

    @Override // com.yy.hiyo.main.base.b
    public void ensureKvoModuleRegister() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.ensureKvoModuleRegister();
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void fbAudieNetworkWrapperInit(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "app");
        com.yy.hiyo.moduleloader.wrapper.g.d(r2);
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void fbSdkInitialize(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "app");
        com.yy.hiyo.moduleloader.wrapper.g.e(r2);
    }

    @Override // com.yy.hiyo.main.base.startup.a
    @NotNull
    public com.yy.hiyo.gamelist.base.b getHomeMainModel() {
        return HomeMainModelCenter.INSTANCE;
    }

    @Override // com.yy.hiyo.main.base.startup.a
    @NotNull
    public String getPcid() {
        return RiskSdk.a.i();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartup() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleAfterStartup();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupFiveSecond() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleAfterStartupFiveSecond();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupOneSecond() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleAfterStartupOneSecond();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupTenSecond() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleAfterStartupTenSecond();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleAfterStartupThreeSecond() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleAfterStartupThreeSecond();
    }

    @Override // com.yy.hiyo.main.base.a
    public void initModuleDeforeStartup() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.initModuleDeforeStartup();
    }

    @Override // com.yy.hiyo.main.base.b
    public void onActivityResult(int r2, int r3, @Nullable Intent r4) {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.onActivityResult(r2, r3, r4);
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onAudienceInit() {
        if (d1.g("key_disable_fb_ad_init_use", false) == false) goto L6;
        u.U(new g());
        return;
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onBeforeInitKvoModule() {
        com.yy.appbase.kvomodule.e.p(com.yy.appbase.kvomodule.module.b.class, new e());
        com.yy.appbase.kvomodule.e.p(com.yy.hiyo.game.kvomodule.b.class, new f());
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onBeforeRegisterServices(@NotNull c0 r3) {
        Intrinsics.checkNotNullParameter(r3, "serviceManager");
        r3.a(com.yy.hiyo.game.service.i.class, new d());
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onLiteAppAfterCreate(@NotNull Application r5, @NotNull com.yy.appbase.appsflyer.a r6) {
        Intrinsics.checkNotNullParameter(r5, "application");
        Intrinsics.checkNotNullParameter(r6, "afMediaSource");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this), 2000, r0.a());
        com.yy.hiyo.moduleloader.wrapper.g.i(r5, r6);
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityCreate(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.onMainActivityCreate(r2);
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityCreated() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.onMainActivityCreated();
    }

    @Override // com.yy.hiyo.main.base.b
    public void onMainActivityDestroy() {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.onMainActivityDestroy();
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onMainAppInitPushSdk(@NotNull Class<?> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "mainClass");
        if (this.sPushSDKInited == false) goto L5;
        return;
    L5:
        this.sPushSDKInited = true;
        com.yy.base.logger.m.l("MyApplication", "initPushSdk: " + r5, new Object[0]);
        com.yy.hiyo.moduleloader.wrapper.d r0 = com.yy.hiyo.moduleloader.wrapper.d.d();
        if (r5 == false) goto L8;
        long r1 = 5000;
    L9:
        r0.e(r1, r4, new b());
        return;
    L8:
        r1 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onModuleLoaderCreated(@NotNull IDFMService r2) {
        Intrinsics.checkNotNullParameter(r2, "dfmService");
        this.moduleLoadersManager = new i(r2);
    }

    @Override // com.yy.hiyo.main.base.c
    public void onMsgHanderNotFind(int r2) {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.i(r2);
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onPushAppInit(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "app");
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onRegisterCoreControllers(@NotNull com.yy.framework.core.r r2) {
        Intrinsics.checkNotNullParameter(r2, "register");
        getControllerRegister().b(r2);
    }

    @Override // com.yy.hiyo.main.base.startup.a
    public void onRequestHomepageData() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        NewChannelListService.h.a().Uw();
        return;
    }

    @Override // com.yy.hiyo.main.base.c
    public void onServiceNotFind(@Nullable Class<?> r2) {
        i r0 = this.moduleLoadersManager;
        if (r0 != null) goto L5;
        Intrinsics.x("moduleLoadersManager");
        r0 = null;
    L5:
        r0.j(r2);
    }
}
