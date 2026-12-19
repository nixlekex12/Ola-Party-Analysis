package com.yy.hiyo.channel.plugins.family;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.service.FamilyService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends com.yy.appbase.core.b {
    public e() {
    }

    public static /* synthetic */ n g(m r0, c0 r1) {
        return k(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.family.square.a h(m r0) {
        return n(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.plugins.family.home.a i(m r0) {
        return m(r0);
    }

    private final void j() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        r0.a(n.class, new b());
    }

    private static final n k(m r0, c0 r1) {
        return new FamilyService();
    }

    private final void l() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.b.I}, null, com.yy.hiyo.channel.plugins.family.home.a.class, new c());
    }

    private static final com.yy.hiyo.channel.plugins.family.home.a m(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.channel.plugins.family.home.a(r1);
    }

    private static final com.yy.hiyo.channel.plugins.family.square.a n(m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.channel.plugins.family.square.a(r1);
    }

    private final void registerSquareController() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.b.H}, null, com.yy.hiyo.channel.plugins.family.square.a.class, new d());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        registerSquareController();
        l();
        j();
    }
}
