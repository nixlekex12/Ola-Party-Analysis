package com.yy.hiyo.festival;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.festival.screen.ScreenService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.yy.appbase.core.b {
    public c() {
    }

    public static /* synthetic */ com.yy.hiyo.festival.screen.setting.b g(m r0) {
        return l(r0);
    }

    public static /* synthetic */ com.yy.hiyo.festival.base.a h(m r0, c0 r1) {
        return j(r0, r1);
    }

    private final void i() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        r0.a(com.yy.hiyo.festival.base.a.class, new a());
    }

    private static final com.yy.hiyo.festival.base.a j(m r0, c0 r1) {
        return new ScreenService();
    }

    private final void k() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.k.a}, null, com.yy.hiyo.festival.screen.setting.b.class, new b());
    }

    private static final com.yy.hiyo.festival.screen.setting.b l(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.festival.screen.setting.b(r1);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        k();
        i();
    }
}
