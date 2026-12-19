package com.yy.game.gamemodule.teamgame;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamemodule.teamgame.teammatch.model.JsTeamExitBean;
import com.yy.game.gamemodule.teamgame.teammatch.model.JsTeamPlayAgainBean;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.DefaultBarrageResBean;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.IGameMsgListener;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.game.framework.bean.OpenSceneBean;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.module.common.GameProfileCardPresenter;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.n;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.hiyo.voice.base.roomvoice.MultiplayerRoom;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class TeamGamePlayer extends d0 implements com.yy.game.gamemodule.teamgame.e, com.yy.game.module.gameroom.ui.g {
    private com.yy.game.module.gameroom.topbar.k U;
    private com.yy.game.module.gameroom.expressionbar.b V;
    private com.yy.game.module.gameroom.barrageview.e W;
    public com.yy.hiyo.voice.base.roomvoice.b X;
    private com.yy.game.gamemodule.teamgame.teammatch.services.b Y;
    public com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> Z;
    private int a0;
    private long b0;
    volatile boolean c0;
    private boolean d0;
    private IGameMsgListener e0;
    private final com.yy.base.event.kvo.helper.a f0;

    @Retention(RetentionPolicy.CLASS)
    public @interface JsExitType {
    }

    class a implements IGameMsgListener {
        final /* synthetic */ TeamGamePlayer a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.TeamGamePlayer$a$a, reason: collision with other inner class name */
        class RunnableC0926a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ BarrageInfo c;
            final /* synthetic */ a d;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.TeamGamePlayer$a$a$a, reason: collision with other inner class name */
            class RunnableC0927a implements Runnable {
                final /* synthetic */ RunnableC0926a a;

                RunnableC0927a(RunnableC0926a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RunnableC0926a r0 = this.a;
                    BarrageInfo r1 = r0.c;
                    if (r1 != null) goto L5;
                    return;
                L5:
                    if (r1.user != null) goto L7;
                    return;
                L7:
                    if (r1.mDanmu != null) goto L9;
                    return;
                L9:
                    if (TeamGamePlayer.wR(r0.d.a) == null) goto L17;
                    com.yy.game.module.gameroom.barrageview.d r2 = TeamGamePlayer.wR(this.a.d.a).BO(TeamGamePlayer.xR(this.a.d.a).getGameInfo());
                    if (r2 == null) goto L18;
                    BarrageInfo r3 = this.a.c;
                    r2.U(r3.user.avatar, r3.mDanmu.txt, -16126);
                    return;
                L18:
                    return;
                }
            }

            RunnableC0926a(a r1, int r2, String r3, BarrageInfo r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == 1) goto L5;
            L11:
                u.W(new RunnableC0927a(this));
                return;
            L5:
                if (TextUtils.isEmpty(this.b) == true) goto L11;
                if (TextUtils.isEmpty(TeamGamePlayer.uR(this.d.a).getPlayerSessionId()) == true) goto L11;
                if (this.b.equals(TeamGamePlayer.vR(this.d.a).getPlayerSessionId()) == true) goto L11;
            }
        }

        a(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onBarrageNotify(BarrageInfo r2, String r3, int r4) {
            u.q(new RunnableC0926a(this, r4, r3, r2));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.hiyo.game.framework.k.g("teamGame", e);
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onExpressBrocstNotify(String r1, long r2, String r4) {
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onExpressNotify(long r1, String r3) {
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

    class b implements Function1<Boolean, Unit> {
        final /* synthetic */ TeamGamePlayer a;

        class a implements IGameDialogCallback {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onCancel() {
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onOk() {
                this.a.a.jP().e().tO().uO(TeamGamePlayer.zR(this.a.a).getPlayerSessionId());
            }
        }

        b(TeamGamePlayer r1) {
            this.a = r1;
        }

        public Unit a(Boolean r5) {
            if (r5.booleanValue() == true) goto L5;
            this.a.jP().e().tO().uO(TeamGamePlayer.AR(this.a).getPlayerSessionId());
            return null;
        L5:
            if (this.a.iP() == null) goto L10;
            String r6 = x0.k(R.string.team_game_exit_confirm);
            String r0 = x0.k(R.string.dialog_btn_yes);
            String r1 = x0.k(R.string.dialog_btn_no);
            this.a.iP().E(r6, r0, r1, new a(this));
            return null;
        L10:
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    class c implements com.yy.game.module.gameroom.topbar.i {
        final /* synthetic */ TeamGamePlayer a;

        c(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void X1(long r4) {
            if (r4 == com.yy.appbase.account.b.n()) goto L6;
            ((GameProfileCardPresenter) this.a.TQ().getPresenter(GameProfileCardPresenter.class)).mf(r4);
            return;
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void d() {
            this.a.d();
        }

        @Override // com.yy.game.module.gameroom.topbar.i
        public void t2() {
            TeamGamePlayer.BR(this.a);
        }
    }

    class d implements com.yy.game.module.gameroom.expressionbar.d {
        final /* synthetic */ TeamGamePlayer a;

        d(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.expressionbar.d
        public void a(EmojiBean r1) {
        }
    }

    class e implements com.yy.game.module.gameroom.barrageview.a {
        final /* synthetic */ TeamGamePlayer a;

        e(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.barrageview.a
        public com.yy.hiyo.game.service.bean.j s() {
            return TeamGamePlayer.DR(this.a);
        }

        @Override // com.yy.game.module.gameroom.barrageview.a
        public void t(String r2) {
            TeamGamePlayer.CR(this.a, r2);
        }
    }

    class f implements com.yy.hiyo.game.service.callback.e {
        final /* synthetic */ TeamGamePlayer a;

        f(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.e
        public void a(DefaultBarrageResBean r2) {
            if (TeamGamePlayer.wR(this.a) == null) goto L6;
            TeamGamePlayer.wR(this.a).CO(r2.msgs);
            return;
        }
    }

    class g implements com.yy.hiyo.voice.base.roomvoice.a {
        final /* synthetic */ TeamGamePlayer a;

        g(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void Am(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void At(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void Mc(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void ZJ(com.yy.hiyo.voice.base.roomvoice.e r1, int r2, Object... r3) {
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void uC(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
        }
    }

    class h extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ TeamGamePlayer b;

        class a implements Runnable {
            final /* synthetic */ JsTeamExitBean a;
            final /* synthetic */ h b;

            a(h r1, JsTeamExitBean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.getType() != 1) goto L5;
                TeamGamePlayer r0 = this.b.b;
                int r1 = 9;
            L6:
                r0.cP(r1);
                return;
            L5:
                r0 = this.b.b;
                r1 = 5;
                goto L6
            }
        }

        h(TeamGamePlayer r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new a(this, (JsTeamExitBean) new com.google.gson.e().l(this.a, JsTeamExitBean.class)));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.hiyo.game.framework.k.g("teamGame", e);
        }
    }

    class i implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ TeamGamePlayer b;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b.cP(10);
            }
        }

        class b extends u.i {
            final /* synthetic */ Throwable a;
            final /* synthetic */ i b;

            b(i r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.cP(5);
                com.yy.hiyo.game.framework.k.g("teamGame", this.a);
            }
        }

        i(TeamGamePlayer r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JsTeamPlayAgainBean r0 = (JsTeamPlayAgainBean) new com.google.gson.e().l(this.a, JsTeamPlayAgainBean.class);     // Catch: Throwable -> L4
            TeamGamePlayer.yR(this.b, r0.getSeatNumber());     // Catch: Throwable -> L4
            u.W(new a(this));     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            u.W(new b(this, th));
        }
    }

    class j extends u.i {
        final /* synthetic */ TeamGamePlayer a;

        j(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.a(this.a.getActivity());
        }
    }

    class k extends u.i {
        final /* synthetic */ TeamGamePlayer a;

        k(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.iP() == null) goto L6;
            this.a.HR().wO(false);
            return;
        }
    }

    class l extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ TeamGamePlayer d;

        class a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ l b;

            a(l r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r0 = this.b.d.Z;
                if (r0 == null) goto L20;
                T r1 = r0.a;
                if (r1 == 0) goto L21;
                Iterator<RoomUserMicStatus> r2 = ((MultiplayerRoom) r1).getRoomUserMicStatusList().iterator();
                boolean r3 = false;
            L8:
                if (r2.hasNext() == false) goto L12;
                RoomUserMicStatus r4 = r2.next();
                if (r4.getUid() != this.a) goto L8;
                r3 = true;
                MicStatusBean r9 = new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0);
                com.yy.hiyo.game.service.c r5 = this.b.d.jP().d();
                l r6 = this.b;
                r5.Pf(r6.b, r6.c, CocosProxyType.micStatusQueryCallBack, r9);
                goto L8
            L12:
                if (r3 == true) goto L22;
                MicStatusBean r8 = new MicStatusBean(Long.valueOf(this.a), 0);
                com.yy.hiyo.game.service.c r7 = this.b.d.jP().d();
                l r10 = this.b;
                r7.Pf(r10.b, r10.c, CocosProxyType.micStatusQueryCallBack, r8);
                return;
            L22:
                return;
            L21:
                return;
            }
        }

        l(TeamGamePlayer r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r0 = this.d.Z;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.a == 0) goto L14;
            u.W(new a(this, ((GetRelationBean) com.yy.base.utils.json.a.j(this.a, GetRelationBean.class)).getUid()));     // Catch: Exception -> L8
            return;
        L8:
            e = move-exception;
            com.yy.hiyo.game.framework.k.b("teamGame", e.getMessage());
            return;
        }
    }

    class m implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ TeamGamePlayer a;

        m(TeamGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r3 = this.a.Z;
            if (r3 == null) goto L10;
            T r4 = r3.a;
            if (r4 != 0) goto L7;
            return;
        L7:
            if (((MultiplayerRoom) r4).mMyStatus.isMicOpen() == true) goto L12;
            T r5 = this.a.Z.a;
            ((MultiplayerRoom) r5).changeMicStatus(!((MultiplayerRoom) r5).mMyStatus.isMicOpen());
            return;
        L12:
            return;
        }
    }

    public TeamGamePlayer(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.e0 = new a(this);
        this.f0 = new com.yy.base.event.kvo.helper.a(this);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j AR(TeamGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ void BR(TeamGamePlayer r0) {
        r0.NR();
    }

    static /* synthetic */ void CR(TeamGamePlayer r0, String r1) {
        r0.PR(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j DR(TeamGamePlayer r0) {
        return r0.a;
    }

    private void ER(Boolean r4) {
        if (com.yy.base.g.f == false) goto L9;
        boolean r5 = d1.g("gameautofirstpagerandom", false);
        boolean r1 = d1.g("gameautofirstpage", false);
        d1.g("gameautoopen", false);
        if (r5 == true) goto L7;
        if (r1 == true) goto L7;
        return;
    L7:
        Message r6 = new Message();
        r6.what = com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST;
        r6.obj = this.a.getGameInfo().getGid();
        sendMessage(r6);
        return;
    }

    private void IR(@NonNull com.yy.hiyo.game.service.bean.j r6) {
        String r0 = (String) r6.getExtendValue("extend_channel_id", "");
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r1 = EnterParam.obtain(r0, 29);
        r1.pwdToken = (String) this.a.getExtendValue("KEY_CHANNEL_INVITE_TOKEN", "");
        r1.subPage = ((Boolean) r6.getExtendValue("from_game_hall", Boolean.FALSE)).booleanValue() ? 1 : 0;
        r2.obj = r1;
        sendMessage(r2);
    }

    private void KR() {
        ((n) getServiceManager().U(n.class)).Dy(this.a.getGameInfo().getGid(), new f(this));
        ((n) getServiceManager().U(n.class)).Im(this.e0);
        GameInfo r0 = this.a.getGameInfo();
        String r1 = this.a.getPlayerSessionId();
        if (r0.getVoiceType() != 1) goto L5;
        g r2 = new g(this);
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r3 = this.X.Ia(r1, 8, r2);
        this.Z = r3;
        this.d0 = ((MultiplayerRoom) r3.a).mMyStatus.isMicOpen();
        GR(this.Z);
    L7:
        if (r0.getVoiceType() == 1) goto L10;
        z.i().l(y.b(GameNotificationDef.TEAM_GAME_START, this.a.buildGameModel()));
    L10:
        if (this.Y.Jz(r0.getGid()) == true) goto L13;
        HR().wO(false);
        return;
    L13:
        return;
    L5:
        HR().xO(false);
        goto L7
    }

    private /* synthetic */ void LR(AbstractWindow r3) {
        if (r3 == null) goto L5;
        com.yy.base.logger.m.l("teamGame", "onWindowHidden_popWindow", new Object[0]);
        iP().m();
        return;
    }

    private void MR() {
        com.yy.hiyo.game.framework.k.h("teamGame", "onLoadFailToIM", new Object[0]);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        cP(4);
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FAIL.value(), 0, this.f966J);
    }

    private void NR() {
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r0 = this.Z;
        if (r0 == null) goto L13;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (((MultiplayerRoom) r1).mMyStatus.isMicOpen() == true) goto L9;
        com.yy.appbase.permission.helper.e.J(getActivity(), new m(this));
        return;
    L9:
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r2 = this.Z;
        if (r2 == null) goto L16;
        T r3 = r2.a;
        ((MultiplayerRoom) r3).changeMicStatus(!((MultiplayerRoom) r3).mMyStatus.isMicOpen());
        return;
    L16:
        return;
    }

    private void OR(boolean r8) {
        g1 r0 = g1.a;
        String r4 = "";
        String r1 = r0.e(this.mContext, "game_id", 0).getString("game_id", "");
        if (r8 == true) goto L5;
        GameDataModel.instance.postGameLeave(this.a.buildGameModel(), this.a.getFrom().getId());
    L9:
        SharedPreferences.Editor r9 = r0.e(this.mContext, "game_id", 0).edit();
        r9.putString("game_id", r4);
        r9.apply();
        return;
    L5:
        if (p1.G(r1) == false) goto L7;
        com.yy.yylite.commonbase.hiido.i.S("Crash_" + r0.e(this.mContext, "game_id", 0).getString("game_id", ""), 0, "");
    L7:
        r4 = this.a.getGameInfo().getGid();
        com.yy.game.gamemodule.teamgame.h.b((com.yy.hiyo.game.service.bean.teamgame.a) this.a);
        GameDataModel.instance.postGameMatch(this.a.buildGameModel());
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("entergame"));
        goto L9
    }

    private void PR(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        UserInfoKS r0 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 == null) goto L9;
        ((n) getServiceManager().U(n.class)).Rb(this.a.getPlayerSessionId(), r0, r4);
        return;
    }

    public static /* synthetic */ void tR(TeamGamePlayer r0, AbstractWindow r1) {
        r0.LR(r1);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j uR(TeamGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j vR(TeamGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.game.module.gameroom.barrageview.e wR(TeamGamePlayer r0) {
        return r0.W;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j xR(TeamGamePlayer r0) {
        return r0.a;
    }

    static /* synthetic */ int yR(TeamGamePlayer r0, int r1) {
        r0.a0 = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j zR(TeamGamePlayer r0) {
        return r0.a;
    }

    @Override // com.yy.game.module.gameroom.ui.g
    public com.yy.game.module.gameroom.expressionbar.b CC() {
        if (this.V != null) goto L6;
        this.V = new com.yy.game.module.gameroom.expressionbar.b(new d(this), getEnvironment());
    L6:
        return this.V;
    }

    public void FR(long r3, String r5) {
        UserSpeakStatus r6 = this.X.Mm().get(Long.valueOf(r3));
        if (r6 != null) goto L5;
        r6 = new UserSpeakStatus(r3, 0);
        this.X.Mm().put(Long.valueOf(r3), r6);
    L5:
        this.f0.e(r3 + "", r6);
    }

    public void GR(com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r4) {
        com.yy.hiyo.game.framework.k.h("teamGame", "bindingRoomData", new Object[0]);
        T r0 = r4.a;
        if (r0 == 0) goto L12;
        if (r0 == 0) goto L6;
        this.f0.d(((MultiplayerRoom) r0).mMyStatus);
    L6:
        this.f0.d(r4.a);
        if (((com.yy.hiyo.game.service.bean.teamgame.a) this.a).b() == null) goto L14;
        Iterator<UserInfoKS> r5 = ((com.yy.hiyo.game.service.bean.teamgame.a) this.a).b().iterator();
    L10:
        if (r5.hasNext() == false) goto L15;
        FR(r5.next().uid, "onSpeakStatusChange");
        goto L10
    L15:
        return;
    L14:
        return;
    }

    public com.yy.game.module.gameroom.topbar.k HR() {
        if (this.U != null) goto L6;
        this.U = new com.yy.game.module.gameroom.topbar.k(new c(this), getEnvironment());
    L6:
        return this.U;
    }

    @Override // com.yy.game.module.gameroom.ui.g
    public com.yy.game.module.gameroom.barrageview.e Hq() {
        if (this.W != null) goto L6;
        this.W = new com.yy.game.module.gameroom.barrageview.e(new e(this), getEnvironment());
    L6:
        return this.W;
    }

    public com.yy.hiyo.game.framework.core.gameview.f JR() {
        final com.yy.hiyo.game.framework.container.window.b r5 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        final Context r2 = this.mContext;
        final AbstractWindow.WindowLayerType r4 = AbstractWindow.WindowLayerType.USE_ALL_LAYER;
        AbsGameWindow r6 = new AnonymousClass14(this, r2, this, r4, r5);
        if (this.a.getGameInfo().getScreenDire() != 2) goto L5;
        int r0 = 0;
    L6:
        r6.setScreenOrientationType(r0);
        return new com.yy.hiyo.game.framework.core.gameview.f(r6, this.A);
    L5:
        r0 = 3;
        goto L6
    }

    @Override // com.yy.game.module.gameroom.ui.g
    public /* bridge */ /* synthetic */ com.yy.game.module.gameroom.topbar.b Ja() {
        return HR();
    }

    public void QR() {
        if (this.a.getGameInfo().getVoiceType() == 1) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r1 = this.Z;
        if (r1 == null) goto L13;
        T r2 = r1.a;
        if (r2 == 0) goto L13;
        Iterator<RoomUserMicStatus> r3 = ((MultiplayerRoom) r2).getRoomUserMicStatusList().iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        RoomUserMicStatus r4 = r3.next();
        r0.add(new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0));
    L13:
        jP().d().Hb(this.a.getPlayerSessionId(), CocosProxyType.onMicStatusChange.getEvent(), r0);
    }

    public synchronized void RR(UserSpeakStatus r5) {
        monitor-enter(this);
        if (r5 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L11
        r0.add(new GameUserSpeakStatus(r5.getUid(), r5.getStatus()));     // Catch: Throwable -> L11
        if (xP() == true) goto L9;
        jP().d().Hb(this.a.getPlayerSessionId(), CocosProxyType.appStateSpeaking.getEvent(), r0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void SR() {
        com.yy.hiyo.game.framework.k.h("teamGame", "unRoomDataBinding", new Object[0]);
        this.f0.a();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void WP(com.yy.hiyo.game.service.bean.j r7, int r8) {
        com.yy.hiyo.game.framework.k.h("teamGame", "onGameExited, exitType: " + r8, new Object[0]);
        GameInfo r1 = r7.getGameInfo();
        OR(false);
        if (iP() == null) goto L27;
        this.c0 = false;
        if (r7.mFrom != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L8;
        this.c0 = true;
        IR(r7);
        goto L27
    L8:
        if (r8 != 5) goto L16;
        this.c0 = false;
        if (iP() == null) goto L27;
        iP().m();
        if (this.a.getGameInfo().getVoiceType() == 1) goto L14;
        z.i().l(y.b(GameNotificationDef.TEAM_GAME_DESTORY, r7.buildGameModel()));
    L14:
        ER(Boolean.TRUE);
        goto L27
    L16:
        if (r8 != 9) goto L19;
        com.yy.hiyo.game.service.bean.l r2 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_GAME);
        r2.setGameInfo(r1);
        r2.x(((com.yy.hiyo.game.service.bean.teamgame.a) r7).a());
        r2.addExtendValue("coins_game_exit", Boolean.valueOf(this.f966J));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r1, r2);
        this.c0 = true;
        goto L27
    L19:
        if (r8 != 10) goto L24;
        com.yy.hiyo.game.service.bean.l r3 = new com.yy.hiyo.game.service.bean.l(GameContextDef$JoinFrom.FROM_PLAY_AGAIN);
        r3.setGameInfo(r1);
        r3.x(((com.yy.hiyo.game.service.bean.teamgame.a) r7).a());
        r3.addExtendValue("coins_game_exit", Boolean.valueOf(this.f966J));
        r3.y(r7.getPlayerSessionId());
        r3.z(this.a0);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).jf(r1, r3);
        if (iP() == null) goto L27;
    L26:
        iP().m();
        goto L27
    L24:
        if (r1.getVoiceType() == 1) goto L26;
        z.i().l(y.b(GameNotificationDef.TEAM_GAME_DESTORY, r7.buildGameModel()));
    L27:
        super.WP(r7, r8);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void YP() {
        super.YP();
        com.yy.game.gamemodule.teamgame.h.e((com.yy.hiyo.game.service.bean.teamgame.a) this.a, this.b0);
        com.yy.game.gamemodule.teamgame.h.c((com.yy.hiyo.game.service.bean.teamgame.a) this.a);
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FINISH.value(), 0, this.f966J);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void cP(int r3) {
        super.cP(r3);
        GameModel r4 = this.a.buildGameModel();
        GameDataModel.instance.postGameForceExit(r4, this.a.getFrom().getId());
        com.yy.game.gamemodule.teamgame.h.a((com.yy.hiyo.game.service.bean.teamgame.a) this.a);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void d() {
        super.d();
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.yy.hiyo.game.framework.module.growth.a.a.a(r1, new b(this));
        return;
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.a.getGameInfo().getGid();
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        cP(5);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(com.yy.hiyo.game.service.bean.j r10, int r11) {
        super.kQ(r10, r11);
        if (r11 != 2) goto L7;
        com.yy.hiyo.game.framework.report.h.m(r10.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), r10.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.EXECPTION_FINISH.value(), 0, this.f966J);
    L5:
        cP(5);
        return;
    L7:
        if (r11 != 1) goto L15;
        String r7 = r10.getGameResult();
        com.yy.hiyo.game.framework.k.h("teamGame", "GAME_PK_FINISH:" + r7, new Object[0]);
        com.yy.hiyo.game.framework.report.h.l(r10.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), r10.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.FINISH.value(), 0, r7, this.f966J);
        if (com.yy.base.g.f == false) goto L16;
        boolean r12 = d1.g("gameautofirstpagerandom", false);
        boolean r13 = d1.g("gameautofirstpage", false);
        d1.g("gameautoopen", false);
        if (r12 == true) goto L5;
        if (r13 == true) goto L5;
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(com.yy.hiyo.game.service.bean.j r11, int r12) {
        com.yy.hiyo.game.framework.k.h("teamGame", "onLoadGameFinishInner, finishType = " + r12, new Object[0]);
        if (r12 != 2) goto L13;
        if (com.yy.base.g.f == false) goto L11;
        boolean r1 = d1.g("gameautofirstpage", false);
        boolean r13 = d1.g("gameautoopen", false);
        if (r1 == true) goto L20;
        if (r13 == false) goto L11;
    L20:
        cP(5);
    L21:
        if (r12 == 0) goto L24;
        com.yy.game.gamemodule.teamgame.h.d((com.yy.hiyo.game.service.bean.teamgame.a) this.a, this.b0);
        return;
    L24:
        return;
    L11:
        MR();
        goto L21
    L13:
        if (r12 != 3) goto L21;
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.OVER_TIME.value(), 0, this.f966J);
        if (iP() != null) goto L18;
        return;
    L18:
        if (com.yy.base.g.f == false) goto L20;
        d1.g("gameautofirstpage", false);
        d1.g("gameautoopen", false);
        goto L20
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void mQ(com.yy.hiyo.game.service.bean.j r3) {
        super.mQ(r3);
        GameDataModel.instance.postGameJoin(this.a.buildGameModel(), this.a.getFrom().getId());
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(com.yy.hiyo.game.service.bean.j r5) {
        com.yy.hiyo.game.framework.k.h("teamGame", "onPreloadGame", new Object[0]);
        if (r5.getGameInfo() != null) goto L6;
        return 1;
    L6:
        return 0;
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onMyMicStatusChange(com.yy.base.event.kvo.b r4) {
        RoomUserMicStatus r5 = (RoomUserMicStatus) r4.t();
        if (r5 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.game.framework.k.a("teamGame", "RoomUserMicStatus %s", new Object[]{Boolean.valueOf(r5.isMicOpen())});
        HR().BO(r5.isMicOpen());
        QR();
    }

    @KvoMethodAnnotation(name = "mRoomUserMicStatusList", sourceClass = AbsVoiceRoom.class, thread = 1)
    public void onRoomMicStatusChanged(com.yy.base.event.kvo.b r1) {
        QR();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = UserSpeakStatus.class, thread = 1)
    public void onSpeakStatusChange(com.yy.base.event.kvo.b r2) {
        UserSpeakStatus r3 = (UserSpeakStatus) r2.t();
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r0 = this.Z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a == 0) goto L9;
        RR(r3);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r4) {
        super.onWindowDetach(r4);
        ((n) getServiceManager().U(n.class)).kH(this.e0);
        if (this.a.getGameInfo().getVoiceType() != 1) goto L10;
        com.yy.hiyo.voice.base.roomvoice.e<MultiplayerRoom> r5 = this.Z;
        if (r5 == null) goto L10;
        T r6 = r5.a;
        if (r6 == 0) goto L10;
        boolean r7 = ((MultiplayerRoom) r6).mMyStatus.isMicOpen();
        SR();
        this.X.m6(this.Z, 5);
        com.yy.game.gamemodule.teamgame.h.f((com.yy.hiyo.game.service.bean.teamgame.a) this.a, this.d0, r7);
    L10:
        if (this.W != null) goto L12;
        return;
    L12:
        if (iP() == null) goto L16;
        this.W.onWindowDetach(iP().h());
        this.W = null;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(final AbstractWindow r5) {
        super.onWindowHidden(r5);
        com.yy.hiyo.game.framework.k.h("teamGame", "onWindowHidden mIsHiddenFinish：" + this.c0, new Object[0]);
        if (iP() != null) goto L5;
        return;
    L5:
        if (r5 == iP().h()) goto L7;
        return;
    L7:
        if (this.c0 == false) goto L12;
        u.W(new com.yy.game.gamemodule.teamgame.g(this, r5));
        this.c0 = false;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 != 4) goto L8;
        if (r4.getAction() != 1) goto L8;
        return true;
    L8:
        return super.onWindowKeyEvent(r3, r4);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[]{CocosProxyType.teamExit, CocosProxyType.teamPlayAgain, CocosProxyType.hideKeyboard, CocosProxyType.getOpenScene, CocosProxyType.hideBackBtn, CocosProxyType.micStatusQuery, CocosProxyType.gameForceExit, CocosProxyType.showInputBarrageView, CocosProxyType.updateBarrageViewTopPosition, CocosProxyType.postGameResult};
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@NotNull com.yy.hiyo.game.service.bean.j r7) {
        super.qQ(r7);
        this.a.getGameInfo().getVoiceType();
        this.X = (com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class);
        this.Y = new com.yy.game.gamemodule.teamgame.teammatch.provider.d(getEnvironment(), this.a.getGameInfo().getGid());
        this.b0 = System.currentTimeMillis();
        if (iP() == null) goto L5;
        iP().f();
        iP().A();
    L5:
        KR();
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - this.b0), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.GAME_START.value(), 0, this.f966J);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r11, long r12, int r14, Vector<String> r15) {
        super.rQ(r11, r12, r14, r15);
        if (r15 != null) goto L5;
    L7:
        String r16 = "";
    L8:
        String r3 = r16;
        com.yy.hiyo.game.framework.k.h("teamGame", "JScall type = %s,reqJson=%S", new Object[]{Integer.valueOf(r14), r3});
        if (CocosProxyType.teamExit.getEvent() != r14) goto L13;
        Runnable r13 = new h(this, r3);
    L11:
        u.q(r13);
        return;
    L13:
        if (CocosProxyType.teamPlayAgain.getEvent() != r14) goto L16;
        r13 = new i(this, r3);
        goto L11
    L16:
        if (CocosProxyType.hideKeyboard.getEvent() != r14) goto L20;
        com.yy.hiyo.game.framework.k.h("teamGame", "hideKeyboard event = %s", new Object[]{Integer.valueOf(r14)});
        Runnable r17 = new j(this);
    L18:
        u.W(r17);
        return;
    L20:
        if (CocosProxyType.getOpenScene.getEvent() != r14) goto L23;
        OpenSceneBean r9 = new OpenSceneBean();
        r9.setOpenScene(this.a.getFrom().getId());
        jP().d().Pf(r11, r12, CocosProxyType.getOpenSceneCallBack, r9);
        return;
    L23:
        if (CocosProxyType.hideBackBtn.getEvent() != r14) goto L26;
        r17 = new k(this);
        goto L18
    L26:
        if (CocosProxyType.gameForceExit.getEvent() != r14) goto L29;
        cP(9);
        return;
    L29:
        if (CocosProxyType.micStatusQuery.getEvent() != r14) goto L32;
        u.q(new l(this, r3, r11, r12));
        return;
    L32:
        if (CocosProxyType.showInputBarrageView.getEvent() != r14) goto L37;
        com.yy.game.module.gameroom.barrageview.e r18 = this.W;
        if (r18 == null) goto L48;
        r18.DO();
        return;
    L48:
        return;
    L37:
        if (CocosProxyType.updateBarrageViewTopPosition.getEvent() != r14) goto L41;
        com.yy.game.module.gameroom.barrageview.e r19 = this.W;
        if (r19 == null) goto L50;
        r19.FO(r3);
        return;
    L50:
        return;
    L41:
        CocosProxyType.postGameResult.getEvent();
        return;
    L5:
        if (r15.size() <= 0) goto L7;
        r16 = r15.get(0);
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return JR();
    }

    @Override // com.yy.game.gamemodule.teamgame.e
    public void yE(RelativeLayout r6) {
        GameInfo r0 = this.a.getGameInfo();
        if (r0.getScreenDire() != 1) goto L12;
        if (r0.getRoomTemplate() != 1) goto L8;
        com.yy.game.module.gameroom.ui.a r1 = new com.yy.game.module.gameroom.ui.i(getActivity(), r6);
    L21:
        if (r1 == null) goto L24;
        r1.h(this);
        r1.l(r0);
        return;
    L24:
        return;
    L8:
        if (r0.getRoomTemplate() != 3) goto L10;
        r1 = new com.yy.game.module.gameroom.ui.c(getActivity(), r6);
        goto L21
    L10:
        r1 = new com.yy.game.module.gameroom.ui.b(getActivity(), r6);
        goto L21
    L12:
        if (r0.getScreenDire() == 2) goto L14;
        r1 = null;
        goto L21
    L14:
        if (r0.getRoomTemplate() != 1) goto L17;
        r1 = new com.yy.game.module.gameroom.ui.e(getActivity(), r6);
        goto L21
    L17:
        if (r0.getRoomTemplate() != 3) goto L19;
        r1 = new com.yy.game.module.gameroom.ui.c(getActivity(), r6);
        goto L21
    L19:
        r1 = new com.yy.game.module.gameroom.ui.b(getActivity(), r6);
        goto L21
    }
}
