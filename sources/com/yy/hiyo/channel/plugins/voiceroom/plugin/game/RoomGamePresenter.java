package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.graphics.Point;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameAvatorLocationBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameMvp;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class RoomGamePresenter extends AbsPluginPresenter implements com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q>, com.yy.hiyo.channel.component.profile.profilecard.base.r {
    androidx.lifecycle.u<GameAvatorLocationBean> A;
    private final com.yy.hiyo.game.service.protocol.a B;
    private com.yy.base.callback.a<Boolean> C;
    private final com.yy.hiyo.channel.cbase.context.pagelifecycle.b D;
    androidx.lifecycle.u<Boolean> E;
    androidx.lifecycle.u<Map<Long, FacePoint>> F;
    androidx.lifecycle.u<Map<Long, FacePoint>> G;
    private int l;
    private GameMvp.IPresenter m;
    private boolean n;
    private w0 o;
    private androidx.lifecycle.t<List<GameAvatorLocationBean>> p;
    private final androidx.lifecycle.t<Map<Long, FacePoint>> q;
    private final Map<Long, FacePoint> r;
    private androidx.lifecycle.u<CocoViewBean> s;
    private boolean t;
    public RoomGameContainer u;
    private j1 v;
    private com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a w;
    private boolean x;
    androidx.lifecycle.u<List<GameAvatorLocationBean>> y;
    private YYFrameLayout z;

    class a implements com.yy.hiyo.channel.plugins.voiceroom.common.game.a {
        int a;
        final /* synthetic */ RoomGamePresenter b;

        a(RoomGamePresenter r1) {
            this.b = r1;
        }

        public static /* synthetic */ void d(Boolean r0) {
            e(r0);
        }

        private static /* synthetic */ void e(Boolean r2) {
            com.yy.base.logger.m.l("RoomGamePresenter", "startPlay onResponse %b", new Object[]{r2});
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void a(@NonNull GameInfo r1, long r2, long r4) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            int r3 = (int) (((r4 * 1.0f) / r2) * 100.0f);
            if (this.a == r3) goto L9;
            this.a = r3;
            ((GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class)).Nf(this.a);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void b(@NonNull GameInfo r2) {
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            ((GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class)).Nf(this.a);
            RoomGamePresenter.Af(this.b);
        }

        @Override // com.yy.hiyo.channel.plugins.voiceroom.common.game.a
        public void c(@Nullable GameInfo r17, int r18, String r19) {
            com.yy.base.logger.m.l("RoomGamePresenter", "loadGame onFinished code=%s, GameInfo=%s", new Object[]{Integer.valueOf(r18), r17});
            if (this.b.isDestroyed() == false) goto L5;
            return;
        L5:
            RoomGamePresenter.Bf(this.b);
            if (r18 != 2) goto L8;
        L74:
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.short_tips_game_not_compat), 0);
            GamePreparePresenter r0 = (GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class);
            String r2 = "GAME_NOT_SUPPORT";
        L75:
            r0.Gf(r2);
            return;
        L8:
            if (r18 == 3) goto L74;
            if (r18 != 4) goto L13;
        L73:
            r0 = (GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class);
            r2 = "GAME_FAIL";
            goto L75
        L13:
            if (r18 == 100) goto L73;
            if (r18 == 5) goto L73;
            if (r18 != 1) goto L79;
            if (r17 != null) goto L20;
            return;
        L20:
            if (com.yy.base.utils.r.e(r17.gid) == true) goto L81;
            boolean r3 = this.b.df().isInChessGame();
            boolean r12 = this.b.df().isInAssistGame();
            boolean r13 = this.b.df().isInBocaiGame();
            boolean r14 = this.b.df().isInInteractiveGame();
            if (r17.gid.equals(this.b.df().getGameInfo().getPluginId()) == false) goto L82;
            com.yy.base.logger.m.l("RoomGamePresenter", "loadGame onFinished  isStarted: %s setGameStartUI %s ", new Object[]{Boolean.valueOf(this.b.df().getRoomGame().isStarted()), this.b.df().getGameInfo()});
            this.a = 100;
            ((GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class)).Nf(this.a);
            String r10 = "GAMING";
            if (this.b.df().getRoomGame().isStarted() == true) goto L26;
            if (r3 == true) goto L42;
            r10 = "GAME_PREPARE";
        L42:
            ((GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class)).Gf(r10);
            RoomGamePresenter.Rf(this.b, false);
            ((SeatPresenter) this.b.getPresenter(SeatPresenter.class)).vg();
            if (r3 == true) goto L53;
            if (r12 == true) goto L53;
            if (r13 == true) goto L53;
            if (r14 == true) goto L53;
            if (this.b.df().isPlayManager(com.yy.appbase.account.b.n()) == true) goto L51;
            return;
        L51:
            if (this.b.getChannel().T2().Qe() == true) goto L85;
            this.b.getChannel().R2().kf(true, null);
            return;
        L85:
            return;
        L53:
            String r11 = (String) this.b.df().getGameInfo().getExt("plugin_launcher", "0");
            com.yy.base.logger.m.d("RoomGamePresenter", "uid from client:%s", new Object[]{r11});
            if (com.yy.base.utils.r.k(r11, "0") == false) goto L62;
            String r1 = (String) this.b.df().getGameInfo().getExt("extString", "");
            com.yy.base.logger.m.d("RoomGamePresenter", "uid from ext:%s", new Object[]{r1});
            if (com.yy.base.utils.r.e(r1) == true) goto L62;
            r11 = com.yy.base.utils.json.a.f(r1).optString("plugin_launcher", "0");     // Catch: Exception -> L59
        L59:
            e = move-exception;
            com.yy.base.logger.m.e("RoomGamePresenter", e);
        L62:
            if (com.yy.base.utils.r.k(r11, "0") == false) goto L68;
            Uri r4 = (Uri) ((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).F7().getExtra("deep_link", null);
            if (r4 == null) goto L68;
            String r5 = r4.getQueryParameter("plugin_launcher");
            com.yy.base.logger.m.d("RoomGamePresenter", "uid from deeplink:%s", new Object[]{r5});
            if (p1.G(r5) == false) goto L68;
            r11 = r5;
        L68:
            com.yy.base.logger.m.l("RoomGamePresenter", "loadGame onFinished isChessGame: %s isAssistGame %s isBocaiGame: %s, isInteractiveGame %s, uid: %s, hash:%s", new Object[]{Boolean.valueOf(r3), Boolean.valueOf(r12), Boolean.valueOf(r13), Boolean.valueOf(r14), r11, Integer.valueOf(this.b.df().getGameInfo().hashCode())});
            if (com.yy.appbase.account.b.n() > 0) goto L71;
            return;
        L71:
            if (p1.m(r11, com.yy.appbase.account.b.n() + "") == false) goto L88;
            com.yy.base.logger.m.l("RoomGamePresenter", "need auto start!! isChess: %s  uid: %s", new Object[]{Boolean.valueOf(r3), r11});
            ((RoomGamePresenter) this.b.getPresenter(RoomGamePresenter.class)).dg().startPlay(com.yy.hiyo.mvp.base.callback.c.d(this.b, new t0()));
            return;
        L88:
            return;
        L26:
            if (this.b.hf() == true) goto L29;
            com.yy.base.logger.m.d("RoomGamePresenter", "loadGame return!!!, view is not attach!!!", new Object[0]);
            RoomGamePresenter.Nf(this.b, true);
            return;
        L29:
            ((GamePreparePresenter) this.b.getPresenter(GamePreparePresenter.class)).Gf("GAMING");
            RoomGamePresenter.Of(this.b, true);
            if (r3 == true) goto L36;
            if (r12 == true) goto L36;
            if (r13 == true) goto L36;
            if (r14 == true) goto L36;
            RoomGamePresenter.Pf(this.b, false);
        L36:
            if (RoomGamePresenter.Qf(this.b) == null) goto L38;
            RoomGamePresenter.Qf(this.b).f();
        L38:
            RoomGamePresenter r6 = this.b;
            r6.tg(r6.ag().getGamingContainer());
            return;
        L82:
            return;
        L81:
            return;
        }
    }

    class b implements androidx.lifecycle.u<GameAvatorLocationBean> {
        final /* synthetic */ RoomGamePresenter a;

        b(RoomGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0, GameAvatorLocationBean r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(GameAvatorLocationBean r5) {
            ((IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class)).Mf(RoomGamePresenter.Tf(this.a), r5.getUid(), BubbleStyle.ArrowDirection.Up);
        }

        public void c(@Nullable final GameAvatorLocationBean r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (this.a.getChannel().R2().yf().mode == 1) goto L15;
            FacePoint r0 = RoomGamePresenter.Sf(this.a, r6);
            com.yy.base.logger.m.l("RoomGamePresenter", "mLongClickObserver realGameX:" + ((Point) r0).x + " realGameY: " + ((Point) r0).y, new Object[0]);
            if (RoomGamePresenter.Tf(this.a) != null) goto L12;
            RoomGamePresenter.Uf(this.a, new YYFrameLayout(RoomGamePresenter.Vf(this.a)));
            FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-2, -2);
            if (com.yy.base.g.f == false) goto L11;
            RoomGamePresenter.Tf(this.a).setBackgroundColor(com.yy.base.utils.i.e("#99ff0000"));
        L11:
            this.a.ef().getExtLayer().addView(RoomGamePresenter.Tf(this.a), r1);
        L12:
            RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) RoomGamePresenter.Tf(this.a).getLayoutParams();
            r2.height = r6.getHeight();
            int r3 = r6.getWidth();
            r2.width = r3;
            r2.setMargins(((Point) r0).x - (r3 / 2), ((Point) r0).y - (r2.height / 2), 0, 0);
            RoomGamePresenter.Tf(this.a).setLayoutParams(r2);
            com.yy.base.taskexecutor.u.X(new u0(this, r6), 500);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable GameAvatorLocationBean r1) {
            c(r1);
        }
    }

    class c extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ RoomGamePresenter a;

        c(RoomGamePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void h(c r0) {
            r0.l();
        }

        private boolean i(GameInfo r6) {
            if (r6 == null) goto L5;
            com.yy.base.logger.m.l("RoomGamePresenter", "isNotRoomGame %s, mode %s, subMode %s", new Object[]{r6.gid, Integer.valueOf(r6.getGameMode()), Integer.valueOf(r6.getSubGameMode())});
        L5:
            if (r6 != null) goto L7;
            return true;
        L7:
            if (r6.getGameMode() != 8) goto L12;
            return false;
        L12:
            return true;
        }

        private /* synthetic */ void l() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            this.a.pg();
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r8, int r9) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            super.onGameExited(r8, r9);
            if (i(r8.getGameInfo()) == false) goto L9;
            com.yy.base.logger.m.d("RoomGamePresenter", "onGameExited is not room game", new Object[0]);
            return;
        L9:
            RoomGamePresenter.If(this.a).q(Boolean.FALSE);
            com.yy.base.logger.m.l("RoomGamePresenter", "onGameExited context %s, type %s, isDestroyed %b, selfExitGame:%b, isInChessGame:%b", new Object[]{r8, Integer.valueOf(r9), Boolean.valueOf(this.a.isDestroyed()), Boolean.valueOf(RoomGamePresenter.Gf(this.a)), Boolean.valueOf(this.a.df().isInChessGame())});
            RoomGamePresenter.Jf(this.a, true);
            if (RoomGamePresenter.Gf(this.a) == false) goto L12;
        L28:
            com.yy.base.callback.a r10 = RoomGamePresenter.Lf(this.a);
            if (r10 == null) goto L31;
            r10.onResponse(Boolean.TRUE);
        L31:
            RoomGamePresenter.Mf(this.a, null);
            return;
        L12:
            if (r9 == 13) goto L14;
        L19:
            com.yy.base.logger.m.o();
            if (this.a.df().isInChessGame() == true) goto L28;
            if (this.a.df().isInAssistGame() == true) goto L28;
            if (this.a.df().isInBocaiGame() == true) goto L28;
            ((GamePreparePresenter) this.a.getPresenter(GamePreparePresenter.class)).Gf("GAME_PREPARE");
            RoomGamePresenter.Kf(this.a, false);
            ((SeatPresenter) this.a.getPresenter(SeatPresenter.class)).vg();
            if (this.a.df().isPlayManager(com.yy.appbase.account.b.n()) == false) goto L28;
            this.a.getChannel().R2().kf(true, null);
            goto L28
        L14:
            if (this.a.df().getGameInfo().isStarted() == false) goto L19;
            com.yy.base.logger.m.l("RoomGamePresenter", "onGameExited 恢复游戏, mGameErrorRetryCount %s", new Object[]{Integer.valueOf(RoomGamePresenter.Df(this.a))});
            RoomGamePresenter.Ff(this.a);
            if (RoomGamePresenter.Df(this.a) > 3) goto L18;
            com.yy.base.taskexecutor.u.X(new v0(this), 1000);
            goto L28
        L18:
            com.yy.base.logger.m.d("RoomGamePresenter", "onGameExited 恢复游戏 超过最大重试次数", new Object[0]);
            ((GamePreparePresenter) this.a.getPresenter(GamePreparePresenter.class)).Gf("GAME_FAIL");
            this.a.qf();
            goto L28
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(com.yy.hiyo.game.service.bean.j r1, int r2, DefaultWindow r3) {
            super.onLoadGameFinish(r1, r2, r3);
            if (r2 == 0) goto L5;
            return;
        L5:
            if (i(r1.getGameInfo()) == false) goto L8;
            com.yy.base.logger.m.d("RoomGamePresenter", "onLoadGameFinish is not room game", new Object[0]);
            return;
        L8:
            RoomGamePresenter.Cf(this.a).q(Boolean.TRUE);
            RoomGamePresenter.Ef(this.a, 0);
            RoomGamePresenter.Hf(this.a, false);
        }
    }

    class d implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ RoomGamePresenter a;

        d(RoomGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void T7() {
            com.yy.base.logger.m.l("RoomGamePresenter", "onPreMinimize", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onDetach() {
            com.yy.base.logger.m.l("RoomGamePresenter", "onDetach", new Object[0]);
            this.a.Xf(null);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onShown() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.h(this);
        }
    }

    public RoomGamePresenter() {
        this.p = new androidx.lifecycle.t();
        this.q = new androidx.lifecycle.t();
        this.r = new HashMap();
        this.w = null;
        this.x = false;
        this.y = new o0(this);
        this.A = new b(this);
        this.B = new c(this);
        this.C = null;
        this.D = new d(this);
        this.E = new p0(this);
        this.F = new q0(this);
        this.G = new r0(this);
    }

    static /* synthetic */ void Af(RoomGamePresenter r0) {
        r0.rg();
    }

    static /* synthetic */ void Bf(RoomGamePresenter r0) {
        r0.sg();
    }

    static /* synthetic */ androidx.lifecycle.t Cf(RoomGamePresenter r0) {
        return r0.i;
    }

    static /* synthetic */ int Df(RoomGamePresenter r0) {
        return r0.l;
    }

    static /* synthetic */ int Ef(RoomGamePresenter r0, int r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ int Ff(RoomGamePresenter r2) {
        int r0 = r2.l;
        r2.l = r0 + 1;
        return r0;
    }

    static /* synthetic */ boolean Gf(RoomGamePresenter r0) {
        return r0.n;
    }

    static /* synthetic */ boolean Hf(RoomGamePresenter r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ androidx.lifecycle.t If(RoomGamePresenter r0) {
        return r0.i;
    }

    static /* synthetic */ void Jf(RoomGamePresenter r0, boolean r1) {
        r0.sf(r1);
    }

    static /* synthetic */ void Kf(RoomGamePresenter r0, boolean r1) {
        r0.rf(r1);
    }

    static /* synthetic */ com.yy.base.callback.a Lf(RoomGamePresenter r0) {
        return r0.C;
    }

    static /* synthetic */ com.yy.base.callback.a Mf(RoomGamePresenter r0, com.yy.base.callback.a r1) {
        r0.C = r1;
        return r1;
    }

    static /* synthetic */ boolean Nf(RoomGamePresenter r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ void Of(RoomGamePresenter r0, boolean r1) {
        r0.rf(r1);
    }

    static /* synthetic */ void Pf(RoomGamePresenter r0, boolean r1) {
        r0.sf(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a Qf(RoomGamePresenter r0) {
        return r0.w;
    }

    static /* synthetic */ void Rf(RoomGamePresenter r0, boolean r1) {
        r0.rf(r1);
    }

    static /* synthetic */ FacePoint Sf(RoomGamePresenter r0, GameAvatorLocationBean r1) {
        return r0.Zf(r1);
    }

    static /* synthetic */ YYFrameLayout Tf(RoomGamePresenter r0) {
        return r0.z;
    }

    static /* synthetic */ YYFrameLayout Uf(RoomGamePresenter r0, YYFrameLayout r1) {
        r0.z = r1;
        return r1;
    }

    static /* synthetic */ FragmentActivity Vf(RoomGamePresenter r0) {
        return r0.getContext();
    }

    private void Wf(YYFrameLayout r7, GameInfo r8) {
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        RoomGameContainer r1 = ag();
        r0.l(r1);
        if (r8.isRoomCheesGame() == false) goto L7;
        String r2 = "H,24:15";
    L5:
        r0.I(R.id.gaming_container, r2);
    L13:
        r0.d(r1);
        if (r8.isRoomCheesGame() == false) goto L16;
        return;
    L16:
        if (r8.isRoomAssistGame() == false) goto L18;
        return;
    L18:
        if (r8.isRoomBocaiGame() == false) goto L20;
        return;
    L20:
        if (r8.isWorldFightingGame() == true) goto L26;
        ViewGroup.MarginLayoutParams r9 = (ViewGroup.MarginLayoutParams) r7.getLayoutParams();
        r9.leftMargin = com.yy.base.utils.w0.d(10.0f);
        r9.rightMargin = com.yy.base.utils.w0.d(10.0f);
        r7.setLayoutParams(r9);
        return;
    L26:
        return;
    L7:
        if (r8.isRoomAssistGame() == false) goto L10;
        int r3 = com.yy.base.utils.w0.j(com.yy.base.g.b);
        r0.q(R.id.gaming_container, r3 - (com.yy.base.utils.w0.d(10.0f) * 2));
        r0.r(R.id.gaming_container, r3);
        goto L13
    L10:
        if (r8.isRoomBocaiGame() == false) goto L12;
        r2 = "W,18:17";
        goto L5
    L12:
        r2 = "W,1:1";
        goto L5
    }

    @NonNull
    private FacePoint Zf(GameAvatorLocationBean r8) {
        int[] r1 = {r8.getPointx(), r8.getPointy()};
        com.yy.base.logger.m.l("RoomGamePresenter", "gameX:" + r1[0] + " gameY: " + r1[1], new Object[0]);
        CocoViewBean r2 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).UC(r1, r8.getWidth(), r8.getHeight());
        FacePoint r3 = new FacePoint();
        r3.set(r2.getLocation()[0] + (r8.getWidth() / 2), r2.getLocation()[1] + (r8.getHeight() / 2));
        r3.setWidth(r8.getWidth());
        r3.setHeight(r8.getHeight());
        return r3;
    }

    private void eg(NotifyDataDefine.e r4) {
        com.yy.base.logger.m.l("RoomGamePresenter", "handleGameFinish %s", new Object[]{r4});
        df().getRoomGame().update(false, "", "");
    }

    private void fg(List<GameAvatorLocationBean> r6) {
        gg();
        HashMap r0 = new HashMap();
        if (r6 == null) goto L8;
        Iterator<GameAvatorLocationBean> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        GameAvatorLocationBean r1 = r7.next();
        FacePoint r2 = Zf(r1);
        r2.setType(1);
        r0.put(Long.valueOf(r1.getUid()), r2);
        com.yy.base.logger.m.l("RoomGamePresenter", "realGameX:" + ((Point) r2).x + " realGameY: " + ((Point) r2).y, new Object[0]);
    L8:
        this.k.q(r0);
    }

    private FragmentActivity getContext() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
    }

    private void gg() {
        if (this.s != null) goto L8;
        androidx.lifecycle.t<CocoViewBean> r0 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).BG();
        if (r0 == null) goto L9;
        this.s = new s0(this);
        r0.j(mo770getLifeCycleOwner(), this.s);
        return;
    L9:
        return;
    }

    private void hg() {
        if (this.m != null) goto L5;
        this.m = (GameMvp.IPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(GamePlayPresenter.class);
    L5:
        this.m.registerGameLifecycle(this.B);
        androidx.lifecycle.t<List<GameAvatorLocationBean>> r0 = this.m.getSeatLocationBeanList();
        this.p = r0;
        r0.j(mo770getLifeCycleOwner(), this.y);
        this.m.getSeatLongClickLocationBean().j(mo770getLifeCycleOwner(), this.A);
        this.v = new m0(this);
        getChannel().T2().o2(this.v);
    }

    private void ig() {
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Pf(this.o);
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Of(new n0(this));
    }

    private /* synthetic */ void jg(CocoViewBean r1) {
        fg(this.p.f());
    }

    private /* synthetic */ void kg(List r4) {
        h1 r5 = getChannel().T2();
        if (getChannel().T2().X1(com.yy.appbase.account.b.n()) == true) goto L5;
        return;
    L5:
        if (r5.Qe() == false) goto L7;
        return;
    L7:
        if (df().isInChessGame() == false) goto L9;
        return;
    L9:
        if (df().isInAssistGame() == false) goto L11;
        return;
    L11:
        if (df().isInBocaiGame() == true) goto L18;
        getChannel().R2().kf(true, null);
        return;
    }

    private /* synthetic */ void lg(GameInfo r2) {
        if (this.m != null) goto L5;
        return;
    L5:
        if (r2.isRoomCheesGame() == false) goto L7;
        this.m.showGameRuleViewPage(r2);
        return;
    L7:
        this.m.showGameRule(r2);
    }

    private /* synthetic */ void mg(Boolean r1) {
        ug();
    }

    private /* synthetic */ void ng(Map r1) {
        ug();
    }

    private /* synthetic */ void og(Map r2) {
        this.r.putAll(r2);
        ug();
    }

    private void rg() {
        if (this.x == false) goto L5;
        return;
    L5:
        this.x = true;
        DownloadPauseManager.a.b(PauseStrategy.CHANNEL_GAME_DOWNLOADING);
    }

    private void sg() {
        if (this.x == true) goto L5;
        return;
    L5:
        this.x = false;
        DownloadPauseManager.a.g(PauseStrategy.CHANNEL_GAME_DOWNLOADING);
    }

    public static /* synthetic */ void tf(RoomGamePresenter r0, List r1) {
        r0.kg(r1);
    }

    public static /* synthetic */ void uf(RoomGamePresenter r0, Boolean r1) {
        r0.mg(r1);
    }

    private void ug() {
        if (this.k.f() == null) goto L13;
        HashMap r0 = new HashMap(this.k.f());
        Iterator<Map.Entry<Long, FacePoint>> r1 = this.r.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        Map.Entry<Long, FacePoint> r2 = r1.next();
        if (this.k.f() == null) goto L6;
        if (this.k.f().containsKey(r2.getKey()) == true) goto L6;
        r0.put(r2.getKey(), r2.getValue());
        goto L6
    L12:
        this.q.q(r0);
        return;
    L13:
        this.q.q(this.r);
    }

    public static /* synthetic */ void vf(RoomGamePresenter r0, List r1) {
        r0.fg(r1);
    }

    public static /* synthetic */ void wf(RoomGamePresenter r0, CocoViewBean r1) {
        r0.jg(r1);
    }

    public static /* synthetic */ void xf(RoomGamePresenter r0, GameInfo r1) {
        r0.lg(r1);
    }

    public static /* synthetic */ void yf(RoomGamePresenter r0, Map r1) {
        r0.ng(r1);
    }

    public static /* synthetic */ void zf(RoomGamePresenter r0, Map r1) {
        r0.og(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    @CallSuper
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        if (this.t == false) goto L5;
        pg();
        this.t = false;
    L5:
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(this.D);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public void M5(boolean r1) {
        super.M5(r1);
        if (r1 == false) goto L6;
        pg();
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean Tc() {
        return true;
    }

    public void Xf(com.yy.base.callback.a<Boolean> r5) {
        com.yy.base.logger.m.l("RoomGamePresenter", "exitGame isGaming %b", new Object[]{Boolean.valueOf(this.m.isGaming())});
        GameMvp.IPresenter r1 = this.m;
        if (r1 != null) goto L5;
    L7:
        this.C = null;
        if (r5 == null) goto L12;
        r5.onResponse(Boolean.TRUE);
        return;
    L12:
        return;
    L5:
        if (r1.isGaming() == false) goto L7;
        this.n = true;
        this.C = r5;
        this.m.exitGame(null);
    }

    public androidx.lifecycle.t<Map<Long, FacePoint>> Yf() {
        return this.k;
    }

    public RoomGameContainer ag() {
        if (this.u != null) goto L6;
        this.u = new RoomGameContainer(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L6:
        return this.u;
    }

    public androidx.lifecycle.t<Map<Long, FacePoint>> bg() {
        this.i.j(mo770getLifeCycleOwner(), this.E);
        androidx.lifecycle.t<Map<Long, FacePoint>> r0 = ((SeatPresenter) getPresenter(SeatPresenter.class)).Mf();
        if (r0 == null) goto L5;
        r0.j(mo770getLifeCycleOwner(), this.G);
    L5:
        Yf().j(mo770getLifeCycleOwner(), this.F);
        return this.q;
    }

    public int cg() {
        return ag().getTop();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return true;
    }

    public com.yy.hiyo.channel.plugins.voiceroom.common.game.c dg() {
        return this.o;
    }

    @Override // com.yy.hiyo.mvp.base.j.a
    public /* bridge */ /* synthetic */ void h0(com.yy.hiyo.channel.base.bean.q r1) {
        qg(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NonNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        super.mo751if(r3);
        this.i.q(Boolean.FALSE);
        w0 r4 = new w0(getChannel().R2());
        this.o = r4;
        r4.c(df(), L2());
        L2().a(this);
        hg();
        ig();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r3, @Nullable GameInfo r4) {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r5 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        if (r3 != null) goto L5;
    L7:
        r5.a = !((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).isPlaying();
    L8:
        return r5;
    L5:
        if (r3.getSubGameMode() != 2) goto L7;
        r5.a = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean k9() {
        return !this.m.isGaming();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r7) {
        super.lf(r7);
        com.yy.base.logger.m.l("RoomGamePresenter", "handleModeChange %d", new Object[]{Long.valueOf(r7)});
        if (r7 == 1) goto L5;
        ((MusicPlayerPresenter) getPresenter(MusicPlayerPresenter.class)).jg(false);
    L5:
        sf(true);
        if (df().isInChessGame() == false) goto L9;
        com.yy.base.logger.m.l("RoomGamePresenter", "switch to chess game", new Object[0]);
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a r8 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a(this);
    L8:
        this.w = r8;
    L12:
        pg();
        return;
    L9:
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a r9 = this.w;
        if (r9 == null) goto L12;
        r9.e();
        r8 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public boolean mf() {
        return this.o.b();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.base.logger.m.l("RoomGamePresenter", "onDestroy", new Object[0]);
        GameMvp.IPresenter r0 = this.m;
        if (r0 == null) goto L8;
        com.yy.hiyo.game.service.protocol.a r1 = this.B;
        if (r1 == null) goto L8;
        r0.unRegisterGameLifecycle(r1);
    L8:
        if (this.z == null) goto L10;
        ef().getExtLayer().removeView(this.z);
    L10:
        RoomGameContainer r2 = this.u;
        if (r2 == null) goto L13;
        r2.destroy();
    L13:
        this.C = null;
        this.s = null;
        dg().onDestroy();
        Xf(null);
        com.yy.hiyo.channel.plugins.voiceroom.plugin.game.gold.a r3 = this.w;
        if (r3 == null) goto L16;
        r3.e();
        this.w = null;
    L16:
        L2().b(this);
        getChannel().T2().Q6(this.v);
        sg();
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onPageResume() {
        com.yy.base.logger.m.l("RoomGamePresenter", "onPageResume", new Object[0]);
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).isPlaying() == true) goto L6;
        pg();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void pf() {
        super.pf();
        pg();
    }

    public void pg() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        String r2 = df().getGameInfo().getId();
        com.yy.hiyo.game.service.f r3 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class);
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).isPlaying() == true) goto L8;
    L12:
        boolean r0 = false;
    L13:
        com.yy.base.logger.m.l("RoomGamePresenter", "loadGame isGamePlaying %b", new Object[]{Boolean.valueOf(r0)});
        if (r0 == false) goto L18;
        com.yy.base.logger.m.w("RoomGamePresenter", "loadGame 游戏已经开始，直接返回", new Object[0]);
        return;
    L18:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L21;
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Gf("GAME_FAIL");
        rf(false);
        return;
    L21:
        Pair<Boolean, String> r1 = ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Kf().f();
        if (r1 != null) goto L24;
    L27:
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Gf("GAME_LOADING");
    L28:
        dg().a(df().getGameInfo().getPluginId(), new a(this));
        return;
    L24:
        if ("FAIL".equals(r1.second) == true) goto L27;
        if ("INIT".equals(r1.second) == false) goto L28;
    L8:
        if (r3.qw() == null) goto L12;
        if (r3.qw().gid.equals(r2) == false) goto L12;
        r0 = true;
        goto L13
    }

    public void qg(com.yy.hiyo.channel.base.bean.q r3) {
        if (r3 == null) goto L10;
        com.yy.hiyo.channel.base.bean.q.a r0 = r3.c;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r3.b != com.yy.hiyo.channel.base.bean.q.b.y) goto L11;
        eg(r0.v);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.r
    public boolean r9() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r2) {
        super.ta(r2);
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        RoomGameContainer r0 = ag();
        this.u = r0;
        ((YYPlaceHolderView) r2).c(r0);
        this.u.setPresenter(this);
        ag().setPreparePresenter((GamePreparePresenter) getPresenter(GamePreparePresenter.class));
    }

    protected void tg(YYFrameLayout r9) {
        com.yy.base.logger.m.l("RoomGamePresenter", "startGame isGaming %b", new Object[]{Boolean.valueOf(this.m.isGaming())});
        RoomData r0 = df();
        if (r0 != null) goto L11;
        if (com.yy.base.g.f == true) goto L9;
        com.yy.base.logger.m.d("RoomGamePresenter", "startGame roomData can not be null", new Object[0]);
        return;
    L9:
        throw new IllegalArgumentException("startGame roomData can not be null");
    L11:
        if (this.m.isGaming() == true) goto L18;
        ChannelPluginData r1 = r0.getGameInfo();
        String r5 = r0.getRoomId();
        GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getVoiceRoomGameInfoByGid(r1.getPluginId());
        com.yy.base.logger.m.o();
        Wf(r9, r4);
        this.m.startGame(r9, r4, r5, r1.getJoinCtx(), "ChannelWindow");
        if (getMvpContext() != 0) goto L15;
        return;
    L15:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext() == null) goto L20;
        Window r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getWindow();
        r10.clearFlags(131072);
        r10.setSoftInputMode(4);
        return;
    L20:
        return;
    }
}
