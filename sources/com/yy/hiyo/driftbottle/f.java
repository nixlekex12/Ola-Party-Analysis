package com.yy.hiyo.driftbottle;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.im.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.appbase.core.a {
    public f() {
    }

    public static /* synthetic */ com.yy.hiyo.driftbottlebase.a g(m r0, c0 r1) {
        return j(r0, r1);
    }

    public static /* synthetic */ b h(m r0) {
        return l(r0);
    }

    private final void i() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.driftbottlebase.a.class, new e());
        return;
    }

    private static final com.yy.hiyo.driftbottlebase.a j(m r0, c0 r1) {
        return new DriftBottleService();
    }

    private final void k() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.j.a}, new int[]{q.a}, b.class, new d());
    }

    private static final b l(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new b(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        i();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        k();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
    }
}
