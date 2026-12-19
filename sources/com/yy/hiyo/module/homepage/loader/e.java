package com.yy.hiyo.module.homepage.loader;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.module.homepage.guide.GameUserToChannelGuideController;
import com.yy.hiyo.module.homepage.newmain.data.BottomChannelPresenter;
import com.yy.hiyo.module.homepage.userremainactive.UserRemainActiveServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends com.yy.appbase.core.a {
    public e() {
    }

    public static /* synthetic */ com.yy.hiyo.home.base.d g(m r0, c0 r1) {
        return n(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.module.homepage.noactionuser.likeme.a h(m r0) {
        return p(r0);
    }

    public static /* synthetic */ GameUserToChannelGuideController i(m r0) {
        return l(r0);
    }

    public static /* synthetic */ com.yy.hiyo.mixmodule.base.a j(m r0, c0 r1) {
        return r(r0, r1);
    }

    private final void k() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.d.U}, new int[]{GameNotificationDef.GAME_RESULT, com.yy.framework.core.e.k, com.yy.appbase.notify.a.B}, GameUserToChannelGuideController.class, new d());
    }

    private static final GameUserToChannelGuideController l(m r1) {
        Intrinsics.e(r1);
        return new GameUserToChannelGuideController(r1);
    }

    private final void m() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.home.base.d.class, new a());
        return;
    }

    private static final com.yy.hiyo.home.base.d n(m r0, c0 r1) {
        return new com.yy.hiyo.service.a(r0);
    }

    private final void o() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_LIKE_ME_LIST}, null, com.yy.hiyo.module.homepage.noactionuser.likeme.a.class, new c());
    }

    private static final com.yy.hiyo.module.homepage.noactionuser.likeme.a p(m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.module.homepage.noactionuser.likeme.a(r1);
    }

    private final void q() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.mixmodule.base.a.class, new b());
        return;
    }

    private static final com.yy.hiyo.mixmodule.base.a r(m r1, c0 r2) {
        Intrinsics.checkNotNullExpressionValue(r1, "env");
        return new UserRemainActiveServiceImpl(r1);
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        k();
        m();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        BottomChannelPresenter.a.e();
        q();
        o();
    }
}
