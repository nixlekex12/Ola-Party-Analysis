package com.yy.hiyo.virtualmetabolt;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class VirtualMetaBoltModuleLoader extends com.yy.appbase.core.a {
    public VirtualMetaBoltModuleLoader() {
    }

    public static /* synthetic */ com.yy.hiyo.virtualmetaboltbase.d g(com.yy.framework.core.m r0, c0 r1) {
        return registerMetaBoltService$lambda$1(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.virtualmetaboltbase.e h(com.yy.framework.core.m r0, c0 r1) {
        return registerMetaBoltService$lambda$0(r0, r1);
    }

    private final void registerMetaBoltService() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.virtualmetaboltbase.e.class, new u());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        r1.a(com.yy.hiyo.virtualmetaboltbase.d.class, new v());
        return;
    }

    private static final com.yy.hiyo.virtualmetaboltbase.e registerMetaBoltService$lambda$0(com.yy.framework.core.m r0, c0 r1) {
        return new MetaBoltService();
    }

    private static final com.yy.hiyo.virtualmetaboltbase.d registerMetaBoltService$lambda$1(com.yy.framework.core.m r0, c0 r1) {
        return new MetaBoltMsgService();
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        registerMetaBoltService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
    }
}
