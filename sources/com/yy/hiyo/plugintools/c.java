package com.yy.hiyo.plugintools;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.appbase.core.d {
    public c() {
    }

    public static /* synthetic */ com.yy.hiyo.plugintools.base.a g(m r0, c0 r1) {
        return h(r0, r1);
    }

    private static final com.yy.hiyo.plugintools.base.a h(m r0, c0 r1) {
        return new d();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.plugintools.base.a.class, new b());
        return;
    }
}
