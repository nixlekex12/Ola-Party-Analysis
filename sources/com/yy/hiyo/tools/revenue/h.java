package com.yy.hiyo.tools.revenue;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.tools.revenue.actweb.ActWebService;
import com.yy.hiyo.tools.revenue.actweb.ActsWebController;
import com.yy.hiyo.tools.revenue.actweb.actrecharge.ActRevenueService;
import com.yy.hiyo.tools.revenue.cp.GiftPanelActService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends com.yy.appbase.core.a {
    public h() {
    }

    public static /* synthetic */ com.yy.hiyo.tools.revenue.actweb.actrecharge.c g(m r0) {
        return p(r0);
    }

    public static /* synthetic */ ActsWebController h(m r0) {
        return s(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.cbase.tools.actweb.a i(m r0, c0 r1) {
        return t(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.cbase.tools.g j(m r0, c0 r1) {
        return m(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.gift.b k(m r0, c0 r1) {
        return n(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.wallet.base.b l(m r0, c0 r1) {
        return q(r0, r1);
    }

    private static final com.yy.hiyo.channel.cbase.tools.g m(m r0, c0 r1) {
        return new i();
    }

    private static final com.yy.hiyo.channel.gift.b n(m r0, c0 r1) {
        return new GiftPanelActService();
    }

    private final void o() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.z}, null, com.yy.hiyo.tools.revenue.actweb.actrecharge.c.class, new f());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.wallet.base.b.class, new g());
        return;
    }

    private static final com.yy.hiyo.tools.revenue.actweb.actrecharge.c p(m r1) {
        return new com.yy.hiyo.tools.revenue.actweb.actrecharge.c(r1);
    }

    private static final com.yy.hiyo.wallet.base.b q(m r0, c0 r1) {
        return new ActRevenueService();
    }

    private final void r() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.y}, null, ActsWebController.class, new d());
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.cbase.tools.actweb.a.class, new e());
        return;
    }

    private static final ActsWebController s(m r1) {
        return new ActsWebController(r1);
    }

    private static final com.yy.hiyo.channel.cbase.tools.actweb.a t(m r0, c0 r1) {
        return new ActWebService();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.channel.cbase.tools.g.class, new b());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(com.yy.hiyo.channel.gift.b.class, new c());
    L8:
        r();
        o();
        com.hgrouter.service.b r2 = ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.g.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getService(IAdRemoveService::class.java)");
        com.yy.hiyo.wallet.base.g.a.a((com.yy.hiyo.wallet.base.g) r2, null, 1, null);
    }
}
