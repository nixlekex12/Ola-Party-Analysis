package com.yy.hiyo.gamelist;

import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.gamelist.desktopredpoint.r;
import com.yy.hiyo.gamelist.home.adapter.module.mygame.MyGameListController;
import com.yy.hiyo.gamelist.home.adapter.module.mygame.MyGameService;
import com.yy.hiyo.gamelist.home.tag.TagGamePageController;
import com.yy.hiyo.gamelist.main.gamelist.GameListUiService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class HomeGameModuleLoader extends com.yy.appbase.core.a {
    public HomeGameModuleLoader() {
    }

    private final void A() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.m.d}, null, com.yy.hiyo.gamelist.home.adapter.item.favourite.h.class, new i());
    }

    private static final com.yy.hiyo.gamelist.home.adapter.item.favourite.h B(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.gamelist.home.adapter.item.favourite.h(r1);
    }

    private final void C() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_HOME_COIN_GAME}, null, com.yy.hiyo.gamelist.home.adapter.item.coingame.b.class, new o());
    }

    private static final com.yy.hiyo.gamelist.home.adapter.item.coingame.b D(com.yy.framework.core.m r1) {
        return new com.yy.hiyo.gamelist.home.adapter.item.coingame.b(r1);
    }

    private final void E() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.gamelist.base.constants.b.c(), com.yy.hiyo.gamelist.base.constants.b.b()}, null, t.class, new g());
    }

    private static final t F(com.yy.framework.core.m r1) {
        return new t(r1);
    }

    private final void G() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_HOME_SUGGEST}, null, com.yy.hiyo.gamelist.home.presenter.suggestfriends.c.class, new p());
    }

    private static final com.yy.hiyo.gamelist.home.presenter.suggestfriends.c H(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.presenter.suggestfriends.c(r1);
    }

    private final void I() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_HOME_TOP_CHART}, null, com.yy.hiyo.gamelist.home.topchart.a.class, new q());
    }

    private static final com.yy.hiyo.gamelist.home.topchart.a J(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.topchart.a(r1);
    }

    private final void K() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_HOME_ITEM_ENTRANCE}, null, com.yy.hiyo.gamelist.home.adapter.item.more.a.class, new n());
    }

    private static final com.yy.hiyo.gamelist.home.adapter.item.more.a L(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.adapter.item.more.a(r1);
    }

    private final void M() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_MY_GAME_LIST_WINDOW}, null, MyGameListController.class, new c());
    }

    private static final MyGameListController N(com.yy.framework.core.m r1) {
        return new MyGameListController(r1);
    }

    private final void O() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.gamelist.base.service.mygame.a.class, new s());
        return;
    }

    private static final com.yy.hiyo.gamelist.base.service.mygame.a P(com.yy.framework.core.m r0, c0 r1) {
        return new MyGameService();
    }

    private final void Q() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.OPEN_QUICK_GAME, com.yy.framework.core.d.PLAY_SEARCH_RESULT_GAME}, null, com.yy.hiyo.gamelist.home.quickgame.c.class, new h());
    }

    private static final com.yy.hiyo.gamelist.home.quickgame.c R(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.quickgame.c(r1);
    }

    private final void S() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.m.e}, null, com.yy.hiyo.gamelist.home.roogamematch.f.class, new e());
    }

    private static final com.yy.hiyo.gamelist.home.roogamematch.f T(com.yy.framework.core.m r1) {
        Intrinsics.checkNotNullParameter(r1, "env");
        return new com.yy.hiyo.gamelist.home.roogamematch.f(r1);
    }

    private final void U() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.VIDEO_GAME_DOWNLOAD}, null, com.yy.hiyo.gamelist.home.videogame.a.class, new d());
    }

    private static final com.yy.hiyo.gamelist.home.videogame.a V(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.videogame.a(r1);
    }

    private final void W() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_VIDEO_PLAYER}, null, com.yy.hiyo.gamelist.home.videoplayer.d.class, new j());
    }

    private static final com.yy.hiyo.gamelist.home.videoplayer.d X(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new com.yy.hiyo.gamelist.home.videoplayer.d(r1);
    }

    public static /* synthetic */ void g() {
        y();
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.base.service.mygame.a h(com.yy.framework.core.m r0, c0 r1) {
        return P(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.topchart.a i(com.yy.framework.core.m r0) {
        return J(r0);
    }

    public static /* synthetic */ t j(com.yy.framework.core.m r0) {
        return F(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.videogame.a k(com.yy.framework.core.m r0) {
        return V(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.base.service.a l(com.yy.framework.core.m r0, c0 r1) {
        return w(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.coingame.b m(com.yy.framework.core.m r0) {
        return D(r0);
    }

    public static /* synthetic */ void n() {
        z();
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.quickgame.c o(com.yy.framework.core.m r0) {
        return R(r0);
    }

    public static /* synthetic */ MyGameListController p(com.yy.framework.core.m r0) {
        return N(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.roogamematch.f q(com.yy.framework.core.m r0) {
        return T(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.videoplayer.d r(com.yy.framework.core.m r0) {
        return X(r0);
    }

    public static /* synthetic */ TagGamePageController s(com.yy.framework.core.m r0) {
        return x(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.more.a t(com.yy.framework.core.m r0) {
        return L(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.presenter.suggestfriends.c u(com.yy.framework.core.m r0) {
        return H(r0);
    }

    public static /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.favourite.h v(com.yy.framework.core.m r0) {
        return B(r0);
    }

    private static final com.yy.hiyo.gamelist.base.service.a w(com.yy.framework.core.m r1, c0 r2) {
        Intrinsics.checkNotNullParameter(r1, "env");
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 1>");
        return new GameListUiService(r1);
    }

    private static final TagGamePageController x(com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "environment");
        return new TagGamePageController(r2);
    }

    private static final void y() {
        if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).J(true);
    L6:
        r.i().l();
        return;
    L5:
        com.yy.appbase.kvomodule.e.a(new f());
        goto L6
    }

    private static final void z() {
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).J(true);
    }

    @Override // com.yy.appbase.core.a
    public void afterEnvInit() {
        super.afterEnvInit();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L6;
        r0.a(com.yy.hiyo.gamelist.base.service.a.class, new k());
        r0.c(z.b(com.yy.hiyo.gamelist.base.service.b.class), HomeGameModuleLoader$afterEnvInit$1$2.INSTANCE);
        r0.c(z.b(com.yy.hiyo.newhome.v5.a.class), HomeGameModuleLoader$afterEnvInit$1$3.INSTANCE);
        r0.c(z.b(com.yy.hiyo.gamelist.home.adapter.module.recommend.b.class), HomeGameModuleLoader$afterEnvInit$1$4.INSTANCE);
        r0.c(z.b(com.yy.hiyo.gamelist.base.service.gamegrowth.b.class), HomeGameModuleLoader$afterEnvInit$1$5.INSTANCE);
        return;
    }

    @Override // com.yy.appbase.core.d
    public void afterStartup() {
        super.afterStartup();
        M();
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        super.afterStartupFiveSecond();
        A();
        Q();
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.appbase.a.m.a, com.yy.appbase.a.m.b, com.yy.appbase.a.m.c}, null, TagGamePageController.class, new l());
        S();
        E();
        u.W(new m());
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L9;
        com.yy.hiyo.gamelist.base.service.b.a.b((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class), null, 1, null);
        return;
    }

    @Override // com.yy.appbase.core.e
    public void afterStartupOneSecond() {
        super.afterStartupOneSecond();
        O();
        ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.gamegrowth.b.class);
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupThreeSecond() {
        super.afterStartupThreeSecond();
        W();
        K();
        C();
        U();
        I();
        G();
    }
}
