package com.yy.hiyo.gamelist.home;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.listener.HomeGameInfoListener;
import com.yy.hiyo.gamelist.home.presenter.JumpGameCategoryPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class HomeDialogCallbackWrap {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final HomeGameStartController b;

    @Nullable
    private final p c;

    @Nullable
    private BasicGameInfo d;

    @Nullable
    private GameInfo e;

    public static final class a extends HomeGameStartController.d {
        final /* synthetic */ HomeDialogCallbackWrap b;

        a(HomeDialogCallbackWrap r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.HomeGameStartController.d, com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadBegin(@NotNull BasicGameInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            HomeDialogCallbackWrap.e(this.b, r3);
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L8;
            IGameService r1 = (IGameService) r0.U(IGameService.class);
            if (r1 == null) goto L9;
            r1.SD(r3.getGid());
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.gamelist.home.HomeGameStartController.d, com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadError(@NotNull BasicGameInfo r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "gameInfo");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            super.onDownloadError(r2, r3, r4);
            HomeDialogCallbackWrap.d(this.b, r2, r3, r4);
            this.b.f(r2, false);
        }

        @Override // com.yy.hiyo.gamelist.home.HomeGameStartController.d, com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadSucceed(@NotNull BasicGameInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            super.onDownloadSucceed(r3);
            this.b.f(r3, false);
        }
    }

    public HomeDialogCallbackWrap(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull HomeGameStartController r3, @Nullable p r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "mGameStartController");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static /* synthetic */ void a(HomeDialogCallbackWrap r0, String r1, GameExtraInfo r2, Ref$BooleanRef r3) {
        p(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(HomeDialogCallbackWrap r0, String r1, GameExtraInfo r2, GameInfo r3) {
        o(r0, r1, r2, r3);
    }

    public static final /* synthetic */ GameInfo c(HomeDialogCallbackWrap r0) {
        return r0.e;
    }

    public static final /* synthetic */ void d(HomeDialogCallbackWrap r0, BasicGameInfo r1, int r2, String r3) {
        r0.h(r1, r2, r3);
    }

    public static final /* synthetic */ void e(HomeDialogCallbackWrap r0, BasicGameInfo r1) {
        r0.d = r1;
    }

    private final void h(BasicGameInfo r5, int r6, String r7) {
        com.yy.base.logger.m.d("HomeDialogCallbackWrap", "onDownloadError info: %s, url: %s, errorCode: %s, errorInfo: %s", new Object[]{r5.getGid(), r5.getModulerUrl(), Integer.valueOf(r6), r7});
        BasicGameInfo r8 = this.d;
        if (r8 == null) goto L5;
        String r9 = r8.getGid();
    L7:
        if (Intrinsics.c(r9, r5.getGid()) == true) goto L9;
        return;
    L9:
        if (r6 != 101) goto L11;
        int r10 = R.string.storage_no_enough;
    L12:
        com.yy.appbase.ui.toast.h.c(x0.k(r10), 1);
        this.d = null;
        return;
    L11:
        r10 = R.string.download_game_fail;
        goto L12
    L5:
        r9 = null;
        goto L7
    }

    private static final void o(final HomeDialogCallbackWrap r5, final String r6, final GameExtraInfo r7, GameInfo r8) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r5.e = r8;
        boolean r0 = false;
        if (r8 != null) goto L5;
        com.yy.base.logger.m.d("HomeDialogCallbackWrap", "joinGame game info is not exist, gid: %s", new Object[]{r6});
        return;
    L5:
        IGameService r9 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        GameInfo r2 = r5.e;
        Intrinsics.e(r2);
        if (r9.ry(r2) == true) goto L11;
        GameInfo r10 = r5.e;
        Intrinsics.e(r10);
        if (r10.isFull() == true) goto L18;
        GameInfo r11 = r5.e;
        Intrinsics.e(r11);
        if (r11.isFixing() == false) goto L11;
    L18:
        boolean r12 = false;
    L19:
        final Ref$BooleanRef r3 = new Ref$BooleanRef();
        if (r12 == false) goto L30;
        p r4 = r5.c;
        if (r4 != null) goto L24;
    L26:
        if (r0 == false) goto L28;
        long r13 = 1000;
    L29:
        com.yy.base.taskexecutor.u.X(new i(r5, r6, r7, r3), r13);
        goto L30
    L28:
        r13 = 50;
        goto L29
    L24:
        if (r4.b() != true) goto L26;
        r0 = true;
    L30:
        if (r7 != null) goto L32;
    L33:
        r3.element = true;
        if (r12 == true) goto L39;
        r5.m(r5.e, r7);
        return;
    L39:
        return;
    L32:
        if (r7.isCheckStartGame() == true) goto L33;
        return;
    L11:
        if (r7 != null) goto L13;
    L15:
        boolean r14 = false;
    L16:
        if (r14 == false) goto L18;
        r12 = true;
        goto L19
    L13:
        if (r7.isScrollTo() != true) goto L15;
        r14 = true;
        goto L16
    }

    private static final void p(final HomeDialogCallbackWrap r2, String r3, final GameExtraInfo r4, final Ref$BooleanRef r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$needStartGame");
        if (r2.l(r3) == true) goto L8;
        JumpGameCategoryPresenter r0 = (JumpGameCategoryPresenter) r2.a.getPresenter(JumpGameCategoryPresenter.class);
        if (r0 == null) goto L11;
        r0.cf(r3, r4, new HomeDialogCallbackWrap$startGame$1$1$1(r5, r2, r4));
        return;
    L11:
        return;
    L8:
        if (r5.element == false) goto L13;
        r2.m(r2.e, r4);
        return;
    }

    private final void q(String r7, com.yy.base.callback.a<GameInfo> r8) {
        new HomeGameInfoListener(this.a, r7, 4000, true, r8);
    }

    protected final void f(@Nullable BasicGameInfo r2, boolean r3) {
        if (r3 == true) goto L13;
        BasicGameInfo r4 = this.d;
        if (r4 == null) goto L7;
        String r5 = r4.getGid();
    L8:
        if (r2 == null) goto L10;
        String r6 = r2.getGid();
    L12:
        if (Intrinsics.c(r5, r6) == true) goto L13;
        return;
    L10:
        r6 = null;
        goto L12
    L7:
        r5 = null;
    L13:
        this.d = null;
    }

    protected final void g(boolean r2) {
        f(this.d, r2);
    }

    public final void i(@Nullable GameInfo r3, @Nullable GameExtraInfo r4, boolean r5) {
        HomeGameStartController r0 = this.b;
        if (r4 != null) goto L5;
        r4 = new GameExtraInfo();
    L5:
        r0.ZO(r3, r4, r5, new a(this));
    }

    public final void j(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        Object r4 = r3.obj;
        if ((r4 instanceof GameInfo) == false) goto L5;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        f((GameInfo) r4, true);
        return;
    L5:
        g(true);
    }

    public final void k() {
        f(this.d, false);
    }

    public final boolean l(@Nullable String r2) {
        p r0 = this.c;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.a(r2);
    }

    public final void m(@Nullable GameInfo r5, @Nullable GameExtraInfo r6) {
        com.yy.base.logger.m.l("HomeDialogCallbackWrap", "startGame info: %s", new Object[]{r5});
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.str_network_not_capable), 0);
        return;
    L6:
        if (r5 != null) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.e(r5.getGid()) == true) goto L14;
        if (r6 != null) goto L11;
        r6 = new GameExtraInfo();
    L11:
        i(r5, r6, false);
        return;
    }

    public final void n(@Nullable final String r2, @Nullable final GameExtraInfo r3) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class) == null) goto L8;
        if (r2 == null) goto L8;
        q(r2, new h(this, r2, r3));
        return;
    L8:
        com.yy.base.logger.m.d("HomeDialogCallbackWrap", "startGame service is null gid: %s", new Object[]{r2});
    }
}
