package com.yy.hiyo.component.publicscreen;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.component.publicscreen.model.SimpleMsgModel;
import com.yy.hiyo.component.publicscreen.reply.ReplyDetailService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends com.yy.appbase.core.d {
    public p() {
    }

    public static /* synthetic */ com.yy.hiyo.component.publicscreen.model.a g(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return l(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.component.publicscreen.reply.d h(com.yy.framework.core.m r0) {
        return n(r0);
    }

    public static /* synthetic */ com.yy.hiyo.component.publicscreen.reply.b i(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return p(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.c j(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return k(r0, r1);
    }

    private static final com.yy.hiyo.channel.cbase.publicscreen.c k(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new PublicScreenScreenService();
    }

    private static final com.yy.hiyo.component.publicscreen.model.a l(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new SimpleMsgModel();
    }

    private final void m() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.Y0}, null, com.yy.hiyo.component.publicscreen.reply.d.class, new m());
    }

    private static final com.yy.hiyo.component.publicscreen.reply.d n(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.component.publicscreen.reply.d(r1);
    }

    private final void o() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.component.publicscreen.reply.b.class, new l());
        return;
    }

    private static final com.yy.hiyo.component.publicscreen.reply.b p(com.yy.framework.core.m r0, com.yy.appbase.service.c0 r1) {
        return new ReplyDetailService();
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.channel.cbase.publicscreen.c.class, new n());
        r0.a(com.yy.hiyo.component.publicscreen.model.a.class, new o());
        return;
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        m();
        o();
    }
}
