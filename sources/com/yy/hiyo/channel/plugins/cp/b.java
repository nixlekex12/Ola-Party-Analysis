package com.yy.hiyo.channel.plugins.cp;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends com.yy.appbase.core.a {
    public b() {
    }

    public static /* synthetic */ com.yy.hiyo.cp.base.a g(m r0, c0 r1) {
        return h(r0, r1);
    }

    private static final com.yy.hiyo.cp.base.a h(m r1, c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new CpService(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L5;
        r1.a(com.yy.hiyo.cp.base.a.class, new a());
    L5:
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).G();
    }
}
