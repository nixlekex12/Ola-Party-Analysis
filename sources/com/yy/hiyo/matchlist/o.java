package com.yy.hiyo.matchlist;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.matchlist.record.MatchRecordService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class o extends com.yy.appbase.core.a {
    public o() {
    }

    public static /* synthetic */ com.yy.hiyo.matchlistbase.tag.a g(com.yy.framework.core.m r0, c0 r1) {
        return t(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.matchlistbase.b h(com.yy.framework.core.m r0, c0 r1) {
        return p(r0, r1);
    }

    public static /* synthetic */ h i(com.yy.framework.core.m r0) {
        return x(r0);
    }

    public static /* synthetic */ com.yy.hiyo.matchlist.area.b j(com.yy.framework.core.m r0) {
        return v(r0);
    }

    public static /* synthetic */ com.yy.hiyo.matchlistbase.record.a k(com.yy.framework.core.m r0, c0 r1) {
        return r(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.matchlistbase.a l(com.yy.framework.core.m r0, c0 r1) {
        return n(r0, r1);
    }

    private final void m() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.matchlistbase.a.class, new n());
        return;
    }

    private static final com.yy.hiyo.matchlistbase.a n(com.yy.framework.core.m r0, c0 r1) {
        return new MaskMatchService();
    }

    private final void o() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.matchlistbase.b.class, new k());
        return;
    }

    private static final com.yy.hiyo.matchlistbase.b p(com.yy.framework.core.m r0, c0 r1) {
        return new MatchListService();
    }

    private final void q() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.matchlistbase.record.a.class, new i());
        return;
    }

    private static final com.yy.hiyo.matchlistbase.record.a r(com.yy.framework.core.m r0, c0 r1) {
        return new MatchRecordService();
    }

    private final void s() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.matchlistbase.tag.a.class, new l());
        return;
    }

    private static final com.yy.hiyo.matchlistbase.tag.a t(com.yy.framework.core.m r0, c0 r1) {
        return new x();
    }

    private final void u() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.o.d}, null, com.yy.hiyo.matchlist.area.b.class, new j());
    }

    private static final com.yy.hiyo.matchlist.area.b v(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.matchlist.area.b(r1);
    }

    private final void w() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.o.a, com.yy.appbase.a.o.c, com.yy.appbase.a.o.b}, null, h.class, new m());
    }

    private static final h x(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new h(r1);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        q();
        s();
        o();
        m();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        w();
        u();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        ((com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class)).m();
    }
}
