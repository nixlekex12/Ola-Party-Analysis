package com.yy.hiyo.linkmic;

import com.yy.appbase.core.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class LinkMicModuleLoader extends e {
    public LinkMicModuleLoader() {
    }

    private static final com.yy.hiyo.linkmic.base.d afterStartupThreeSecond$lambda$0(m r0, c0 r1) {
        return new LinkMicService();
    }

    public static /* synthetic */ com.yy.hiyo.linkmic.base.d g(m r0, c0 r1) {
        return afterStartupThreeSecond$lambda$0(r0, r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        r0.a(com.yy.hiyo.linkmic.base.d.class, new c());
    }
}
