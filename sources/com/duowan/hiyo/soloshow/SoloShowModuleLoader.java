package com.duowan.hiyo.soloshow;

import com.duowan.hiyo.soloshow.data.SoloDataService;
import com.duowan.hiyo.soloshow.entershow.EnterShowService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DontProguardClass
public final class SoloShowModuleLoader extends com.yy.appbase.core.a {
    public SoloShowModuleLoader() {
    }

    public static /* synthetic */ com.duowan.hiyo.soloshow.setting.a g(m r0) {
        return registerSoloShowSettingController$lambda$1(r0);
    }

    public static /* synthetic */ SoloShowController h(m r0) {
        return registerSoloShowController$lambda$0(r0);
    }

    public static /* synthetic */ com.duowan.hiyo.soloshow.entershow.a i(m r0, c0 r1) {
        return initEnterShowService$lambda$4(r0, r1);
    }

    private final void initEnterShowService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.soloshow.entershow.a.class, new c());
        return;
    }

    private static final com.duowan.hiyo.soloshow.entershow.a initEnterShowService$lambda$4(m r0, c0 r1) {
        return new EnterShowService();
    }

    private final void initSoloServiceData() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.soloshow.data.a.class, new f());
        return;
    }

    private static final com.duowan.hiyo.soloshow.data.a initSoloServiceData$lambda$2(m r0, c0 r1) {
        return new SoloDataService();
    }

    private final void initSoloShowService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.duowan.hiyo.soloshow.base.e.class, new e());
        return;
    }

    private static final com.duowan.hiyo.soloshow.base.e initSoloShowService$lambda$3(m r0, c0 r1) {
        return new SoloShowService();
    }

    public static /* synthetic */ com.duowan.hiyo.soloshow.base.e j(m r0, c0 r1) {
        return initSoloShowService$lambda$3(r0, r1);
    }

    public static /* synthetic */ com.duowan.hiyo.soloshow.data.a k(m r0, c0 r1) {
        return initSoloServiceData$lambda$2(r0, r1);
    }

    private final void registerSoloShowController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.q.a, com.yy.appbase.a.q.d, com.yy.appbase.a.q.c, com.yy.appbase.a.q.b}, new int[]{com.yy.appbase.notify.a.c0}, SoloShowController.class, new d());
    }

    private static final SoloShowController registerSoloShowController$lambda$0(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new SoloShowController(r1);
    }

    private final void registerSoloShowSettingController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.q.e}, null, com.duowan.hiyo.soloshow.setting.a.class, new g());
    }

    private static final com.duowan.hiyo.soloshow.setting.a registerSoloShowSettingController$lambda$1(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.duowan.hiyo.soloshow.setting.a(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        registerSoloShowController();
        registerSoloShowSettingController();
        initSoloServiceData();
        initSoloShowService();
        initEnterShowService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
    }
}
