package com.yy.game.gamemodule.pkgame;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.IGameMsgListener;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.game.framework.module.common.GameProfileCardPresenter;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.hiyo.voice.base.roomvoice.MultiplayerRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class a extends PkGamePlayer {
    UserInfoKS A0;
    UserInfoKS B0;
    UserInfoKS C0;
    UserInfoKS D0;
    boolean E0;
    private com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> F0;
    com.yy.game.module.gameroom.ui.g G0;
    private IGameMsgListener H0;
    com.yy.game.module.gameroom.topbar.j z0;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$a, reason: collision with other inner class name */
    class C0877a implements com.yy.game.module.gameroom.ui.g {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$a$a, reason: collision with other inner class name */
        class C0878a implements com.yy.game.module.gameroom.topbar.i {
            final /* synthetic */ C0877a a;

            C0878a(C0877a r1) {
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
                a.lU(this.a.a);
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$a$b */
        class b implements com.yy.game.module.gameroom.expressionbar.d {
            final /* synthetic */ C0877a a;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$a$b$a, reason: collision with other inner class name */
            class RunnableC0879a implements Runnable {
                final /* synthetic */ EmojiBean a;
                final /* synthetic */ b b;

                RunnableC0879a(b r1, EmojiBean r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.b.a.a;
                    if (r0.l0 == true) goto L5;
                    ((com.yy.appbase.service.t) r0.getServiceManager().U(com.yy.appbase.service.t.class)).Oo();
                L5:
                    a r1 = this.b.a.a;
                    r1.l0 = true;
                    ((com.yy.hiyo.game.service.n) r1.getServiceManager().U(com.yy.hiyo.game.service.n.class)).r8(com.yy.base.utils.json.a.o(this.a), a.pV(this.b.a.a).getPlayerSessionId(), 1);
                }
            }

            b(C0877a r1) {
                this.a = r1;
            }

            @Override // com.yy.game.module.gameroom.expressionbar.d
            public void a(EmojiBean r4) {
                if (r4 != null) goto L5;
                return;
            L5:
                if (a.mU(this.a.a).getOtherUserInfo() != null) goto L7;
            L9:
                Object r0 = this.a.a.m0;
                if ((r0 instanceof com.yy.game.module.gameroom.ui.f) == false) goto L12;
                ((com.yy.game.module.gameroom.ui.f) r0).c(r4);
            L12:
                com.yy.base.taskexecutor.u.q(new RunnableC0879a(this, r4));
                return;
            L7:
                if (a.xU(this.a.a).getGameInfo() == null) goto L9;
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "emoji").p("emoji_id", String.valueOf(r4.getId())).p("act_uid", String.valueOf(a.eV(this.a.a).getOtherUserInfo().uid)).p("roomid", a.TU(this.a.a).getPlayerSessionId()).p("gid", a.IU(this.a.a).getGameInfo().getGid()));
                goto L9
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$a$c */
        class c implements com.yy.game.module.gameroom.barrageview.a {
            final /* synthetic */ C0877a a;

            c(C0877a r1) {
                this.a = r1;
            }

            @Override // com.yy.game.module.gameroom.barrageview.a
            public com.yy.hiyo.game.service.bean.j s() {
                return a.wV(this.a.a);
            }

            @Override // com.yy.game.module.gameroom.barrageview.a
            public void t(String r4) {
                if (TextUtils.isEmpty(r4) == false) goto L5;
                return;
            L5:
                UserInfoKS r0 = ((g0) this.a.a.getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
                if (r0 == null) goto L9;
                ((com.yy.hiyo.game.service.n) this.a.a.getServiceManager().U(com.yy.hiyo.game.service.n.class)).Rb(a.vV(this.a.a).getPlayerSessionId(), r0, r4);
                return;
            }
        }

        C0877a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.gameroom.ui.g
        public synchronized com.yy.game.module.gameroom.expressionbar.b CC() {
            monitor-enter(this);
            a r0 = this.a;     // Catch: Throwable -> L9
            if (r0.V != null) goto L6;
            r0.V = new com.yy.game.module.gameroom.expressionbar.b(new b(this), this.a.getEnvironment());     // Catch: Throwable -> L9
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
            a r0 = this.a;     // Catch: Throwable -> L9
            if (r0.W != null) goto L6;
            r0.W = new com.yy.game.module.gameroom.barrageview.e(new c(this), this.a.getEnvironment());     // Catch: Throwable -> L9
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
            return a();
        }

        public synchronized com.yy.game.module.gameroom.topbar.j a() {
            monitor-enter(this);
            a r0 = this.a;     // Catch: Throwable -> L9
            if (r0.z0 != null) goto L6;
            r0.z0 = new com.yy.game.module.gameroom.topbar.j(new C0878a(this), this.a.getEnvironment());     // Catch: Throwable -> L9
        L6:
            com.yy.game.module.gameroom.topbar.j r1 = this.a.z0;     // Catch: Throwable -> L9
            monitor-exit(this);
            return r1;
        L9:
            th = move-exception;
            throw th;
        }
    }

    class b implements IGameMsgListener {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$b$a, reason: collision with other inner class name */
        class RunnableC0880a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ b d;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$b$a$a, reason: collision with other inner class name */
            class RunnableC0881a implements Runnable {
                final /* synthetic */ EmojiBean a;
                final /* synthetic */ RunnableC0880a b;

                RunnableC0881a(RunnableC0880a r1, EmojiBean r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    EmojiBean r0 = this.a;
                    if (r0 == null) goto L16;
                    RunnableC0880a r1 = this.b;
                    a r2 = r1.d.a;
                    Object r3 = r2.m0;
                    if ((r3 instanceof com.yy.game.module.gameroom.ui.f) == true) goto L7;
                    return;
                L7:
                    if (r1.c != r2.B0.uid) goto L9;
                    ((com.yy.game.module.gameroom.ui.f) r3).a(r0);
                L9:
                    RunnableC0880a r4 = this.b;
                    long r5 = r4.c;
                    a r6 = r4.d.a;
                    if (r5 != r6.C0.uid) goto L12;
                    ((com.yy.game.module.gameroom.ui.f) r6.m0).b(this.a);
                L12:
                    RunnableC0880a r7 = this.b;
                    long r8 = r7.c;
                    a r9 = r7.d.a;
                    if (r8 != r9.D0.uid) goto L18;
                    ((com.yy.game.module.gameroom.ui.f) r9.m0).d(this.a);
                    return;
                L18:
                    return;
                }
            }

            RunnableC0880a(b r1, String r2, String r3, long r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (p1.m(this.a, a.xV(this.d.a).getPlayerSessionId()) == true) goto L5;
                return;
            L5:
                com.yy.base.taskexecutor.u.W(new RunnableC0881a(this, (EmojiBean) com.yy.base.utils.json.a.j(this.b, EmojiBean.class)));
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$b$b, reason: collision with other inner class name */
        class RunnableC0882b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ BarrageInfo c;
            final /* synthetic */ b d;

            /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.a$b$b$a, reason: collision with other inner class name */
            class RunnableC0883a implements Runnable {
                final /* synthetic */ RunnableC0882b a;

                RunnableC0883a(RunnableC0882b r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RunnableC0882b r0 = this.a;
                    BarrageInfo r1 = r0.c;
                    if (r1 != null) goto L5;
                    return;
                L5:
                    if (r1.user != null) goto L7;
                    return;
                L7:
                    if (r1.mDanmu == null) goto L16;
                    a r2 = r0.d.a;
                    com.yy.game.module.gameroom.barrageview.e r3 = r2.W;
                    if (r3 == null) goto L17;
                    com.yy.game.module.gameroom.barrageview.d r4 = r3.BO(a.pU(r2).getGameInfo());
                    if (r4 == null) goto L18;
                    BarrageInfo r5 = this.a.c;
                    r4.U(r5.user.avatar, r5.mDanmu.txt, -16126);
                    return;
                L18:
                    return;
                L17:
                    return;
                }
            }

            RunnableC0882b(b r1, int r2, String r3, BarrageInfo r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == 1) goto L5;
            L11:
                com.yy.base.taskexecutor.u.W(new RunnableC0883a(this));
                return;
            L5:
                if (TextUtils.isEmpty(this.b) == true) goto L11;
                if (TextUtils.isEmpty(a.nU(this.d.a).getPlayerSessionId()) == true) goto L11;
                if (this.b.equals(a.oU(this.d.a).getPlayerSessionId()) == true) goto L11;
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onBarrageNotify(BarrageInfo r2, String r3, int r4) {
            com.yy.base.taskexecutor.u.q(new RunnableC0882b(this, r4, r3, r2));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("Pk2v2GamePlayer", e);
        }

        @Override // com.yy.hiyo.game.base.IGameMsgListener
        public void onExpressBrocstNotify(String r8, long r9, String r11) {
            com.yy.base.taskexecutor.u.q(new RunnableC0880a(this, r8, r11, r9));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("Pk2v2GamePlayer", e);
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

    class c extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ a d;

        c(a r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.qU(this.d) != null) goto L5;
            return;
        L5:
            if (a.qU(this.d).a == 0) goto L34;
            long r2 = ((GetRelationBean) com.yy.base.utils.json.a.j(this.a, GetRelationBean.class)).getUid();     // Catch: Exception -> L23
            if (a.qU(this.d) != null) goto L9;
            return;
        L9:
            if (a.qU(this.d).a == 0) goto L36;
            Iterator<RoomUserMicStatus> r0 = a.qU(this.d).a.getRoomUserMicStatusList().iterator();     // Catch: Exception -> L23
            boolean r5 = false;
        L12:
            if (r0.hasNext() == false) goto L20;
            RoomUserMicStatus r6 = r0.next();     // Catch: Exception -> L23
            if (r6.getUid() != r2) goto L12;
            Long r7 = Long.valueOf(r6.getUid());     // Catch: Exception -> L23
            if (r6.isMicOpen() == false) goto L18;
            int r8 = 1;
        L19:
            MicStatusBean r9 = new MicStatusBean(r7, r8);     // Catch: Exception -> L23
            this.d.jP().d().Pf(this.b, this.c, CocosProxyType.micStatusQueryCallBack, r9);     // Catch: Exception -> L23
            r5 = true;
            goto L12
        L18:
            r8 = 0;
            goto L19
        L20:
            if (r5 == true) goto L37;
            MicStatusBean r11 = new MicStatusBean(Long.valueOf(r2), 0);     // Catch: Exception -> L23
            this.d.jP().d().Pf(this.b, this.c, CocosProxyType.micStatusQueryCallBack, r11);     // Catch: Exception -> L23
            return;
        L37:
            return;
        L36:
            return;
        L23:
            e = move-exception;
            com.yy.base.logger.m.e("Pk2v2GamePlayer", e);
            return;
        }
    }

    class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r2) {
            if (a.qU(this.a) != null) goto L5;
            return;
        L5:
            if (a.qU(this.a).a != 0) goto L7;
            return;
        L7:
            if (a.qU(this.a).a.mMyStatus.isMicOpen() == true) goto L12;
            a.qU(this.a).a.changeMicStatus(!a.qU(this.a).a.mMyStatus.isMicOpen());
            return;
        }
    }

    class e extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.uV(this.a);
        }
    }

    class f implements Runnable {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.cP(1);
        }
    }

    public class g extends PkGamePlayer.k {
        final /* synthetic */ a b;

        public g(a r1) {
            this.b = r1;
            super(r1);
        }

        @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer.k
        void a(boolean r14) {
            g1 r0 = g1.a;
            String r4 = "";
            String r1 = r0.e(a.rU(this.b), "game_id", 0).getString("game_id", "");
            if (r14 == true) goto L5;
            GameDataModel.instance.postGameLeave(a.wU(this.b), a.yU(this.b).getFrom().getId());
            if (a.qU(this.b).a == 0) goto L20;
            if (a.qU(this.b).a.mMyStatus.isMicOpen() == false) goto L20;
            a r15 = this.b;
            if (r15.e0 <= 0) goto L18;
            r15.f0 = Math.abs((System.currentTimeMillis() - this.b.e0) / 1000);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "end_mic").p("link_time", String.valueOf(this.b.f0)).p("act_uid", String.valueOf(this.b.B0.uid)).p("roomid", a.AU(this.b).getPlayerSessionId()).p("gid", a.zU(this.b).getGameInfo().getGid()));
        L18:
            this.b.e0 = 0;
        L20:
            if (a.BU(this.b).getGameInfo() == null) goto L22;
            com.yy.base.logger.m.l("Pk2v2GamePlayer", "GAME_ROOM_leave,current_gid=%s,room_id=%s", new Object[]{a.CU(this.b).getGameInfo().getGid(), a.DU(this.b).getPlayerSessionId()});
        L22:
            SharedPreferences.Editor r16 = r0.e(a.EU(this.b), "game_id", 0).edit();
            r16.putString("game_id", r4);
            r16.apply();
            return;
        L5:
            if (p1.G(r1) == false) goto L7;
            com.yy.yylite.commonbase.hiido.i.S("Crash_" + r0.e(a.sU(this.b), "game_id", 0).getString("game_id", ""), 0, "");
        L7:
            r4 = a.tU(this.b).getGameInfo().getGid();
            if (a.uU(this.b).getGameInfo() == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load").p("gid", r4).p("game_type", String.valueOf(a.vU(this.b).getGameInfo().getGameMode())));
        L10:
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("entergame"));
            goto L22
        }

        @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer.k
        void b() {
            if (a.jV(this.b) != null) goto L5;
            return;
        L5:
            if (a.kV(this.b).getOtherUserInfo() != null) goto L7;
            return;
        L7:
            if (a.lV(this.b).getGameInfo() == null) goto L14;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "ext").p("act_uid", String.valueOf(a.oV(this.b).getOtherUserInfo().uid)).p("roomid", a.nV(this.b).getPlayerSessionId()).p("gid", a.mV(this.b).getGameInfo().getGid()));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("is_exit", "1").p("game_type", String.valueOf(a.rV(this.b).getGameInfo().getGameMode())).p("gid", a.qV(this.b).getGameInfo().getGid()));
            if (this.b.mP() != 2) goto L15;
            GameDataModel.instance.postGameForceExit(a.sV(this.b).buildGameModel(), a.tV(this.b).getFrom().getId());
            return;
        L15:
            return;
        }

        @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer.k
        void d() {
            if (a.aV(this.b).getGameInfo() == null) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_fail").p("match_time", String.valueOf(System.currentTimeMillis() - a.dV(this.b))).p("gid", a.cV(this.b).getGameInfo().getGid()).p("game_type", String.valueOf(a.bV(this.b).getGameInfo().getGameMode())));
        L5:
            com.yy.hiyo.game.framework.report.h.m(a.fV(this.b).buildGameModel(), (int) (System.currentTimeMillis() - a.gV(this.b)), a.hV(this.b).getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FAIL.value(), 0, a.iV(this.b));
        }

        @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer.k
        void e() {
            if (a.MU(this.b).getGameInfo() == null) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023773").p("function_id", "load_success").p("match_time", String.valueOf(System.currentTimeMillis() - a.PU(this.b))).p("gid", a.OU(this.b).getGameInfo().getGid()).p("game_type", String.valueOf(a.NU(this.b).getGameInfo().getGameMode())));
        L6:
            if (a.QU(this.b).getGameInfo() != null) goto L8;
        L10:
            com.yy.hiyo.game.framework.report.h.m(a.WU(this.b).buildGameModel(), (int) (System.currentTimeMillis() - a.XU(this.b)), a.YU(this.b).getFrom().getId(), GameStateDef$GAME_FINISH_REASON.LOAD_FINISH.value(), 0, a.ZU(this.b));
            return;
        L8:
            if (a.RU(this.b).getOtherUserInfo() == null) goto L10;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "show").p("act_uid", String.valueOf(a.VU(this.b).getOtherUserInfo().uid)).p("roomid", a.UU(this.b).getPlayerSessionId()).p("gid", a.SU(this.b).getGameInfo().getGid()));
            goto L10
        }

        @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer.k
        void g() {
            if (a.FU(this.b).getGameInfo() != null) goto L5;
            return;
        L5:
            if (a.GU(this.b).getGameInfo().isQuickNews() == true) goto L7;
            return;
        L7:
            if (a.HU(this.b).getOtherUserInfo() == null) goto L12;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", "quick_msg_show").p("act_uid", String.valueOf(a.LU(this.b).getOtherUserInfo().uid)).p("roomid", a.KU(this.b).getPlayerSessionId()).p("gid", a.JU(this.b).getGameInfo().getGid()));
            return;
        }
    }

    public a(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.G0 = new C0877a(this);
        this.H0 = new b(this);
        this.X = new g(this);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j AU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j BU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j CU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j DU(a r0) {
        return r0.a;
    }

    static /* synthetic */ Context EU(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j FU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j GU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j HU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j IU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j JU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j KU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j LU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j MU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j NU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j OU(a r0) {
        return r0.a;
    }

    static /* synthetic */ long PU(a r2) {
        return r2.E;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j QU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j RU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j SU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j TU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j UU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j VU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j WU(a r0) {
        return r0.a;
    }

    static /* synthetic */ long XU(a r2) {
        return r2.E;
    }

    private void YT() {
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.F0;
        if (r0 == null) goto L16;
        T r1 = r0.a;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (r1.mMyStatus.isMicOpen() == true) goto L9;
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.B0.uid)).p("roomid", this.a.getPlayerSessionId()).q(com.yy.hiyo.game.service.bean.b.a(this.a)).p("gid", this.a.getGameInfo().getGid());
        r2.p("function_id", "strat_mic");
        com.yy.yylite.commonbase.hiido.i.O(r2);
        com.yy.appbase.permission.helper.e.J(getActivity(), new d(this));
        return;
    L9:
        this.f0 = Math.abs((System.currentTimeMillis() - this.e0) / 1000);
        if (this.a.getGameInfo() != null) goto L12;
    L14:
        this.e0 = 0;
        T r3 = this.F0.a;
        r3.changeMicStatus(!r3.mMyStatus.isMicOpen());
        return;
    L12:
        if (this.e0 <= 0) goto L14;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.B0.uid)).p("roomid", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid()).p("function_id", "end_mic"));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("link_time", String.valueOf(this.f0)).p("act_uid", String.valueOf(this.B0.uid)).p("roomid", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid()).p("function_id", "off_mic"));
        goto L14
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j YU(a r0) {
        return r0.a;
    }

    static /* synthetic */ boolean ZU(a r0) {
        return r0.f966J;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j aV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j bV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j cV(a r0) {
        return r0.a;
    }

    static /* synthetic */ long dV(a r2) {
        return r2.E;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j eV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j fV(a r0) {
        return r0.a;
    }

    static /* synthetic */ long gV(a r2) {
        return r2.E;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j hV(a r0) {
        return r0.a;
    }

    static /* synthetic */ boolean iV(a r0) {
        return r0.f966J;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j jV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j kV(a r0) {
        return r0.a;
    }

    static /* synthetic */ void lU(a r0) {
        r0.YT();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j lV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j mU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j mV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j nU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j nV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j oU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j oV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j pU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j pV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e qU(a r0) {
        return r0.F0;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j qV(a r0) {
        return r0.a;
    }

    static /* synthetic */ Context rU(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j rV(a r0) {
        return r0.a;
    }

    static /* synthetic */ Context sU(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j sV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j tU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j tV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j uU(a r0) {
        return r0.a;
    }

    static /* synthetic */ void uV(a r0) {
        r0.OQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j vU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j vV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j wU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j wV(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j xU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j xV(a r0) {
        return r0.a;
    }

    private void yT(com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r4) {
        com.yy.base.logger.m.l("Pk2v2GamePlayer", "bindingRoomData", new Object[0]);
        T r0 = r4.a;
        if (r0 == 0) goto L6;
        this.w0.f(r0.mMyStatus, 1);
        this.w0.d(r4.a);
        yV(this.A0.uid);
        yV(this.B0.uid);
        yV(this.C0.uid);
        yV(this.D0.uid);
        return;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j yU(a r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j zU(a r0) {
        return r0.a;
    }

    private void zV(String r8, long r9, String r11) {
        com.yy.base.taskexecutor.u.q(new c(this, r11, r8, r9));
    }

    public void AV() {
        com.yy.base.logger.m.l("Pk2v2GamePlayer", "unRoomDataBinding", new Object[0]);
        this.w0.a();
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    void BT() {
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).kH(this.H0);
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.F0;
        if (r0 == null) goto L11;
        T r1 = r0.a;
        if (r1 == 0) goto L11;
        if (r1.getMyStatus().isMicOpen() == false) goto L11;
        if (this.F0.a.getOtherStatus().isMicOpen() == false) goto L11;
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).WJ();
    L11:
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r2 = this.F0;
        if (r2 != null) goto L14;
        return;
    L14:
        if (r2.a != 0) goto L16;
        return;
    L16:
        if (this.a.getGameInfo() == null) goto L21;
        this.X.f(this.F0);
        AV();
        this.c0.m6(this.F0, 5);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    public void DT(com.yy.hiyo.game.service.bean.j r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", this.B0.uid);
        r1.putString("im_game_id", r6.getGameInfo().getGid());
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_scene", 1);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        sendMessageSync(r0);
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    void ET() {
        if ((this.a.getPkMatchContext() instanceof com.yy.hiyo.game.service.bean.d) == false) goto L5;
        com.yy.hiyo.game.service.bean.d r0 = new com.yy.hiyo.game.service.bean.d(GameContextDef$JoinFrom.FROM_GAME);
        r0.t(((com.yy.hiyo.game.service.bean.d) this.a.getPkMatchContext()).p());
        r0.w(((com.yy.hiyo.game.service.bean.d) this.a.getPkMatchContext()).s());
        r0.setExtendData(new ConcurrentHashMap(this.a.getPkMatchContext().getExtendData()));
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(this.a.getGameInfo(), r0, null);
        return;
    L5:
        this.g0 = false;
        iP().m();
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    public void GT() {
        com.yy.hiyo.voice.base.roomvoice.e r0 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(this.Z, 8, null);
        this.F0 = r0;
        yT(r0);
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Im(this.H0);
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    public void HT(com.yy.hiyo.game.service.bean.j r1) {
        this.Z = r1.getPlayerSessionId();
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    public void JT(com.yy.hiyo.game.service.bean.j r2) {
        if ((r2 instanceof com.yy.hiyo.game.service.bean.e) == false) goto L8;
        com.yy.hiyo.game.service.bean.e r3 = (com.yy.hiyo.game.service.bean.e) r2;
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        com.yy.game.module.gameroom.topbar.j r4 = this.z0;
        if (r4 == null) goto L9;
        r4.yO(this.A0);
        this.z0.wO(this.B0);
        this.z0.BO(this.C0);
        this.z0.DO(this.D0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int MQ() {
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.user_escape), 0);
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.NOT_START.value(), 0, this.f966J);
        if (this.a.getFrom().getId() != IGameService.GAME_FROM.FROM_IM.value()) goto L5;
        return 1;
    L5:
        if (this.a.getFrom().getId() == IGameService.GAME_FROM.FROM_NOTIFY.value()) goto L11;
        return 6;
    L11:
        return 1;
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    void XT() {
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        com.yy.base.taskexecutor.u.t(new e(this), new f(this));
        this.X.d();
    }

    public void bU() {
        if (this.a.getGameInfo().getVoiceType() == 1) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r1 = this.F0;
        if (r1 == null) goto L13;
        T r2 = r1.a;
        if (r2 == 0) goto L13;
        Iterator<RoomUserMicStatus> r3 = r2.getRoomUserMicStatusList().iterator();
    L11:
        if (r3.hasNext() == false) goto L13;
        RoomUserMicStatus r4 = r3.next();
        r0.add(new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0));
    L13:
        jP().d().Hb(this.a.getPlayerSessionId(), CocosProxyType.onMicStatusChange.getEvent(), r0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public synchronized void cP(int r3) {
        monitor-enter(this);
        if (r3 == 2) goto L18;
    L12:
        super.cP(r3);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L18:
    L15:
        th = move-exception;
        throw th;
    L6:
        if (this.E0 == true) goto L12;
        if (lP() < 6) goto L12;
        super.cP(4);     // Catch: Throwable -> L15
        monitor-exit(this);
    }

    public synchronized void dU(UserSpeakStatus r5) {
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

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer, com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(com.yy.hiyo.game.service.bean.j r2) {
        super.oQ(r2);
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).aO(this.a.getPlayerSessionId());
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer, com.yy.hiyo.game.framework.core.player.d0
    public int oR(com.yy.hiyo.game.service.bean.j r9) {
        boolean r0 = r9 instanceof com.yy.hiyo.game.service.bean.e;
        if (r0 == false) goto L14;
        com.yy.hiyo.game.service.bean.e r2 = (com.yy.hiyo.game.service.bean.e) r9;
        if (r2.a() != null) goto L7;
    L12:
        return 1;
    L7:
        if (r2.b() == null) goto L12;
        if (this.a.getGameInfo() == null) goto L12;
        if (p1.E(r9.getGameUrl()) == true) goto L12;
    L14:
        if (r0 == false) goto L39;
        com.yy.hiyo.game.service.bean.e r10 = (com.yy.hiyo.game.service.bean.e) r9;
        Iterator<UserInfoKS> r1 = r10.b().values().iterator();
        int r3 = 0;
    L17:
        if (r1.hasNext() == false) goto L23;
        UserInfoKS r4 = r1.next();
        if (r3 != 0) goto L21;
        this.C0 = r4;
    L22:
        r3 = r3 + 1;
        goto L17
    L21:
        this.D0 = r4;
        goto L22
    L23:
        Iterator<UserInfoKS> r11 = r10.a().values().iterator();
    L25:
        if (r11.hasNext() == false) goto L31;
        UserInfoKS r5 = r11.next();
        if (r5.uid != com.yy.appbase.account.b.n()) goto L28;
        this.A0 = r5;
        goto L25
    L28:
        this.B0 = r5;
        goto L25
    L31:
        if (this.A0 != null) goto L33;
    L38:
        return 1;
    L33:
        if (this.B0 == null) goto L38;
        if (this.D0 == null) goto L38;
        if (this.C0 == null) goto L38;
    L39:
        return 0;
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    @KvoMethodAnnotation(flag = 1, name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onMyMicStatusChange(com.yy.base.event.kvo.b r3) {
        RoomUserMicStatus r4 = (RoomUserMicStatus) r3.t();
        if (com.yy.base.logger.m.o() == true) goto L5;
        com.yy.base.logger.m.o();
    L5:
        com.yy.game.module.gameroom.topbar.j r0 = this.z0;
        if (r0 != null) goto L8;
        return;
    L8:
        r0.zO(r4.isMicOpen());
        this.z0.xO(r4.isMicOpen());
        if (r4.isMicOpen() == false) goto L11;
        this.e0 = System.currentTimeMillis();
    L11:
        bU();
    }

    @KvoMethodAnnotation(name = "mRoomUserMicStatusList", sourceClass = MultiplayerRoom.class, thread = 1)
    public void onRoomMicStatusChanged(com.yy.base.event.kvo.b r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.o() == null) goto L7;
        com.yy.base.logger.m.l("Pk2v2GamePlayer", ((MultiplayerRoom) r7.t()).getRoomUserMicStatusList().toString(), new Object[0]);
    L7:
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r8 = this.F0;
        if (r8 == null) goto L59;
        T r9 = r8.a;
        if (r9 == 0) goto L60;
        Iterator<RoomUserMicStatus> r10 = r9.getRoomUserMicStatusList().iterator();
    L14:
        if (r10.hasNext() == false) goto L35;
        RoomUserMicStatus r0 = r10.next();
        if (r0.getUid() == this.A0.uid) goto L17;
        if (r0.getUid() == this.B0.uid) goto L22;
        if (r0.getUid() == this.C0.uid) goto L27;
        if (r0.getUid() != this.D0.uid) goto L14;
        com.yy.game.module.gameroom.topbar.j r1 = this.z0;
        if (r1 == null) goto L14;
        r1.EO(r0.isMicOpen());
        goto L14
    L27:
        com.yy.game.module.gameroom.topbar.j r2 = this.z0;
        if (r2 == null) goto L14;
        r2.CO(r0.isMicOpen());
        goto L14
    L22:
        com.yy.game.module.gameroom.topbar.j r3 = this.z0;
        if (r3 == null) goto L14;
        r3.AO(r0.isMicOpen());
        goto L14
    L17:
        com.yy.game.module.gameroom.topbar.j r4 = this.z0;
        if (r4 == null) goto L14;
        r4.zO(r0.isMicOpen());
        goto L14
    L35:
        bU();
        return;
    L60:
        return;
    }

    @KvoMethodAnnotation(flag = 3, name = "state", sourceClass = UserSpeakStatus.class, thread = 1)
    public void onSpeakStatusChange(com.yy.base.event.kvo.b r2) {
        UserSpeakStatus r3 = (UserSpeakStatus) r2.t();
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> r0 = this.F0;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a == 0) goto L9;
        dU(r3);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer, com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[]{CocosProxyType.hideKeyboard, CocosProxyType.getOpenScene, CocosProxyType.micStatusQuery, CocosProxyType.postGameResult, CocosProxyType.gameForceExit, CocosProxyType.showInputBarrageView, CocosProxyType.updateBarrageViewTopPosition, CocosProxyType.notifyTeamChange};
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer, com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@NotNull com.yy.hiyo.game.service.bean.j r2) {
        super.qQ(r2);
        ((com.yy.hiyo.game.service.n) getServiceManager().U(com.yy.hiyo.game.service.n.class)).Ew(this.a.getPlayerSessionId());
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r6, long r7, int r9, Vector<String> r10) {
        super.rQ(r6, r7, r9, r10);
        if (r10 != null) goto L5;
    L7:
        String r11 = "";
    L8:
        com.yy.base.logger.m.l("Pk2v2GamePlayer", "context =JScall type = %s,reqJson=%s", new Object[]{Integer.valueOf(r9), r11});
        if (CocosProxyType.micStatusQuery.getEvent() != r9) goto L12;
        zV(r6, r7, r11);
        return;
    L12:
        if (CocosProxyType.notifyTeamChange.getEvent() != r9) goto L26;
    L18:
        e = move-exception;
        com.yy.hiyo.game.framework.k.g("pkGame", e);
        return;
    L14:
        if (com.yy.base.utils.json.a.f(r11).getJSONArray("uids").length() <= 1) goto L16;
        this.E0 = false;     // Catch: JSONException -> L18
    L21:
        return;
    L16:
        this.E0 = true;     // Catch: JSONException -> L18
        goto L21
    L26:
        return;
    L5:
        if (r10.size() <= 0) goto L7;
        r11 = r10.get(0);
        goto L8
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    protected void wT(com.yy.game.msg.a r5) {
        super.wT(r5);
        if (r5 == null) goto L6;
        r5.g(this.A0, this.B0, this.C0, this.D0);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.PkGamePlayer
    public void yE(RelativeLayout r6) {
        GameInfo r0 = this.a.getGameInfo();
        this.m0 = null;
        if (r0.getScreenDire() != 1) goto L13;
        if (r0.getRoomTemplate() != 1) goto L9;
        com.yy.game.module.gameroom.ui.a r1 = new com.yy.game.module.gameroom.ui.h(getActivity(), r6);
    L7:
        this.m0 = r1;
    L21:
        com.yy.game.module.gameroom.ui.a r7 = this.m0;
        if (r7 == null) goto L25;
        r7.h(this.G0);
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
        r1 = new com.yy.game.module.gameroom.ui.d(getActivity(), r6);
        goto L7
    L18:
        if (r0.getRoomTemplate() != 3) goto L20;
        r1 = new com.yy.game.module.gameroom.ui.c(getActivity(), r6);
        goto L7
    L20:
        r1 = new com.yy.game.module.gameroom.ui.b(getActivity(), r6);
        goto L7
    }

    public void yV(long r4) {
        UserSpeakStatus r0 = this.c0.Mm().get(Long.valueOf(r4));
        if (r0 != null) goto L5;
        r0 = new UserSpeakStatus(r4, 0);
        this.c0.Mm().put(Long.valueOf(r4), r0);
    L5:
        this.w0.g(r4 + "", r0, 3);
    }
}
