package com.yy.hiyo.me;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import com.yy.hiyo.me.drawer.DrawerItemDataService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MeModuleLoader extends com.yy.appbase.core.a {
    public MeModuleLoader() {
    }

    private static final com.yy.hiyo.me.base.a afterEnvInit$lambda$0(m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r1, "env");
        Intrinsics.checkNotNullParameter(r2, "manager");
        return new MeService(r1);
    }

    public static /* synthetic */ com.yy.hiyo.me.base.a g(m r0, c0 r1) {
        return afterEnvInit$lambda$0(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.me.base.ola.a h(m r0, c0 r1) {
        return registerDrawerService$lambda$1(r0, r1);
    }

    private final void registerDrawerService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.me.base.ola.a.class, new b());
        return;
    }

    private static final com.yy.hiyo.me.base.ola.a registerDrawerService$lambda$1(m r0, c0 r1) {
        return new DrawerItemDataService();
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.me.base.a.class, new c());
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        registerDrawerService();
    }
}
