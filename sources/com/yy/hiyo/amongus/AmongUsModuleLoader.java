package com.yy.hiyo.amongus;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class AmongUsModuleLoader extends com.yy.appbase.core.b {
    public AmongUsModuleLoader() {
    }

    private static final com.yy.hiyo.amongus.base.d afterStartupThreeSecond$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new g();
    }

    public static /* synthetic */ com.yy.hiyo.amongus.base.d g(com.yy.framework.core.m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    public static /* synthetic */ c h(com.yy.framework.core.m r0) {
        return registerAmongUsController$lambda$1(r0);
    }

    private final void registerAmongUsController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_AMONG_US_PAGE}, null, c.class, new e());
    }

    private static final c registerAmongUsController$lambda$1(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new c(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        registerAmongUsController();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.amongus.base.d.class, new f());
        return;
    }
}
