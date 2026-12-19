package com.yy.hiyo.channel.creator;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.channel.creator.sceneselect.Party3DSceneSelectService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends com.yy.appbase.core.a {
    public l() {
    }

    private static final com.yy.hiyo.channel.creator.selecttemplate.a A(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.channel.creator.selecttemplate.a(r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.creator.sceneselect.b g(com.yy.framework.core.m r0) {
        return w(r0);
    }

    public static /* synthetic */ d h(com.yy.framework.core.m r0) {
        return u(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.creator.service.a i(com.yy.framework.core.m r0, c0 r1) {
        return s(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.creator.service.b j(com.yy.framework.core.m r0, c0 r1) {
        return o(r0, r1);
    }

    public static /* synthetic */ RoomCreatorController k(com.yy.framework.core.m r0) {
        return y(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.creator.selecttemplate.a l(com.yy.framework.core.m r0) {
        return A(r0);
    }

    public static /* synthetic */ com.yy.hiyo.channel.creator.service.c m(com.yy.framework.core.m r0, c0 r1) {
        return q(r0, r1);
    }

    private final void n() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.creator.service.b.class, new f());
        return;
    }

    private static final com.yy.hiyo.channel.creator.service.b o(com.yy.framework.core.m r0, c0 r1) {
        return new Party3DSceneSelectService();
    }

    private final void p() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.creator.service.c.class, new j());
        return;
    }

    private static final com.yy.hiyo.channel.creator.service.c q(com.yy.framework.core.m r0, c0 r1) {
        return new RoomCreateService();
    }

    private final void r() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.creator.service.a.class, new i());
        return;
    }

    private static final com.yy.hiyo.channel.creator.service.a s(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.hiyo.channel.creator.seat.a();
    }

    private final void t() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.G, com.yy.appbase.a.d.N}, new int[]{com.yy.appbase.notify.a.I}, d.class, new g());
    }

    private static final d u(com.yy.framework.core.m r1) {
        return new d(r1);
    }

    private final void v() {
        int[] r0 = {b.a.a()};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.hiyo.channel.creator.sceneselect.b.class, new e());
    }

    private static final com.yy.hiyo.channel.creator.sceneselect.b w(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.channel.creator.sceneselect.b(r1);
    }

    private final void x() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.V, com.yy.appbase.a.d.d0, com.yy.appbase.a.d.y0, com.yy.appbase.a.d.D0, com.yy.appbase.a.d.J0, com.yy.appbase.a.d.K0, com.yy.appbase.a.d.L0, com.yy.appbase.a.d.M0, com.yy.appbase.a.d.N0, com.yy.appbase.a.d.X0, com.yy.appbase.a.d.i1, com.yy.hiyo.channel.cbase.d.C}, new int[]{com.yy.framework.core.e.k}, RoomCreatorController.class, new h());
    }

    private static final RoomCreatorController y(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new RoomCreatorController(r1);
    }

    private final void z() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.channel.cbase.d.B}, new int[]{com.yy.appbase.notify.a.x0}, com.yy.hiyo.channel.creator.selecttemplate.a.class, new k());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        x();
        p();
        v();
        n();
        r();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        t();
        z();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
    }
}
