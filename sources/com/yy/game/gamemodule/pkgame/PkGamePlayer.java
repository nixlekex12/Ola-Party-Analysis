package com.yy.game.gamemodule.pkgame;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.gamemodule.pkgame.ad.PkGameAdHelper;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.DefaultBarrageResBean;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.IGameMsgListener;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.streakwin.StreakWinData;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.loader.BaseGameLoader;
import com.yy.hiyo.game.framework.module.common.GameProfileCardPresenter;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import ikxd.gameresult.PKWinStreakPush;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class PkGamePlayer extends d0 {
    private static final Long y0 = null;
    private com.yy.game.module.gameroom.topbar.k U;
    com.yy.game.module.gameroom.expressionbar.b V;
    com.yy.game.module.gameroom.barrageview.e W;
    k X;
    private com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> Y;
    String Z;
    private long a0;
    private long b0;
    com.yy.hiyo.voice.base.roomvoice.b c0;
    int d0;
    long e0;
    long f0;
    boolean g0;
    private com.yy.game.module.streakwin.b h0;
    private com.yy.game.gamemodule.activity.mpl.i i0;
    protected com.yy.game.gamemodule.pkgame.gameresult.i j0;
    private com.yy.game.module.gameroom.a k0;
    boolean l0;
    com.yy.game.module.gameroom.ui.a m0;
    private GameResultWebBean n0;
    private Runnable o0;
    private int p0;
    private int q0;
    private Runnable r0;
    private boolean s0;
    private Runnable t0;
    private IGameMsgListener u0;
    private final com.yy.game.gamemodule.pkgame.b.a v0;
    protected final com.yy.base.event.kvo.helper.a w0;
    private com.yy.game.module.gameroom.ui.g x0;

    class a implements com.yy.game.module.gameroom.ui.g {
        final /* synthetic */ PkGamePlayer a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.PkGamePlayer$a$a, reason: collision with other inner class name */
        class C0876a implements com.yy.game.module.gameroom.topbar.i {
            final /* synthetic */ a a;

            C0876a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.game.module.gameroom.topbar.i
            public void X1(long r4) {
                if (r4 == com.yy.appbase.account.b.n()) goto L6;
                ((GameProfileCardPresenter) this.a.a.TQ().getPresenter(GameProfileCardPresenter.class)).mf(r4);
                return;
            }

            @Override // com.yy.game.module.gameroom.topbar.i
            public void d() {
                this.a.a.d();
            }

            @Override // com.yy.game.module.gameroom.topbar.i
            public void t2() {
                PkGamePlayer.gT(this.a.a);
            }
        }

        class b implements com.yy.game.module.gameroom.barrageview.a {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // com.yy.game.module.gameroom.barrageview.a
            public com.yy.hiyo.game.service.bean.j s() {
                return PkGamePlayer.kT(this.a.a);
            }

            @Override // com.yy.game.module.gameroom.barrageview.a
            public void t(String r6) {
                if (TextUtils.isEmpty(r6) == false) goto L5;
                return;
            L5:
                UserInfoKS r0 = ((g0) this.a.a.getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
                UserInfoKS r1 = PkGamePlayer.hT(this.a.a).getOtherUserInfo();
                if (r0 == null) goto L10;
                if (r1 == null) goto L11;
                ((com.yy.hiyo.game.service.n) this.a.a.getServiceManager().U(com.yy.hiyo.game.service.n.class)).Fs(r1.uid, r0, r6);
                PkGamePlayer.jT(this.a.a, r6, r1);
                return;
            L11:
                return;
            }
        }

        a(PkGamePlayer r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(a r0, EmojiBean r1) {
            r0.d(r1);
        }

        public static /* synthetic */ void b(a r0, EmojiBean r1) {
            r0.e(r1);
        }

        private /* synthetic */ void d(EmojiBean r8) {
            PkGamePlayer r0 = this.a;
            if (r0.l0 == true) goto L5;
            ((com.yy.appbase.service.t) r0.getServiceManager().U(com.yy.appbase.service.t.class)).Oo();
        L5:
            PkGamePlayer r1 = this.a;
            r1.l0 = true;
            ((com.yy.hiyo.game.service.n) r1.getServiceManager().U(com.yy.hiyo.game.service.n.class)).O8(com.yy.base.utils.json.a.o(r8), PkGamePlayer.qT(this.a).getOtherUserInfo().uid, 1);
            PkGamePlayer r2 = this.a;
            PkGamePlayer.sT(r2, PkGamePlayer.rT(r2).getOtherUserInfo().uid, r8.getId());
        }

        private /* synthetic */ void e(final EmojiBean r4) {
            if (r4 != null) goto L5;
            return;
        L5:
            if (PkGamePlayer.lT(this.a).getOtherUserInfo() != null) goto L7;
        L9:
            com.yy.game.module.gameroom.ui.a r0 = this.a.m0;
            if (r0 == null) goto L12;
            r0.j(r4);
        L12:
            com.yy.base.taskexecutor.u.q(new r(this, r4));
            return;
        L7:
            if (PkGamePlayer.mT(this.a).getGameInfo() == null) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "emoji").p("emoji_id", String.valueOf(r4.getId())).p("act_uid", String.valueOf(PkGamePlayer.pT(this.a).getOtherUserInfo().uid)).p("roomid", PkGamePlayer.oT(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.nT(this.a).getGameInfo().getGid()));
            goto L9
        }

        @Override // com.yy.game.module.gameroom.ui.g
        public synchronized com.yy.game.module.gameroom.expressionbar.b CC() {
            monitor-enter(this);
            PkGamePlayer r0 = this.a;     // Catch: Throwable -> L9
            if (r0.V != null) goto L6;
            r0.V = new com.yy.game.module.gameroom.expressionbar.b(new q(this), this.a.getEnvironment());     // Catch: Throwable -> L9
        L6:
            com.yy.game.module.gameroom.expressionbar.b r1 = this.a.V;     // Catch: Throwable -> L9
            monitor-exit(this);
            return r1;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.game.module.gameroom.ui.g
        public synchronized com.yy.game.module.gameroom.barrageview.e Hq() {
            monitor-enter(this);
            PkGamePlayer r0 = this.a;     // Catch: Throwable -> L9
            if (r0.W != null) goto L6;
            r0.W = new com.yy.game.module.gameroom.barrageview.e(new b(this), this.a.getEnvironment());     // Catch: Throwable -> L9
        L6:
            com.yy.game.module.gameroom.barrageview.e r1 = this.a.W;     // Catch: Throwable -> L9
            monitor-exit(this);
            return r1;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.game.module.gameroom.ui.g
        public /* bridge */ /* synthetic */ com.yy.game.module.gameroom.topbar.b Ja() {
            return c();
        }

        public synchronized com.yy.game.module.gameroom.topbar.k c() {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (PkGamePlayer.KR(this.a) != null) goto L6;
            PkGamePlayer.LR(this.a, new com.yy.game.module.gameroom.topbar.k(new C0876a(this), this.a.getEnvironment()));     // Catch: Throwable -> L9
        L6:
            com.yy.game.module.gameroom.topbar.k r0 = PkGamePlayer.KR(this.a);     // Catch: Throwable -> L9
            monitor-exit(this);
            return r0;
        }
    }

    class b implements com.yy.hiyo.game.framework.container.ui.loading.d.c {
        final /* synthetic */ PkGamePlayer a;

        b(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public List<String> a() {
            return this.a.kP().xO();
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public com.yy.hiyo.dyres.inner.d b() {
            return null;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public void c() {
            this.a.hP();
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public long d() {
            return 0;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public int e() {
            if (GameInfo.isNewGameLoadSupport(PkGamePlayer.vT(this.a).getGameInfo()) == false) goto L6;
            return 2;
        L6:
            return 1;
        }
    }

    class c extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ PkGamePlayer a;

        c(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dP(1002, 2);
        }
    }

    class d implements IGameMsgListener {
        final /* synthetic */ PkGamePlayer a;

        d(PkGamePlayer r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d r0, long r1, String r3) {
            r0.h(r1, r3);
        }

        public static /* synthetic */ void b(d r0, int r1, String r2, BarrageInfo r3) {
            r0.f(r1, r2, r3);
        }

        public static /* synthetic */ void c(d r0, EmojiBean r1) {
            r0.g(r1);
        }

        public static /* synthetic */ void d(d r0, BarrageInfo r1) {
            r0.e(r1);
        }

        private /* synthetic */ void e(BarrageInfo r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.user != null) goto L6;
            return;
        L6:
            if (r4.mDanmu == null) goto L15;
            PkGamePlayer r0 = this.a;
            com.yy.game.module.gameroom.barrageview.e r1 = r0.W;
            if (r1 == null) goto L16;
            com.yy.game.module.gameroom.barrageview.d r2 = r1.BO(PkGamePlayer.TR(r0).getGameInfo());
            if (r2 == null) goto L17;
            r2.U(r4.user.avatar, r4.mDanmu.txt, -16126);
            return;
        L17:
            return;
        L16:
            return;
        }

        private /* synthetic */ void f(int r3, String r4, final BarrageInfo r5) {
            if (r3 == 0) goto L4;
        L10:
            com.yy.base.taskexecutor.u.W(new u(this, r5));
            return;
        L4:
            if (TextUtils.isEmpty(r4) == true) goto L10;
            if (PkGamePlayer.GR(this.a).getOtherUserInfo() == null) goto L10;
            if (r4.equals(String.valueOf(PkGamePlayer.HR(this.a).getOtherUserInfo().uid)) == true) goto L10;
        }

        private /* synthetic */ void g(EmojiBean r2) {
            if (r2 == null) goto L7;
            com.yy.game.module.gameroom.ui.a r0 = this.a.m0;
            if (r0 == null) goto L8;
            r0.k(r2);
            return;
        L8:
            return;
        }

        private /* synthetic */ void h(long r4, String r6) {
            if (PkGamePlayer.eS(this.a).getOtherUserInfo() != null) goto L5;
            return;
        L5:
            if (r4 != PkGamePlayer.pS(this.a).getOtherUserInfo().uid) goto L10;
            final EmojiBean r5 = (EmojiBean) com.yy.base.utils.json.a.j(r6, EmojiBean.class);
            com.yy.base.taskexecutor.u.W(new v(this, r5));
            return;
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onBarrageNotify(final BarrageInfo r2, final String r3, final int r4) {
            com.yy.base.taskexecutor.u.q(new s(this, r4, r3, r2));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("PkGamePlayer", e);
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onExpressBrocstNotify(String r1, long r2, String r4) {
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onExpressNotify(final long r2, final String r4) {
            com.yy.base.taskexecutor.u.q(new t(this, r2, r4));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("PkGamePlayer", e);
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onJoinRoomFail(long r1) {
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onJoinRoomSuccess() {
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onSendMsgRes() {
        }
    }

    class e implements com.yy.game.gamemodule.pkgame.b.a {
        final /* synthetic */ PkGamePlayer a;

        e(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.pkgame.b.a
        public void H(@NotNull String r2) {
            PkGamePlayer.AS(this.a, r2);
            ((com.yy.game.gamemodule.pkgame.tools.b) ServiceManagerProxy.getService(com.yy.game.gamemodule.pkgame.tools.b.class)).Gw(this.a.iP().h());
        }

        @Override // com.yy.game.gamemodule.pkgame.b.a
        public void MJ(int r2, int r3) {
            PkGamePlayer.LS(this.a, r2, r3);
        }

        @Override // com.yy.game.gamemodule.pkgame.b.a
        public void V5() {
            PkGamePlayer.iT(this.a);
        }

        @Override // com.yy.game.gamemodule.pkgame.b.a
        public void f4(@NotNull String r2) {
            PkGamePlayer.WS(this.a, r2);
        }

        @Override // com.yy.game.gamemodule.pkgame.b.a
        @NotNull
        public com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> g8() {
            return PkGamePlayer.IR(this.a);
        }

        @Override // com.yy.hiyo.game.service.b
        public Activity getContext() {
            return PkGamePlayer.JR(this.a);
        }

        @Override // com.yy.hiyo.game.service.b
        @Nullable
        public com.yy.hiyo.game.service.bean.c o2() {
            if (this.a.iP().h() != null) goto L5;
            return null;
        L5:
            return this.a.iP().h().getEngineContext();
        }

        @Override // com.yy.hiyo.game.service.b
        public com.yy.hiyo.game.service.bean.j s() {
            return this.a.Xj();
        }

        @Override // com.yy.hiyo.game.service.b
        public GameInfo yG() {
            return this.a.Xj().getGameInfo();
        }
    }

    class f implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ PkGamePlayer a;

        f(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            if (PkGamePlayer.IR(this.a) != null) goto L5;
            return;
        L5:
            if (PkGamePlayer.IR(this.a).a != 0) goto L7;
            return;
        L7:
            if (PkGamePlayer.IR(this.a).a.mMyStatus.isMicOpen() == true) goto L12;
            PkGamePlayer.IR(this.a).a.changeMicStatus(!PkGamePlayer.IR(this.a).a.mMyStatus.isMicOpen());
            return;
        }
    }

    class g extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ PkGamePlayer c;

        g(PkGamePlayer r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.eP(this.a, this.b, 2);
        }
    }

    class h implements j0 {
        final /* synthetic */ PkGamePlayer a;

        h(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.isEmpty() == false) goto L7;
            return;
        L7:
            if (PkGamePlayer.KR(this.a) == null) goto L11;
            PkGamePlayer.KR(this.a).DO(((com.yy.appbase.service.t) this.a.getServiceManager().U(com.yy.appbase.service.t.class)).JD(r4.get(0).intValue()));
            return;
        }
    }

    class i implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ GameResultBean a;
        final /* synthetic */ int b;
        final /* synthetic */ PkGamePlayer c;

        i(PkGamePlayer r1, GameResultBean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.game.msg.a r5 = PkGamePlayer.MR(this.c, this.a, this.b, false);
            PkGamePlayer.NR(this.c, r5);
        }

        public void a(Boolean r3, Object... r4) {
            com.yy.game.msg.a r5 = PkGamePlayer.MR(this.c, this.a, this.b, r3.booleanValue());
            PkGamePlayer.NR(this.c, r5);
        }
    }

    class j implements IGameDialogCallback {
        final /* synthetic */ PkGamePlayer a;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ j a;

            a(j r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                PkGamePlayer.VR(this.a.a);     // Catch: Exception -> L4
                return;
            L4:
                e = move-exception;
                com.yy.base.logger.m.e("PkGamePlayer", e);
                this.a.a.cP(1);
            }
        }

        j(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
        public void onCancel() {
            com.yy.hiyo.game.framework.k.h("pkGame", "on exit dialog cancel click", new Object[0]);
            if (this.a.iP() == null) goto L6;
            this.a.iP().B0();
            return;
        }

        @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
        public void onOk() {
            com.yy.hiyo.game.framework.k.h("pkGame", "on exit dialog ok click", new Object[0]);
            this.a.X.c();
            if (p1.E(PkGamePlayer.OR(this.a).getGameResult()) == false) goto L16;
            Object[] r1 = new Object[1];
            if (PkGamePlayer.PR(this.a).getGameInfo() == null) goto L7;
            String r3 = PkGamePlayer.QR(this.a).getGameInfo().gid;
        L8:
            r1[0] = r3;
            com.yy.hiyo.game.framework.k.h("pkGame", "on user escape form game, gid:%s", r1);
            com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice.a r0 = this.a.jP().e().tO();
            String r2 = PkGamePlayer.RR(this.a).getPlayerSessionId();
            if (this.a.qw().isWebGame() == false) goto L11;
        L14:
            String r4 = "hg.pkExit.notify";
        L15:
            r0.vO(r2, r4);
            com.yy.base.taskexecutor.u.X(PkGamePlayer.SR(this.a), PkGamePlayer.UR().longValue());
            return;
        L11:
            if (this.a.qw().isUnityGame() == true) goto L14;
            r4 = "appGameExit";
            goto L15
        L7:
            r3 = "";
            goto L8
        L16:
            com.yy.base.taskexecutor.u.W(new a(this));
        }
    }

    class k {
        final /* synthetic */ PkGamePlayer a;

        k(PkGamePlayer r1) {
            this.a = r1;
        }

        void a(boolean r14) {
            g1 r0 = g1.a;
            String r4 = "";
            String r1 = r0.e(PkGamePlayer.WR(this.a), "game_id", 0).getString("game_id", "");
            if (r14 == true) goto L5;
            GameDataModel.instance.postGameLeave(PkGamePlayer.bS(this.a), PkGamePlayer.cS(this.a).getFrom().getId());
            if (PkGamePlayer.IR(this.a) == null) goto L22;
            if (PkGamePlayer.IR(this.a).a == 0) goto L22;
            if (PkGamePlayer.IR(this.a).a.mMyStatus.isMicOpen() == false) goto L22;
            PkGamePlayer r15 = this.a;
            if (r15.e0 <= 0) goto L20;
            r15.f0 = Math.abs((System.currentTimeMillis() - this.a.e0) / 1000);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "end_mic").p("link_time", String.valueOf(this.a.f0)).p("act_uid", String.valueOf(PkGamePlayer.gS(this.a))).p("roomid", PkGamePlayer.fS(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.dS(this.a).getGameInfo().getGid()));
        L20:
            this.a.e0 = 0;
        L22:
            if (PkGamePlayer.hS(this.a).getGameInfo() == null) goto L24;
            com.yy.base.logger.m.l("PkGamePlayer", "GAME_ROOM_leave,current_gid=%s,room_id=%s", new Object[]{PkGamePlayer.iS(this.a).getGameInfo().getGid(), PkGamePlayer.jS(this.a).getPlayerSessionId()});
        L24:
            SharedPreferences.Editor r16 = r0.e(PkGamePlayer.kS(this.a), "game_id", 0).edit();
            r16.putString("game_id", r4);
            r16.apply();
            return;
        L5:
            if (p1.G(r1) == false) goto L7;
            com.yy.yylite.commonbase.hiido.i.S("Crash_" + r0.e(PkGamePlayer.XR(this.a), "game_id", 0).getString("game_id", ""), 0, "");
        L7:
            r4 = PkGamePlayer.YR(this.a).getGameInfo().getGid();
            if (PkGamePlayer.ZR(this.a).getGameInfo() == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load").p("gid", r4).p("game_type", String.valueOf(PkGamePlayer.aS(this.a).getGameInfo().getGameMode())));
        L10:
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("entergame"));
            goto L24
        }

        void b() {
            if (PkGamePlayer.PS(this.a).getOtherUserInfo() != null) goto L5;
            return;
        L5:
            if (PkGamePlayer.QS(this.a).getGameInfo() == null) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("is_exit", "1").p("game_type", String.valueOf(PkGamePlayer.SS(this.a).getGameInfo().getGameMode())).p("gid", PkGamePlayer.RS(this.a).getGameInfo().getGid()));
            return;
        }

        void c() {
            if (PkGamePlayer.TS(this.a).getOtherUserInfo() != null) goto L5;
            return;
        L5:
            if (PkGamePlayer.US(this.a).getGameInfo() == null) goto L13;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "ext").p("act_uid", String.valueOf(PkGamePlayer.YS(this.a).getOtherUserInfo().uid)).p("roomid", PkGamePlayer.XS(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.VS(this.a).getGameInfo().getGid()));
            if (this.a.yP() == true) goto L9;
            return;
        L9:
            if (PkGamePlayer.ZS(this.a) != null) goto L15;
            GameDataModel.instance.postGameForceExit(PkGamePlayer.aT(this.a).buildGameModel(), PkGamePlayer.bT(this.a).getFrom().getId());
            return;
        L15:
            return;
        }

        void d() {
            if (PkGamePlayer.GS(this.a).getGameInfo() == null) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_fail").p("match_time", String.valueOf(System.currentTimeMillis() - PkGamePlayer.JS(this.a))).p("gid", PkGamePlayer.IS(this.a).getGameInfo().getGid()).p("game_type", String.valueOf(PkGamePlayer.HS(this.a).getGameInfo().getGameMode())));
        L5:
            com.yy.hiyo.game.framework.report.h.m(PkGamePlayer.KS(this.a).buildGameModel(), (int) (System.currentTimeMillis() - PkGamePlayer.MS(this.a)), PkGamePlayer.NS(this.a).getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FAIL.value(), 0, PkGamePlayer.OS(this.a));
        }

        void e() {
            if (PkGamePlayer.sS(this.a).getGameInfo() == null) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_success").p("match_time", String.valueOf(System.currentTimeMillis() - PkGamePlayer.vS(this.a))).p("gid", PkGamePlayer.uS(this.a).getGameInfo().getGid()).p("game_type", String.valueOf(PkGamePlayer.tS(this.a).getGameInfo().getGameMode())));
        L6:
            if (PkGamePlayer.wS(this.a).getGameInfo() != null) goto L8;
        L10:
            com.yy.hiyo.game.framework.report.h.m(PkGamePlayer.CS(this.a).buildGameModel(), (int) (System.currentTimeMillis() - PkGamePlayer.DS(this.a)), PkGamePlayer.ES(this.a).getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FINISH.value(), 0, PkGamePlayer.FS(this.a));
            return;
        L8:
            if (PkGamePlayer.xS(this.a).getOtherUserInfo() == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "show").p("act_uid", String.valueOf(PkGamePlayer.BS(this.a).getOtherUserInfo().uid)).p("roomid", PkGamePlayer.zS(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.yS(this.a).getGameInfo().getGid()));
            goto L10
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v2, types: [int] */
        /* JADX WARN: Type inference failed for: r4v7, types: [T extends com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom, com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom] */
        void f(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4) {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("act_uid", String.valueOf(PkGamePlayer.gS(this.a))).p("roomid", PkGamePlayer.dT(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.cT(this.a).getGameInfo().getGid());
            if (r4 == null) goto L9;
            ?? r5 = r4.a;
            if (r5 == 0) goto L9;
            RoomUserMicStatus r6 = r5.mMyStatus;
            if (r6 == null) goto L9;
            ?? r7 = r6.isMicOpen();
        L10:
            r0.p("out_mic_state", String.valueOf(r7));
            r0.p("enter_mic_state", String.valueOf(this.a.d0));
            com.yy.yylite.commonbase.hiido.i.O(r0);
            return;
        L9:
            r7 = 0;
            goto L10
        }

        void g() {
            if (PkGamePlayer.lS(this.a).getGameInfo() != null) goto L5;
            return;
        L5:
            if (PkGamePlayer.mS(this.a).getGameInfo().isQuickNews() == true) goto L7;
            return;
        L7:
            if (PkGamePlayer.nS(this.a).getOtherUserInfo() == null) goto L12;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "quick_msg_show").p("act_uid", String.valueOf(PkGamePlayer.rS(this.a).getOtherUserInfo().uid)).p("roomid", PkGamePlayer.qS(this.a).getPlayerSessionId()).p("gid", PkGamePlayer.oS(this.a).getGameInfo().getGid()));
            return;
        }
    }

    private class l implements Runnable {
        final /* synthetic */ PkGamePlayer a;

        l(PkGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PkGamePlayer.eT(this.a) < 3) goto L5;
            return;
        L5:
            if (this.a.m0 == null) goto L9;
            EmojiBean r0 = EmojiBean.newBuilder().i(1).h();
            this.a.m0.k(r0);
            PkGamePlayer.fT(this.a);
            com.yy.base.taskexecutor.u.X(this, 300);
            return;
        }
    }

    static {
        y0 = 3000L;
    }

    PkGamePlayer(com.yy.framework.core.m r2, com.yy.hiyo.game.service.protocol.c r3) {
        super(r2, r3);
        this.X = new k(this);
        this.n0 = null;
        this.o0 = new l(this);
        this.p0 = 0;
        this.q0 = 0;
        this.s0 = false;
        this.t0 = new c(this);
        this.u0 = new d(this);
        this.v0 = new e(this);
        this.w0 = new com.yy.base.event.kvo.helper.a(this);
        this.x0 = new a(this);
        this.h0 = new com.yy.game.module.streakwin.b(getEnvironment(), new com.yy.game.gamemodule.pkgame.i(this));
        this.j0 = new com.yy.game.gamemodule.pkgame.gameresult.i(getEnvironment());
        this.k0 = new com.yy.game.module.gameroom.a();
        this.i0 = new com.yy.game.gamemodule.activity.mpl.i(getEnvironment());
    }

    public static /* synthetic */ void AR(PkGamePlayer r0, com.yy.hiyo.game.service.bean.j r1) {
        r0.ST(r1);
    }

    static /* synthetic */ void AS(PkGamePlayer r0, String r1) {
        r0.FT(r1);
    }

    private void AT() {
        if (this.k0.b(this.a.getGameResultBean()) == false) goto L9;
        com.yy.base.logger.m.l("PkGamePlayer", "checkAndHandleStreakWinInterrupted true", new Object[0]);
        PKWinStreakPush r1 = GameDataModel.instance.getWinStreakData();
        if (r1 != null) goto L7;
        return;
    L7:
        final String r0 = x0.l(R.string.winning_streak_interrupted_im_msg, new Object[]{Integer.valueOf(com.yy.base.utils.r.p(r1.win_streak_count))});
        final StreakWinData r2 = StreakWinData.fromPKWinStreakPush(r1);
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.e(this, r2, r0));
        return;
    }

    public static /* synthetic */ void BR(PkGamePlayer r0, AbstractWindow r1) {
        r0.TT(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j BS(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void CR(PkGamePlayer r0, int r1, com.yy.hiyo.game.service.bean.j r2) {
        r0.RT(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j CS(PkGamePlayer r0) {
        return r0.a;
    }

    private void CT(@NonNull com.yy.hiyo.game.service.bean.j r6) {
        String r0 = (String) r6.getExtendValue("extend_channel_id", "");
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r1 = EnterParam.obtain(r0, 29);
        r1.entryInfo = new EntryInfo(FirstEntType.GAME, "", "");
        r1.pwdToken = (String) this.a.getExtendValue("KEY_CHANNEL_INVITE_TOKEN", "");
        Boolean r3 = Boolean.FALSE;
        boolean r7 = ((Boolean) r6.getExtendValue("from_game_hall", r3)).booleanValue();
        boolean r4 = ((Boolean) this.a.getExtendValue("from_game_challenge", r3)).booleanValue();
        if (r7 == false) goto L6;
        int r8 = 1;
    L5:
        r1.subPage = r8;
        r2.obj = r1;
        sendMessage(r2);
        return;
    L6:
        if (r4 == false) goto L8;
        r8 = 2;
        goto L5
    L8:
        r8 = 0;
        goto L5
    }

    public static /* synthetic */ void DR(PkGamePlayer r0) {
        r0.NT();
    }

    static /* synthetic */ long DS(PkGamePlayer r2) {
        return r2.SQ();
    }

    public static /* synthetic */ void ER(PkGamePlayer r0, long r1, int r3) {
        r0.UT(r1, r3);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j ES(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void FR(PkGamePlayer r0) {
        r0.OQ();
    }

    static /* synthetic */ boolean FS(PkGamePlayer r0) {
        return r0.f966J;
    }

    private void FT(String r3) {
        this.a.setGameResult(r3);
        if (p1.E(this.a.getGameResult()) == true) goto L5;
        GameDataModel.instance.postGameResult(this.a.buildGameModel(), this.a.getGameResult());
    L5:
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.j(this));
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j GR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j GS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j HR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j HS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e IR(PkGamePlayer r0) {
        return r0.Y;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j IS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ FragmentActivity JR(PkGamePlayer r0) {
        return super.getActivity();
    }

    static /* synthetic */ long JS(PkGamePlayer r2) {
        return r2.SQ();
    }

    static /* synthetic */ com.yy.game.module.gameroom.topbar.k KR(PkGamePlayer r0) {
        return r0.U;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j KS(PkGamePlayer r0) {
        return r0.a;
    }

    private boolean KT(GameResultBean r2) {
        return this.h0.yO(r2);
    }

    static /* synthetic */ com.yy.game.module.gameroom.topbar.k LR(PkGamePlayer r0, com.yy.game.module.gameroom.topbar.k r1) {
        r0.U = r1;
        return r1;
    }

    static /* synthetic */ void LS(PkGamePlayer r0, int r1, int r2) {
        r0.MJ(r1, r2);
    }

    private /* synthetic */ void LT(String r4, String r5) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r6 = com.yy.hiyo.im.n.a.I(10, r4, r5);
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r6.first, (ImMessageDBBean) r6.second, null);
        this.k0.d();
    }

    private void MJ(int r3, int r4) {
        com.yy.base.taskexecutor.u.t(new m(this), new g(this, r3, r4));
    }

    static /* synthetic */ com.yy.game.msg.a MR(PkGamePlayer r0, GameResultBean r1, int r2, boolean r3) {
        return r0.zT(r1, r2, r3);
    }

    static /* synthetic */ long MS(PkGamePlayer r2) {
        return r2.SQ();
    }

    private /* synthetic */ void MT(StreakWinData r2, final String r3) {
        final String r4 = com.yy.base.utils.json.a.o(r2);
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.g(this, r3, r4));
    }

    static /* synthetic */ void NR(PkGamePlayer r0, com.yy.game.msg.a r1) {
        r0.gU(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j NS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void NT() {
        wQ(2);
        OQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j OR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ boolean OS(PkGamePlayer r0) {
        return r0.f966J;
    }

    private /* synthetic */ void OT(DefaultBarrageResBean r2) {
        com.yy.game.module.gameroom.barrageview.e r0 = this.W;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.CO(r2.msgs);
        return;
    L8:
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j PR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j PS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void PT() {
        if (isPlaying() == false) goto L5;
        return;
    L5:
        eU(this.a.getGameResultBean(), this.a.getFrom().getId());
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j QR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j QS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void QT() {
        this.g0 = true;
        int r0 = mP();
        if (r0 != 4) goto L6;
        DT(this.a);
        return;
    L6:
        if (r0 != 5) goto L8;
    L38:
        this.g0 = false;
        iP().m();
        return;
    L8:
        if (r0 == 11) goto L38;
        if (r0 == 12) goto L38;
        if (r0 != 6) goto L16;
        ET();
        return;
    L16:
        if (r0 != 14) goto L19;
        CT(this.a);
        return;
    L19:
        if (((Boolean) this.a.getExtendValue("from_game_challenge", Boolean.FALSE)).booleanValue() == false) goto L22;
        CT(this.a);
        return;
    L22:
        GameResultBean r1 = this.a.getGameResultBean();
        WQ(r1);
        boolean r2 = ((Boolean) sendMessageSync(com.yy.hiyo.game.framework.msg.a.q)).booleanValue();
        int r3 = ((Integer) sendMessageSync(com.yy.hiyo.game.framework.msg.a.r)).intValue();
        if (r2 == true) goto L25;
    L32:
        if (r2 == false) goto L34;
    L36:
        eU(r1, this.a.getFrom().getId());
    L37:
        AT();
        return;
    L34:
        if (KT(r1) == false) goto L36;
        hU(4);
        goto L37
    L25:
        if (r3 != 2) goto L32;
        if (r1 == null) goto L32;
        if (r1.getWinners() == null) goto L32;
        if (r1.getWinners().contains(String.valueOf(com.yy.appbase.account.b.n())) == false) goto L32;
        hU(2);
        goto L37
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j RR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j RS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void RT(int r10, com.yy.hiyo.game.service.bean.j r11) {
        if (r10 != 2) goto L6;
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.EXECPTION_FINISH.value(), 0, this.f966J);
        cP(16);
        return;
    L6:
        if (r10 != 1) goto L10;
        com.yy.base.logger.m.l("PkGamePlayer", "GAME_PK_FINISH" + r11.getGameResult(), new Object[0]);
        com.yy.hiyo.game.framework.report.h.l(r11.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.FINISH.value(), 0, this.a.getGameResult(), this.f966J);
        GameDataModel.instance.postGameResult(this.a.buildGameModel(), this.a.getGameResult());
        NQ();
        return;
    }

    static /* synthetic */ Runnable SR(PkGamePlayer r0) {
        return r0.t0;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j SS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void ST(com.yy.hiyo.game.service.bean.j r1) {
        ZT(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j TR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j TS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void TT(AbstractWindow r3) {
        if (r3 == null) goto L7;
        com.yy.base.logger.m.l("PkGamePlayer", "onWindowHidden_popWindow", new Object[0]);
        if (iP() == null) goto L8;
        iP().m();
        return;
    L8:
        return;
    }

    static /* synthetic */ Long UR() {
        return y0;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j US(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void UT(long r2, int r4) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r3 = com.yy.hiyo.im.n.a.h(r2, r4);
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r3.first, (ImMessageDBBean) r3.second, null);
    }

    private void V5() {
        com.yy.game.module.gameroom.barrageview.e r0 = this.W;
        if (r0 == null) goto L6;
        r0.DO();
        return;
    }

    static /* synthetic */ void VR(PkGamePlayer r0) {
        r0.NQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j VS(PkGamePlayer r0) {
        return r0.a;
    }

    private /* synthetic */ void VT(String r9, UserInfoKS r10) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r11 = com.yy.hiyo.im.n.a.J(r9, r10.uid, r10.avatar, r10.nick, null, false);
        ((com.yy.hiyo.im.r) getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r11.first, (ImMessageDBBean) r11.second, null);
    }

    static /* synthetic */ Context WR(PkGamePlayer r0) {
        return r0.mContext;
    }

    static /* synthetic */ void WS(PkGamePlayer r0, String r1) {
        r0.f4(r1);
    }

    private /* synthetic */ void WT(UserSpeakStatus r5) {
        if (r5 != null) goto L13;
        return;
    L13:
        ArrayList r0 = new ArrayList();     // Catch: Exception -> L10
        r0.add(new GameUserSpeakStatus(r5.getUid(), r5.getStatus()));     // Catch: Exception -> L10
        if (xP() == false) goto L7;
        return;
    L7:
        if (PQ() == null) goto L16;
        PQ().a(r0, AppNotifyGameDefine.OnSpeakStatusChangeNotify);     // Catch: Exception -> L10
        return;
    L16:
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("PkGamePlayer", e);
    }

    static /* synthetic */ Context XR(PkGamePlayer r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j XS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j YR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j YS(PkGamePlayer r0) {
        return r0.a;
    }

    private void YT() {
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.Y;
        if (r0 == null) goto L16;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (r1.mMyStatus.isMicOpen() == true) goto L9;
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.b0)).p("roomid", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid()).q(com.yy.hiyo.game.service.bean.b.a(this.a));
        r2.p("function_id", "strat_mic");
        com.yy.yylite.commonbase.hiido.i.O(r2);
        com.yy.appbase.permission.helper.e.J(getActivity(), new f(this));
        return;
    L9:
        this.f0 = Math.abs((System.currentTimeMillis() - this.e0) / 1000);
        if (this.a.getGameInfo() != null) goto L12;
    L14:
        this.e0 = 0;
        T r3 = this.Y.a;
        r3.changeMicStatus(!r3.mMyStatus.isMicOpen());
        return;
    L12:
        if (this.e0 <= 0) goto L14;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.b0)).p("roomid", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid()).q(com.yy.hiyo.game.service.bean.b.a(this.a)).p("function_id", "end_mic"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.b0)).p("roomid", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid()).q(com.yy.hiyo.game.service.bean.b.a(this.a)).p("function_id", "off_mic"));
        goto L14
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j ZR(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ GameResultWebBean ZS(PkGamePlayer r0) {
        return r0.n0;
    }

    private void ZT(com.yy.hiyo.game.service.bean.j r9) {
        this.r0 = null;
        com.yy.hiyo.gamelist.base.service.gamegrowth.b r0 = (com.yy.hiyo.gamelist.base.service.gamegrowth.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.gamegrowth.b.class);
        UserInfoKS r1 = r9.getPkOtherUInfo();
        GameInfo r2 = r9.getGameInfo();
        if (r0 == null) goto L8;
        if (r1 == null) goto L9;
        if (r2 == null) goto L10;
        Object r10 = r9.getExtendValue("session_id", 0L);
        com.yy.base.logger.m.l("PkGamePlayer", "reportPkStart1minToServer, gid:%s uid:%s sid:%s", new Object[]{r2.gid, r1.uid + "", r10.toString()});
        r0.oG(r2.gid, r1.uid, r10.toString());
        return;
    L10:
        return;
    L9:
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j aS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j aT(PkGamePlayer r0) {
        return r0.a;
    }

    private void aU(final long r2, final int r4) {
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.f(this, r2, r4));
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j bS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j bT(PkGamePlayer r0) {
        return r0.a;
    }

    private void bU() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r1 = this.Y;
        if (r1 == null) goto L11;
        T r2 = r1.a;
        if (r2 == 0) goto L11;
        Iterator<RoomUserMicStatus> r3 = r2.getRoomUserMicStatusList().iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        RoomUserMicStatus r4 = r3.next();
        r0.add(new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0));
    L11:
        if (PQ() == null) goto L15;
        PQ().a(r0, AppNotifyGameDefine.OnMicStatusChangeNotify);
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j cS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j cT(PkGamePlayer r0) {
        return r0.a;
    }

    private void cU(final String r2, final UserInfoKS r3) {
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.l(this, r2, r3));
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j dS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j dT(PkGamePlayer r0) {
        return r0.a;
    }

    private synchronized void dU(final UserSpeakStatus r2) {
        monitor-enter(this);
        com.yy.base.taskexecutor.u.q(new com.yy.game.gamemodule.pkgame.d(this, r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j eS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ int eT(PkGamePlayer r0) {
        return r0.p0;
    }

    private void eU(@androidx.annotation.Nullable GameResultBean r6, int r7) {
        int r0 = Integer.parseInt(this.a.getExtendValue("mpl_playType", 0).toString());
        if (p1.G(this.a.getExtendValue("mpl_id", "").toString()) == true) goto L5;
    L7:
        if (r6 != null) goto L9;
        gU(zT(null, r7, false));
        return;
    L9:
        ((com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class)).R7(r6.getGameID(), new i(this, r6, r7));
        return;
    L5:
        if (r0 != 2) goto L7;
        fU();
    }

    private void f4(String r2) {
        com.yy.game.module.gameroom.barrageview.e r0 = this.W;
        if (r0 == null) goto L6;
        r0.FO(r2);
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j fS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ int fT(PkGamePlayer r2) {
        int r0 = r2.p0;
        r2.p0 = r0 + 1;
        return r0;
    }

    private void fU() {
        String r0 = (String) this.a.getExtendValue("mpl_id", "");
        com.yy.game.gamemodule.activity.mpl.l r1 = new com.yy.game.gamemodule.activity.mpl.l(this.a.getGameInfo().gid, this.a.getPlayerSessionId(), this.a);
        this.i0.DO(r1);
    }

    static /* synthetic */ long gS(PkGamePlayer r2) {
        return r2.b0;
    }

    static /* synthetic */ void gT(PkGamePlayer r0) {
        r0.YT();
    }

    private void gU(com.yy.game.msg.a r3) {
        wT(r3);
        this.j0.bQ(r3, this.l0);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j hS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j hT(PkGamePlayer r0) {
        return r0.a;
    }

    private void hU(int r3) {
        this.h0.wO(this.a.getGameResultBean(), r3);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j iS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ void iT(PkGamePlayer r0) {
        r0.V5();
    }

    private void iU() {
        com.yy.base.logger.m.l("PkGamePlayer", "timeoutFail", new Object[0]);
        if (this.a.getFrom().equals(GameContextDef$JoinFrom.FROM_HAGO_GROUP) == false) goto L5;
        int r0 = 14;
    L6:
        cP(r0);
        return;
    L5:
        r0 = 4;
        goto L6
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j jS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ void jT(PkGamePlayer r0, String r1, UserInfoKS r2) {
        r0.cU(r1, r2);
    }

    private void jU(long r2, int r4) {
        UserSpeakStatus r3 = this.c0.Mm().get(Long.valueOf(r2));
        if (r3 == null) goto L6;
        this.w0.c(r3, r4);
        return;
    }

    static /* synthetic */ Context kS(PkGamePlayer r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j kT(PkGamePlayer r0) {
        return r0.a;
    }

    private void kU(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r5) {
        if (r5.a == 0) goto L14;
        com.yy.base.logger.m.l("PkGamePlayer", "unRoomDataBinding", new Object[0]);
        RoomUserMicStatus r0 = r5.a.mMyStatus;
        if (r0 == null) goto L7;
        this.w0.c(r0, 1);
    L7:
        RoomUserMicStatus r6 = r5.a.mOtherStatus;
        if (r6 == null) goto L10;
        this.w0.c(r6, 2);
    L10:
        jU(com.yy.appbase.account.b.n(), 1);
        if (this.a.getOtherUserInfo() == null) goto L15;
        jU(this.a.getOtherUserInfo().uid, 2);
        return;
    L15:
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j lS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j lT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j mS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j mT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j nS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j nT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j oS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j oT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j pS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j pT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j qS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j qT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j rS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j rT(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j sS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ void sT(PkGamePlayer r0, long r1, int r3) {
        r0.aU(r1, r3);
    }

    public static /* synthetic */ void tR(PkGamePlayer r0, StreakWinData r1, String r2) {
        r0.MT(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j tS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j tT(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void uR(PkGamePlayer r0) {
        r0.QT();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j uS(PkGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j uT(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void vR(PkGamePlayer r0) {
        r0.PT();
    }

    static /* synthetic */ long vS(PkGamePlayer r2) {
        return r2.SQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j vT(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void wR(PkGamePlayer r0, UserSpeakStatus r1) {
        r0.WT(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j wS(PkGamePlayer r0) {
        return r0.a;
    }

    public static /* synthetic */ void xR(PkGamePlayer r0, String r1, UserInfoKS r2) {
        r0.VT(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j xS(PkGamePlayer r0) {
        return r0.a;
    }

    private void xT(long r4, int r6) {
        UserSpeakStatus r0 = this.c0.Mm().get(Long.valueOf(r4));
        if (this.c0.Mm().get(Long.valueOf(r4)) != null) goto L5;
        r0 = new UserSpeakStatus(r4, 0);
        this.c0.Mm().put(Long.valueOf(r4), r0);
    L5:
        this.w0.f(r0, r6);
    }

    public static /* synthetic */ void yR(PkGamePlayer r0, DefaultBarrageResBean r1) {
        r0.OT(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j yS(PkGamePlayer r0) {
        return r0.a;
    }

    private void yT(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r6) {
        com.yy.base.logger.m.l("PkGamePlayer", "bindingRoomData", new Object[0]);
        T r1 = r6.a;
        if (r1 != 0) goto L5;
        return;
    L5:
        if (r1.mMyStatus.isMicOpen() == false) goto L7;
        this.d0 = 1;
    L8:
        this.w0.f(r6.a.mMyStatus, 1);
        T r7 = r6.a;
        if (r7 == 0) goto L11;
        this.w0.f(r7.mOtherStatus, 2);
    L11:
        xT(com.yy.appbase.account.b.n(), 1);
        if (this.a.getOtherUserInfo() == null) goto L16;
        xT(this.a.getOtherUserInfo().uid, 2);
        return;
    L16:
        return;
    L7:
        this.d0 = 0;
        goto L8
    }

    public static /* synthetic */ void zR(PkGamePlayer r0, String r1, String r2) {
        r0.LT(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j zS(PkGamePlayer r0) {
        return r0.a;
    }

    @NotNull
    private com.yy.game.msg.a zT(GameResultBean r4, int r5, boolean r6) {
        com.yy.game.msg.a r0 = new com.yy.game.msg.a();
        com.yy.hiyo.game.framework.bean.c r1 = new com.yy.hiyo.game.framework.bean.c();
        r1.d(this.a.buildGameModel());
        com.yy.hiyo.game.service.bean.j r2 = this.a;
        r2.isSupportRank = r6;
        r1.f(r2);
        r1.e(r4);
        r0.h(r1);
        r0.i(r5);
        return r0;
    }

    void BT() {
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).kH(this.u0);
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.Y;
        if (r0 == null) goto L11;
        T r1 = r0.a;
        if (r1 == 0) goto L11;
        if (r1.getMyStatus().isMicOpen() == false) goto L11;
        if (this.Y.a.getOtherStatus().isMicOpen() == false) goto L11;
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).WJ();
    L11:
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r2 = this.Y;
        if (r2 != null) goto L14;
        return;
    L14:
        if (r2.a != 0) goto L16;
        return;
    L16:
        if (this.a.getOtherUserInfo() != null) goto L18;
        return;
    L18:
        if (this.a.getGameInfo() == null) goto L24;
        this.X.f(this.Y);
        kU(this.Y);
        this.c0.m6(this.Y, 5);
        return;
    }

    public void DT(com.yy.hiyo.game.service.bean.j r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", this.b0);
        r1.putString("im_game_id", r6.getGameInfo().getGid());
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_scene", 1);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        sendMessageSync(r0);
    }

    void ET() {
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(GameContextDef$JoinFrom.FROM_HOME);
        if (p1.G(this.a.getExtendValue("mpl_id", "").toString()) == true) goto L5;
    L7:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(this.a.getGameInfo(), r0, null);
        return;
    L5:
        if (this.a.getExtendData() == null) goto L7;
        r0.addAllExtendValue(this.a.getExtendData());
        goto L7
    }

    public void GT() {
        com.yy.hiyo.voice.base.roomvoice.b r0 = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
        if (r0 == null) goto L5;
        this.Y = r0.Ia(this.Z, 1, null);
    L5:
        yT(this.Y);
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Im(this.u0);
    }

    public void HT(com.yy.hiyo.game.service.bean.j r5) {
        UserInfoKS r6 = r5.getOtherUserInfo();
        this.b0 = r6.uid;
        long r0 = this.a.getUserInfo(com.yy.appbase.account.b.n()).uid;
        this.a0 = r0;
        this.Z = com.yy.hiyo.game.framework.utils.d.c(r0, r6.uid);
    }

    public com.yy.hiyo.game.framework.core.gameview.f IT() {
        final com.yy.hiyo.game.framework.container.window.b r5 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        final Context r2 = this.mContext;
        final AbstractWindow.WindowLayerType r4 = AbstractWindow.WindowLayerType.USE_ALL_LAYER;
        AbsGameWindow r6 = new AnonymousClass11(this, r2, this, r4, r5);
        r6.getLoadingPage().setCallBack(new b(this));
        r6.getLoadingPage().j0(false);
        return new com.yy.hiyo.game.framework.core.gameview.f(r6, this.A);
    }

    public void JT(com.yy.hiyo.game.service.bean.j r5) {
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).at(r5.getOtherUserInfo().uid, new h(this));
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        com.yy.game.module.gameroom.topbar.k r0 = this.U;
        if (r0 == null) goto L5;
        r0.yO(r5.getUserInfo(com.yy.appbase.account.b.n()));
        this.U.EO(r5.getOtherUserInfo());
    L5:
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Dy(this.a.getGameInfo().getGid(), new o(this));
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        return new com.yy.game.gamemodule.pkgame.b(getEnvironment(), jP().d(), this.v0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void WP(com.yy.hiyo.game.service.bean.j r1, int r2) {
        super.WP(r1, r2);
        HashMap<String, Object> r3 = this.a.getExtendData();
        if (r3 == null) goto L9;
        Object r4 = r3.get("key_show_result_mode");
        if ((r4 instanceof String) == false) goto L9;
        if (p1.k((String) r4, "2") == false) goto L9;
        wQ(11);
    L9:
        this.X.a(false);
        com.yy.base.taskexecutor.u.Z(this.o0);
        this.p0 = 0;
        if (iP() == null) goto L13;
        com.yy.base.taskexecutor.u.W(new n(this));
        return;
    }

    void XT() {
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        if (this.a.getFrom().equals(GameContextDef$JoinFrom.FROM_HAGO_GROUP) == false) goto L5;
        int r0 = 14;
    L6:
        cP(r0);
        this.X.d();
        return;
    L5:
        r0 = 4;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void YP() {
        super.YP();
        Object r0 = sendMessageSync(com.yy.hiyo.game.framework.msg.a.p);
        if ((r0 instanceof Boolean) == true) goto L5;
    L7:
        this.X.e();
        return;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L7;
        com.yy.base.taskexecutor.u.X(this.o0, 10000);
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void d() {
        super.d();
        if (iP() == null) goto L6;
        com.yy.hiyo.game.framework.k.h("pkGame", "on show exit dialog", new Object[0]);
        iP().E(x0.k(R.string.game_exit_confirm), x0.k(R.string.ok), x0.k(R.string.str_button_cancel), new j(this));
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        cP(5);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void jR(boolean r2) {
        super.jR(r2);
        this.m0.g(r2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(final com.yy.hiyo.game.service.bean.j r3, final int r4) {
        Runnable r0 = this.r0;
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.u.Z(r0);
    L5:
        com.yy.base.taskexecutor.u.t(new com.yy.game.gamemodule.pkgame.j(this), new com.yy.game.gamemodule.pkgame.k(this, r4, r3));
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(com.yy.hiyo.game.service.bean.j r10, int r11) {
        super.kR(r10, r11);
        if (r11 != 2) goto L15;
        if (com.yy.base.g.f == false) goto L10;
        boolean r12 = d1.g("gameautofirstpage", false);
        boolean r0 = d1.g("gameautoopen", false);
        if (r12 == true) goto L9;
        if (r0 == false) goto L10;
    L9:
        cP(1);
    L12:
        if (kP() == null) goto L27;
        BaseGameLoader r13 = kP();
        long r1 = 2;
    L25:
        r13.co(r1);
        return;
    L27:
        return;
    L10:
        XT();
        goto L12
    L15:
        if (r11 != 3) goto L23;
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.OVER_TIME.value(), 0, this.f966J);
        if (com.yy.base.g.f == false) goto L22;
        boolean r14 = d1.g("gameautofirstpage", false);
        boolean r2 = d1.g("gameautoopen", false);
        if (r14 == true) goto L21;
        if (r2 == false) goto L22;
    L21:
        cP(1);
        return;
    L22:
        iU();
        return;
    L23:
        if (r11 != 0) goto L30;
        r13 = kP();
        r1 = 0;
        goto L25
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void mQ(final com.yy.hiyo.game.service.bean.j r8) {
        super.mQ(r8);
        int r0 = this.a.getFrom().getId();
        GameDataModel.instance.postGameJoin(this.a.buildGameModel(), r0);
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Start_PK_Game"));
        com.yy.hiyo.game.service.bean.j r1 = this.a;
        if (r1 == null) goto L5;
        GameInfo r2 = r1.getGameInfo();
    L6:
        this.s0 = true;
        if (r2 == null) goto L12;
        if (this.F <= 0) goto L12;
        com.yy.base.logger.m.l("GameReportV1", "onPlayGameStartInner cost:%d", new Object[]{Long.valueOf(System.currentTimeMillis() - this.F)});
    L12:
        if (r0 != GameContextDef$JoinFrom.FROM_IM.getId()) goto L15;
        Runnable r3 = new p(this, r8);
        this.r0 = r3;
        com.yy.base.taskexecutor.u.r(r3, 60000);
        return;
    L15:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(com.yy.hiyo.game.service.bean.j r1) {
        super.oQ(r1);
        this.X.b();
        com.yy.base.taskexecutor.u.Y(this.t0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(com.yy.hiyo.game.service.bean.j r7) {
        if (this.a.getGameInfo() != null) goto L5;
    L12:
        com.yy.hiyo.game.framework.k.f("pkGame", "preLoadGame error: getGame_url:%s,gameInfo:%s,other:%s,self:%s", new Object[]{this.a.getGameUrl(), this.a.getGameInfo(), r7.getOtherUserInfo(), r7.getUserInfo(com.yy.appbase.account.b.n())});
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        return 1;
    L5:
        if (p1.E(this.a.getGameUrl()) == true) goto L12;
        if (r7.getOtherUserInfo() == null) goto L12;
        if (r7.getUserInfo(com.yy.appbase.account.b.n()) == null) goto L12;
        return 0;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class, thread = 1)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r5) {
        com.yy.game.module.gameroom.topbar.k r0 = this.U;
        if (r0 == null) goto L6;
        r0.CO(((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD((int) ((HeadFrameType) r5.t()).headFrameType));
        return;
    }

    @KvoMethodAnnotation(flag = 1, name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onMyMicStatusChange(com.yy.base.event.kvo.b r5) {
        RoomUserMicStatus r6 = (RoomUserMicStatus) r5.t();
        com.yy.base.logger.m.o();
        com.yy.game.module.gameroom.topbar.k r0 = this.U;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.AO(com.yy.appbase.account.b.n(), r6.isMicOpen());
        this.U.BO(r6.isMicOpen());
        if (r6.isMicOpen() == false) goto L8;
        this.e0 = System.currentTimeMillis();
    L8:
        bU();
    }

    @KvoMethodAnnotation(flag = 1, name = "state", sourceClass = UserSpeakStatus.class, thread = 1)
    public void onMySpeakStatusChange(com.yy.base.event.kvo.b r3) {
        UserSpeakStatus r4 = (UserSpeakStatus) r3.t();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.Y;
        if (r0 == null) goto L14;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (r1.getMyStatus().isMicOpen() == false) goto L16;
        com.yy.game.module.gameroom.topbar.k r2 = (com.yy.game.module.gameroom.topbar.k) this.x0.Ja();
        if (r4.getStatus() == 0) goto L11;
        boolean r5 = true;
    L12:
        r2.zO(r5);
        dU(r4);
        return;
    L11:
        r5 = false;
        goto L12
    L16:
        return;
    }

    @KvoMethodAnnotation(flag = 2, name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onOtherMicStatusChange(com.yy.base.event.kvo.b r4) {
        RoomUserMicStatus r5 = (RoomUserMicStatus) r4.t();
        ((com.yy.game.module.gameroom.topbar.k) this.x0.Ja()).AO(r5.getUid(), r5.isMicOpen());
        bU();
    }

    @KvoMethodAnnotation(flag = 2, name = "state", sourceClass = UserSpeakStatus.class, thread = 1)
    public void onOtherSpeakStatusChange(com.yy.base.event.kvo.b r3) {
        UserSpeakStatus r4 = (UserSpeakStatus) r3.t();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.Y;
        if (r0 == null) goto L14;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (r1.getOtherStatus().isMicOpen() == false) goto L16;
        com.yy.game.module.gameroom.topbar.k r2 = this.U;
        if (r4.getStatus() == 0) goto L11;
        boolean r5 = true;
    L12:
        r2.FO(r5);
        dU(r4);
        return;
    L11:
        r5 = false;
        goto L12
    L16:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        GT();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        BT();
        com.yy.game.module.gameroom.barrageview.e r0 = this.W;
        if (r0 == null) goto L5;
        r0.onWindowDetach(r3);
        this.W = null;
    L5:
        this.U = null;
        this.V = null;
        com.yy.base.taskexecutor.u.Z(this.o0);
        this.p0 = 0;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(final AbstractWindow r5) {
        super.onWindowHidden(r5);
        com.yy.base.logger.m.l("PkGamePlayer", "onWindowHidden == mIsHiddenFinish：" + this.g0, new Object[0]);
        if (iP() != null) goto L5;
        return;
    L5:
        if (r5 == iP().h()) goto L7;
        return;
    L7:
        if (this.g0 == false) goto L12;
        com.yy.base.taskexecutor.u.W(new com.yy.game.gamemodule.pkgame.h(this, r5));
        this.g0 = false;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[0];
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@NonNull @NotNull com.yy.hiyo.game.service.bean.j r7) {
        super.qQ(r7);
        this.s0 = false;
        this.l0 = false;
        this.c0 = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
        HT(r7);
        JT(Xj());
        if (iP() == null) goto L5;
        iP().f();
        iP().A();
    L5:
        this.X.a(true);
        this.X.g();
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.GAME_START.value(), 0, this.f966J);
        PkGameAdHelper.a.g();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return IT();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    protected void vQ() {
        super.vQ();
        this.n0 = null;
        this.m0 = null;
    }

    protected void wT(com.yy.game.msg.a r1) {
    }

    public void yE(RelativeLayout r6) {
        GameInfo r0 = this.a.getGameInfo();
        this.m0 = null;
        if (r0.getScreenDire() != 1) goto L13;
        if (r0.getRoomTemplate() != 1) goto L9;
        com.yy.game.module.gameroom.ui.a r1 = new com.yy.game.module.gameroom.ui.i(getActivity(), r6);
    L7:
        this.m0 = r1;
    L21:
        com.yy.game.module.gameroom.ui.a r7 = this.m0;
        if (r7 == null) goto L25;
        r7.h(this.x0);
        this.m0.l(r0);
        return;
    L25:
        return;
    L9:
        if (r0.getRoomTemplate() != 3) goto L11;
        r1 = new com.yy.game.module.gameroom.ui.c(getActivity(), r6);
        goto L7
    L11:
        r1 = new com.yy.game.module.gameroom.ui.b(getActivity(), r6);
        goto L7
    L13:
        if (r0.getScreenDire() != 2) goto L21;
        if (r0.getRoomTemplate() != 1) goto L18;
        r1 = new com.yy.game.module.gameroom.ui.e(getActivity(), r6);
        goto L7
    L18:
        if (r0.getRoomTemplate() != 3) goto L20;
        r1 = new com.yy.game.module.gameroom.ui.c(getActivity(), r6);
        goto L7
    L20:
        r1 = new com.yy.game.module.gameroom.ui.b(getActivity(), r6);
        goto L7
    }
}
