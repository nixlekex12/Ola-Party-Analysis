package com.yy.hiyo.pk;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class PkModuleLoader extends com.yy.appbase.core.b {
    public PkModuleLoader() {
    }

    private static final com.yy.hiyo.pk.base.video.a afterStartupThreeSecond$lambda$0(m r0, c0 r1) {
        return new PkService();
    }

    public static /* synthetic */ com.yy.hiyo.pk.base.video.a g(m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.pk.base.video.a.class, new b());
        return;
    }
}
