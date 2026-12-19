package com.yy.hiyo.gamelist.main.gamelist;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.pagechange.PageStateReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.u;
import com.yy.base.g;
import com.yy.base.sword.SwordHelper;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.base.bean.e;
import com.yy.hiyo.gamelist.home.HomeMainControllerNew;
import com.yy.hiyo.gamelist.home.data.HomeMainModelCenter;
import com.yy.hiyo.gamelist.home.presenter.GameListSyncPresenter;
import com.yy.hiyo.gamelist.home.presenter.d;
import com.yy.hiyo.gamelist.home.s;
import com.yy.hiyo.newchannellist.TabType;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameListUiService implements com.yy.hiyo.gamelist.base.service.a, IHomeTabModule {

    @NotNull
    private final HomeMainControllerNew a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;
    private boolean d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final IHomeTabModule.TabStatus g;

    @NotNull
    private final j h;

    public GameListUiService(@NotNull final m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        this.a = new HomeMainControllerNew(r4);
        this.b = k.b(new GameListUiService$mGameListSyncPresenter$2(r4));
        this.c = k.b(new GameListUiService$mLocationPresenter$2(r4));
        this.d = true;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = new IHomeTabModule.TabStatus(HomeNaviType.GAME, null, 2, null);
        this.h = k.b(GameListUiService$canReleasePage$2.INSTANCE);
    }

    public static /* synthetic */ boolean b() {
        return p();
    }

    public static /* synthetic */ void c(GameListUiService r0, ViewGroup r1) {
        q(r0, r1);
    }

    private final boolean d() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    private final GameListSyncPresenter e() {
        return (GameListSyncPresenter) this.b.getValue();
    }

    private final d f() {
        return (d) this.c.getValue();
    }

    private final s h() {
        if (this.a.getMainContainer() != null) goto L5;
        this.a.initView();
    L5:
        s r0 = this.a.getMainContainer();
        Intrinsics.checkNotNullExpressionValue(r0, "pageController.mainContainer");
        return r0;
    }

    private final void n(boolean r5) {
        com.yy.base.logger.m.l("HomeGameTab.GameListUiService", "onShow isFirstShow " + this.d + ", background " + r5, new Object[0]);
        i.C("HomePage");
        PageStateReportService.a.j("HomePage");
        HomeMainControllerNew r0 = this.a;
        if (this.d == false) goto L5;
    L8:
        com.yy.base.logger.m.l("HomeGameTab.GameListUiService", "onShow initView, " + r0.getMainContainer(), new Object[0]);
        if (r0.getMainContainer() != null) goto L11;
        r0.initView();
    L11:
        r0.setClickIntercept(new a());
        r0.onHomeWindowFirstShow();
    L12:
        this.d = false;
        return;
    L5:
        if (r0.getMainContainer() == null) goto L8;
        r0.onHomeMainShown(this.d, r5);
        goto L12
    }

    private static final boolean p() {
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), TabType.HOT, null, 2, null);
        return false;
    }

    private static final void q(GameListUiService r3, ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("GameListService", "release", new Object[0]);
        r3.f.a();
        r3.a.release();
        com.yy.hiyo.gamelist.home.adapter.b.A();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getParent() != null) goto L7;
        return;
    L7:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r5 = r4.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r5).removeView(r4);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void TA(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        this.a.scrollToTargetGame(r2);
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void cl(@NotNull GameInfo r2, @NotNull GameExtraInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "extraInfo");
        this.a.startGame(r2.gid, r3);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void gb(@NotNull com.yy.hiyo.gamelist.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.a.showGameCollectPanel(r2);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.g;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        ViewGroup r3 = h().getContainer();
        Intrinsics.checkNotNullExpressionValue(r3, "getPageContainer().container");
        return r3;
    }

    public void i(@Nullable View r1) {
        IHomeTabModule.a.b(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    @NotNull
    public IHomeTabModule k() {
        return this;
    }

    public void l(@Nullable View r1) {
        IHomeTabModule.a.c(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void nx(@NotNull com.yy.hiyo.gamelist.base.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        HomeMainModelCenter.INSTANCE.requestHomeDataWithDeepLink(r2);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return IHomeTabModule.a.d(this);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
        IHomeTabModule.a.e(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r5) {
        this.a.onHomeMainHidden();
        SwordHelper.detachViewLevelAndOverDraw(this.a.getMainContainer().getContainer());
        e().b();
        f().h();
        this.a.onTabHide(r5);
        i(this.a.getMainContainer().getContainer());
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (this.a.getMainContainer() == null) goto L11;
        s r6 = this.a.getMainContainer();
        Intrinsics.e(r6);
        if (r6.getContainer() == null) goto L12;
        u r2 = u.a;
        ViewGroup r3 = this.a.getMainContainer().getContainer();
        Intrinsics.e(r3);
        com.yy.base.logger.m.l("GameListPage", "onTabHide views:%d", new Object[]{Integer.valueOf(r2.C(r3, true))});
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r3) {
        n(!g.t);
        s r0 = this.a.getMainContainer();
        if (r0 == null) goto L5;
        ViewGroup r1 = r0.getContainer();
    L6:
        SwordHelper.checkViewLevelAndOverDraw(r1, "HomeGame");
        SwordHelper.updateVisibleWindow("HomeGame");
        e().c();
        f().i();
        this.a.onTabShow(r3);
        l(this.a.getMainContainer().getContainer());
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        if (d() == false) goto L10;
        s r0 = this.a.getMainContainer();
        if (r0 == null) goto L7;
        final ViewGroup r1 = r0.getContainer();
    L8:
        Runnable r2 = new b(this, r1);
        u.a.x("GameListPage", r2, r1, true);
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void uo(@NotNull e r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("HomeGameTab.GameListUiService", "toGameListPage " + r5, new Object[0]);
        if (r5.i() == true) goto L5;
    L10:
        com.yy.hiyo.newhome.v5.d r0 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.newhome.v5.d.a.e(r0, null, 1, null);
    L13:
        this.a.openGameList(r5);
        return;
    L5:
        if (CommonExtensionsKt.k(r5.c()) == false) goto L10;
        this.a.setOpenGameListParam(r5);
        com.yy.hiyo.gamelist.base.bean.b r1 = new com.yy.hiyo.gamelist.base.bean.b();
        r1.b(r5.c());
        nx(r1);
        com.yy.hiyo.newhome.v5.d r6 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r6 == null) goto L15;
        com.yy.hiyo.newhome.v5.d.a.e(r6, null, 1, null);
        return;
    }

    @Override // com.yy.hiyo.gamelist.base.service.a
    public void vL(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        this.a.handleJumpMainPage(r2);
    }
}
