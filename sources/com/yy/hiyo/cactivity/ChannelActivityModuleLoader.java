package com.yy.hiyo.cactivity;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelActivityModuleLoader extends com.yy.appbase.core.e {
    public ChannelActivityModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.cactivity.base.service.d g(m r0, c0 r1) {
        return registerChannelActivityService$lambda$0(r0, r1);
    }

    public static /* synthetic */ ChannelActivityController h(m r0) {
        return registerChannelActivityController$lambda$1(r0);
    }

    private final void registerChannelActivityController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.b.a, com.yy.appbase.a.b.b, com.yy.appbase.a.b.c, com.yy.appbase.a.b.g, com.yy.appbase.a.b.d, com.yy.appbase.a.b.e, com.yy.appbase.a.b.f}, null, ChannelActivityController.class, new d());
    }

    private static final ChannelActivityController registerChannelActivityController$lambda$1(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new ChannelActivityController(r1);
    }

    private final void registerChannelActivityService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.cactivity.base.service.d.class, new e());
        return;
    }

    private static final com.yy.hiyo.cactivity.base.service.d registerChannelActivityService$lambda$0(m r0, c0 r1) {
        return new f();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerChannelActivityService();
        registerChannelActivityController();
    }
}
