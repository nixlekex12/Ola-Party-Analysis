package com.yy.hiyo.videorecord;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.video.VideoPlayerService;

/* JADX INFO: loaded from: classes9.dex */
public class i0 extends com.yy.appbase.core.a {
    public i0() {
    }

    public static /* synthetic */ u g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return m(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.videoprocess.b h(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return n(r0, r1);
    }

    public static /* synthetic */ s i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return l(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.video.base.a j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return k(r0, r1);
    }

    private static /* synthetic */ com.yy.hiyo.video.base.a k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new VideoPlayerService();
    }

    private static /* synthetic */ s l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new j0();
    }

    private static /* synthetic */ u m(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new VideoRecordService();
    }

    private static /* synthetic */ com.yy.hiyo.videoprocess.b n(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new com.yy.hiyo.videoprocess.d();
    }

    private void o() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.N, com.yy.appbase.a.O}, null, com.yy.hiyo.record.imageedit.a.class, new d0());
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.S, com.yy.appbase.a.T}, null, com.yy.hiyo.record.imagecrop.a.class, new e0());
    }

    private void p() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.G, com.yy.appbase.a.I, com.yy.appbase.a.f870J}, new int[]{com.yy.framework.core.e.q}, com.yy.hiyo.record.record.a.class, new f0());
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.H}, null, com.yy.hiyo.record.videoedit.a.class, new g0());
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.L, com.yy.appbase.a.M}, null, com.yy.hiyo.record.common.mtv.musiclib.search.a.class, new h0());
    }

    private void q() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.A, com.yy.appbase.a.B, com.yy.appbase.a.C, com.yy.appbase.a.D}, null, com.yy.hiyo.videorecord.video.e.class, new y());
    }

    private void r() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.w, com.yy.appbase.a.x}, null, n0.class, new c0());
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        ServiceManagerProxy.d().a(com.yy.hiyo.video.base.a.class, new a0());
        ServiceManagerProxy.d().a(s.class, new b0());
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        if (com.yy.base.g.a() <= 1) goto L6;
        com.yy.hiyo.videorecord.video.common.impl.g.c();
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        r();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupTenSecond() {
        com.yy.hiyo.record.common.music.b0.a.n();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        q();
        p();
        o();
        ServiceManagerProxy.d().a(u.class, new x());
        ServiceManagerProxy.d().a(com.yy.hiyo.videoprocess.b.class, new z());
    }
}
