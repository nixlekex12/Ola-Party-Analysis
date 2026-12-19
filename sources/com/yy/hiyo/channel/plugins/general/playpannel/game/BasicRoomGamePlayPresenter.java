package com.yy.hiyo.channel.plugins.general.playpannel.game;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomMvp$Type;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import com.yy.hiyo.channel.plugins.general.playpannel.BasicAssistGameRoomPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class BasicRoomGamePlayPresenter extends AbsPluginPresenter {

    @NotNull
    public static final a q = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b l;
    private boolean m;
    private boolean n;
    private int o;

    @NotNull
    private final b p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ BasicRoomGamePlayPresenter a;

        b(BasicRoomGamePlayPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void h(BasicRoomGamePlayPresenter r0, BaseRoomGameContext r1) {
            i(r0, r1);
        }

        private static final void i(BasicRoomGamePlayPresenter r1, BaseRoomGameContext r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            BasicRoomGamePlayPresenter.zf(r1, BasicRoomGamePlayPresenter.xf(r1) + 1);
            BasicRoomGamePlayPresenter.yf(r1, r2);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(@Nullable j r6, int r7) {
            super.onPlayGameFinish(r6, r7);
            final BaseRoomGameContext r0 = this.a.getChannel().W2().B6();
            boolean r2 = false;
            m.l("BasicRoomGamePlayPresenter", "on play game finish, context:" + r6 + ", type:" + r7 + ", mCurrentRetryCount:" + BasicRoomGamePlayPresenter.xf(this.a), new Object[0]);
            if (r7 != 2) goto L24;
            String r8 = null;
            if (r6 == null) goto L9;
            GameInfo r9 = r6.getGameInfo();
            if (r9 == null) goto L9;
            String r10 = r9.gid;
        L10:
            if (r0 == null) goto L13;
            r8 = r0.getGameId();
        L13:
            if (Intrinsics.c(r10, r8) == true) goto L15;
            return;
        L15:
            if (r0 != null) goto L17;
        L19:
            if (r2 == true) goto L21;
            return;
        L21:
            if (BasicRoomGamePlayPresenter.xf(this.a) > 3) goto L27;
            final BasicRoomGamePlayPresenter r11 = this.a;
            u.X(new e(r11, r0), 200);
            return;
        L27:
            return;
        L17:
            if (r0.getGamePlaying() != true) goto L19;
            r2 = true;
        L9:
            r10 = null;
            goto L10
        }
    }

    static {
        q = new a(null);
    }

    public BasicRoomGamePlayPresenter() {
        this.m = true;
        this.p = new b(this);
    }

    private final void Af(String r8) {
        BaseRoomGameContext r0 = getChannel().W2().B6();
        if (r0 == null) goto L5;
        boolean r2 = r0.getGamePlaying();
    L6:
        if (r0 == null) goto L9;
        String r3 = r0.getGameId();
        if (r3 == null) goto L9;
    L10:
        GameInfo r4 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r3);
        m.l("BasicRoomGamePlayPresenter", "checkAutoStartGame finsih:" + r8 + ", gid:" + r3 + ", playing:" + r2, new Object[0]);
        if (r0 == null) goto L20;
        if (r4 == null) goto L21;
        if (r2 == true) goto L15;
        return;
    L15:
        if (Intrinsics.c(r3, r8) == true) goto L17;
        return;
    L17:
        if (p1.G(r3) == false) goto L24;
        Hf(r4, r0);
        return;
    L24:
        return;
    L21:
        return;
    L20:
        return;
    L9:
        r3 = "";
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    private final SharedPreferences Bf() {
        long r0 = com.yy.appbase.account.b.n();
        g1 r2 = g1.a;
        Context r3 = g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r2.e(r3, "GAME_GUIDE" + r0, 0);
    }

    private final void Df(BaseRoomGameContext r8) {
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r1 = this.l;
        if (r1 == null) goto L7;
        YYFrameLayout r2 = r1.getMGameViewContainer();
        if (r2 == null) goto L7;
        k.Z(r2);
    L7:
        GameInfo r3 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r8.getGameId());
        if (r3 == null) goto L25;
        boolean r4 = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r3);
        m.l("BasicRoomGamePlayPresenter", "onStartGame valid:" + r4, new Object[0]);
        if (r4 == false) goto L15;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = this.l;
        if (r0 == null) goto L14;
        r0.v3(false);
    L14:
        Hf(r3, r8);
        return;
    L15:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r9 = this.l;
        if (r9 == null) goto L18;
        r9.v3(true);
    L18:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r10 = this.l;
        if (r10 == null) goto L21;
        r10.w3(r3);
    L21:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r11 = this.l;
        if (r11 == null) goto L24;
        r11.y3(0);
    L24:
        com.yy.base.event.kvo.a.c(r3.downloadInfo, this);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Wf(r3, GameDownloadInfo.DownloadType.no_pause);
        return;
    L25:
        m.d("BasicRoomGamePlayPresenter", "onStartGame game info null!!!", new Object[0]);
    }

    private final void Ef(final Runnable r5) {
        m.d("BasicRoomGamePlayPresenter", "onStopGame isDestroyed:" + isDestroyed(), new Object[0]);
        if (isDestroyed() == false) goto L7;
        if (r5 == null) goto L9;
        r5.run();
        return;
    L9:
        return;
    L7:
        this.o = 0;
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).exitGame(new com.yy.hiyo.channel.plugins.general.playpannel.game.a(this, r5));
    }

    static /* synthetic */ void Ff(BasicRoomGamePlayPresenter r0, Runnable r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.Ef(r1);
    }

    private static final void Gf(BasicRoomGamePlayPresenter r1, Runnable r2, GameInfo r3, j r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = r1.l;
        if (r0 == null) goto L7;
        YYFrameLayout r5 = r0.getMGameViewContainer();
        if (r5 == null) goto L7;
        k.K(r5);
    L7:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r6 = r1.l;
        if (r6 == null) goto L12;
        YYFrameLayout r7 = r6.getMGameViewContainer();
        if (r7 == null) goto L12;
        r7.removeAllViews();
    L12:
        m.l("BasicRoomGamePlayPresenter", "exitGame game:" + r3 + ", context:" + r4 + ", runnable:" + r2, new Object[0]);
        if (r2 == null) goto L16;
        r2.run();
        return;
    }

    private final void Hf(GameInfo r8, BaseRoomGameContext r9) {
        if (((f) ServiceManagerProxy.getService(f.class)).Nl(r8) == false) goto L5;
    L9:
        m.l("BasicRoomGamePlayPresenter", "!!!game has playing:" + r8 + ", BaseRoomGameContext:" + isDestroyed(), new Object[0]);
        return;
    L5:
        if (isDestroyed() == true) goto L9;
        IGamePlayPresenter r1 = (IGamePlayPresenter) getPresenter(IGamePlayPresenter.class);
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = this.l;
        Intrinsics.e(r0);
        r1.startGame(r0.getMGameViewContainer(), r8, e(), r9.getGameJoinCtx(), "ChannelWindow");
    }

    private static final void Jf(BasicRoomGamePlayPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("BasicRoomGamePlayPresenter", "startGamePreCheck work!!!", new Object[0]);
        if (r4.getChannel().T2().W8() == false) goto L6;
        m.l("BasicRoomGamePlayPresenter", "startGamePreCheck stand up start", new Object[0]);
        r4.getChannel().T2().Yb(new c());
    L6:
        if (((f) ServiceManagerProxy.getService(f.class)).isPlaying() == false) goto L9;
        m.l("BasicRoomGamePlayPresenter", "startGamePreCheck leave current game", new Object[0]);
        r4.n = true;
        r4.Ef(new d());
        return;
    }

    private static final void Kf(Boolean r2) {
        m.l("BasicRoomGamePlayPresenter", "startGamePreCheck stand up success:" + r2, new Object[0]);
    }

    private static final void Lf() {
        m.l("BasicRoomGamePlayPresenter", "startGamePreCheck leave current !!!", new Object[0]);
    }

    private final void Mf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        BaseRoomGameContext r1 = getChannel().W2().B6();
        boolean r2 = getChannel().t3().O(com.yy.appbase.account.b.n());
        StringBuilder r3 = new StringBuilder();
        r3.append("updateGameEntry playing:");
        if (r1 == null) goto L8;
        Boolean r4 = Boolean.valueOf(r1.getGamePlaying());
    L9:
        r3.append(r4);
        r3.append(", ownerOrMaster:");
        r3.append(r2);
        m.l("BasicRoomGamePlayPresenter", r3.toString(), new Object[0]);
        if (r2 == false) goto L22;
        boolean r5 = true;
        if (r1 != null) goto L14;
    L16:
        r5 = false;
    L17:
        if (r5 == false) goto L21;
        ((BasicBottomPresenter) getPresenter(BasicBottomPresenter.class)).Ii(BottomMvp$Type.CLOSE);
        if (this.m == false) goto L25;
        this.m = false;
        Bf().edit().putBoolean("first_open_game", false).apply();
        ((BasicBottomPresenter) getPresenter(BasicBottomPresenter.class)).Pj();
        return;
    L25:
        return;
    L21:
        BasicBottomPresenter r0 = (BasicBottomPresenter) getPresenter(BasicBottomPresenter.class);
        BottomMvp$Type r6 = BottomMvp$Type.PLAY;
    L23:
        r0.Ii(r6);
        return;
    L14:
        if (r1.getGamePlaying() != true) goto L16;
    L22:
        r0 = (BasicBottomPresenter) getPresenter(BasicBottomPresenter.class);
        r6 = BottomMvp$Type.HIDE;
        goto L23
    L8:
        r4 = null;
        goto L9
    }

    public static /* synthetic */ void tf(BasicRoomGamePlayPresenter r0) {
        Jf(r0);
    }

    public static /* synthetic */ void uf(BasicRoomGamePlayPresenter r0, Runnable r1, GameInfo r2, j r3) {
        Gf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void vf() {
        Lf();
    }

    public static /* synthetic */ void wf(Boolean r0) {
        Kf(r0);
    }

    public static final /* synthetic */ int xf(BasicRoomGamePlayPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ void yf(BasicRoomGamePlayPresenter r0, BaseRoomGameContext r1) {
        r0.Df(r1);
    }

    public static final /* synthetic */ void zf(BasicRoomGamePlayPresenter r0, int r1) {
        r0.o = r1;
    }

    public final boolean Cf(@NotNull Runnable r6) {
        Intrinsics.checkNotNullParameter(r6, "runnable");
        boolean r0 = ((f) ServiceManagerProxy.getService(f.class)).isPlaying();
        m.l("BasicRoomGamePlayPresenter", "handleBack playing:" + r0, new Object[0]);
        if (r0 == false) goto L6;
        Ef(r6);
        return true;
    L6:
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        super.Fc(r4, r5);
        BaseRoomGameContext r6 = getChannel().W2().B6();
        m.l("BasicRoomGamePlayPresenter", "onPageAttach isReAttach:" + r5 + ", data:" + r6, new Object[0]);
        if (r5 == false) goto L9;
        if (r6 != null) goto L6;
        return;
    L6:
        if (r6.getGamePlaying() == false) goto L11;
        Df(r6);
        return;
    L11:
        return;
    }

    public final void If(@NotNull com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r2) {
        Intrinsics.checkNotNullParameter(r2, "mGameView");
        this.l = r2;
        ((BasicAssistGameRoomPresenter) getPresenter(BasicAssistGameRoomPresenter.class)).zg(r2.getMGameViewContainer());
        BaseRoomGameContext r3 = getChannel().W2().B6();
        if (r3 == null) goto L5;
        com.yy.base.event.kvo.a.a(r3, this, "onGamePlay");
    L5:
        getChannel().t3().Na(this);
        ((GameLobbyPresenter) getPresenter(GameLobbyPresenter.class)).eg(new com.yy.hiyo.channel.plugins.general.playpannel.game.b(this));
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        this.m = Bf().getBoolean("first_open_game", true);
        ((f) ServiceManagerProxy.getService(f.class)).registerGameLifecycle(this.p);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.event.kvo.e r0 = getChannel().W2().B6();
        if (r0 != null) goto L6;
        r0 = new com.yy.base.event.kvo.e();
    L6:
        com.yy.base.event.kvo.a.h(r0, this, "onGamePlay");
        getChannel().t3().n2(this);
        ((f) ServiceManagerProxy.getService(f.class)).unRegisterGameLifecycle(this.p);
    }

    @KvoMethodAnnotation(name = "game_playing", sourceClass = BaseRoomGameContext.class, thread = 1)
    public final void onGamePlay(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.checkNotNullExpressionValue(r5, "event.source<BaseRoomGameContext>()");
        BaseRoomGameContext r6 = (BaseRoomGameContext) r5;
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        m.l("BasicRoomGamePlayPresenter", "onGamePlay " + r6.getGamePlaying(), new Object[0]);
        if (r6.getGamePlaying() == false) goto L8;
        Df(r6);
    L9:
        Mf();
        return;
    L8:
        Ff(this, null, 1, null);
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        m.l("BasicRoomGamePlayPresenter", "onMyRoleChanged channelId:" + r3 + ", cur:" + getChannel().e() + ", newRoleType:" + r4, new Object[0]);
        if (Intrinsics.c(r3, getChannel().e()) == true) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L10;
        Mf();
        return;
    }

    @Keep
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onPageShow() {
        BaseRoomGameContext r0 = getChannel().W2().B6();
        StringBuilder r1 = new StringBuilder();
        r1.append("onPageShow needResumeGame:");
        r1.append(this.n);
        r1.append(", playing:");
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.getGamePlaying());
    L6:
        r1.append(r2);
        m.l("BasicRoomGamePlayPresenter", r1.toString(), new Object[0]);
        if (this.n == false) goto L13;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.getGamePlaying() == false) goto L15;
        this.n = false;
        Df(r0);
        return;
    L15:
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class)
    public final void onState(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        if (r5.getState() != GameDownloadInfo.DownloadState.download_finish) goto L9;
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = this.l;
        if (r0 == null) goto L7;
        r0.v3(false);
    L7:
        com.yy.base.event.kvo.a.e(r5, this);
        String r6 = r5.gameId;
        Intrinsics.checkNotNullExpressionValue(r6, "info.gameId");
        Af(r6);
        return;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class)
    public final void onUpdateProgress(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "event.source()");
        GameDownloadInfo r8 = (GameDownloadInfo) r7;
        if (r8.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.general.playpannel.panelinnerview.b r0 = this.l;
        if (r0 == null) goto L9;
        r0.y3((int) ((r8.getProgress() * ((long) 100)) / r8.getTotalBytes()));
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void pf() {
        super.pf();
        m.l("BasicRoomGamePlayPresenter", "reload game!!!", new Object[0]);
    }
}
