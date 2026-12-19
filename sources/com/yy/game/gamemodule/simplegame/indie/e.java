package com.yy.game.gamemodule.simplegame.indie;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.model.RoomUserMicStatus;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.game.gamemodule.simplegame.SimpleGameType;
import com.yy.game.gamemodule.simplegame.SimpleGameWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.singlegame.indie.GameAction;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.framework.bean.GetRelationBean;
import com.yy.hiyo.game.framework.core.gameview.BaseGameView;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.t;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import common.ERet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e extends d0 implements com.yy.game.gamemodule.simplegame.protocol.callback.a, com.yy.game.gamemodule.simplegame.indie.b {
    private static final Long e0 = null;
    private static final Long f0 = null;
    private final com.yy.game.gamemodule.simplegame.protocol.a U;
    private GameModel V;
    private long W;
    private com.yy.hiyo.voice.base.roomvoice.e X;
    private int Y;
    private Map<Long, Integer> Z;
    private com.yy.game.gamemodule.simplegame.a a0;
    private Runnable b0;
    private Runnable c0;
    private final com.yy.base.event.kvo.helper.a d0;

    class a extends u.i {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ e d;

        a(e r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.vR(this.d) != null) goto L5;
            return;
        L5:
            if (e.vR(this.d).a == 0) goto L34;
            long r2 = ((GetRelationBean) com.yy.base.utils.json.a.j(this.a, GetRelationBean.class)).getUid();     // Catch: Exception -> L23
            if (e.vR(this.d) != null) goto L9;
            return;
        L9:
            if (e.vR(this.d).a == 0) goto L36;
            Iterator<RoomUserMicStatus> r0 = e.vR(this.d).a.getRoomUserMicStatusList().iterator();     // Catch: Exception -> L23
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
            com.yy.base.logger.m.e("IndieGamePlayer", e);
            return;
        }
    }

    class b implements Function1<Boolean, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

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
                e.xR(this.a.b);
                com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "runaway_click").p("gid", this.a.a));
            }
        }

        b(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(Boolean r5) {
            if (r5.booleanValue() == true) goto L5;
            e.xR(this.b);
            return null;
        L5:
            if (this.b.iP() != null) goto L7;
            com.yy.base.logger.m.d("IndieGamePlayer", "game window can not be null.", new Object[0]);
            return null;
        L7:
            this.b.iP().E(x0.k(R.string.samescreen_game_exit_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), new a(this));
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    class c extends u.i {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.yR(this.a);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("IndieGamePlayer", e);
            this.a.cP(1);
        }
    }

    class d implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        d(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.zR(this.b).setGameResult(this.a);
            e.AR(this.b);
            e r0 = this.b;
            r0.WQ(e.BR(r0).getGameResultBean());
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.indie.e$e, reason: collision with other inner class name */
    class C0912e implements com.yy.hiyo.game.framework.container.ui.loading.d.c {
        final /* synthetic */ e a;

        C0912e(e r1) {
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
            return 2000;
        }

        @Override // com.yy.hiyo.game.framework.container.ui.loading.d.c
        public int e() {
            if (GameInfo.isNewGameLoadSupport(e.CR(this.a).getGameInfo()) == false) goto L6;
            return 2;
        L6:
            return 1;
        }
    }

    class f implements com.yy.game.gamemodule.simplegame.a {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public void O() {
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public SimpleGameType P() {
            return SimpleGameType.INDIE;
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public String getGameId() {
            if (e.tR(this.a) != null) goto L5;
            return "";
        L5:
            if (e.uR(this.a).getGameInfo() != null) goto L7;
            return "";
        L7:
            return e.DR(this.a).getGameInfo().getGid();
        }
    }

    class g extends u.i {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dP(1002, 2);
            if (e.ER(this.a) != null) goto L5;
            return;
        L5:
            if (e.FR(this.a).getGameInfo() == null) goto L9;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "protection_begin").p("gid", e.GR(this.a).getGameInfo().gid));
            return;
        }
    }

    class h implements Runnable {
        final /* synthetic */ e a;

        h(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.ui.toast.h.g(x0.k(R.string.game_loading_fail), 0);
            this.a.cP(8);
        }
    }

    class i implements Function1<Boolean, Unit> {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        i(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        public Unit a(Boolean r4) {
            this.b.jP().e().tO().uO(e.HR(this.b).getPlayerSessionId());
            int r5 = 1001;
            int r0 = 1005;
            JSONObject r1 = com.yy.base.utils.json.a.f(this.a);     // Catch: JSONException -> L5
            r0 = r1.optInt("exitCode", 1005);     // Catch: JSONException -> L5
            r5 = r1.optInt("exitType", 1001);     // Catch: JSONException -> L5
        L7:
            this.b.eP(r0, r5, 2);
            return null;
        L5:
            e = move-exception;
            e.printStackTrace();
            goto L7
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ j b;

            a(j r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.IR(this.b.b) != null) goto L5;
                return;
            L5:
                List<UserInfoKS> r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(this.a, null);
                if (r0 != null) goto L8;
                return;
            L8:
                if (r0.isEmpty() == true) goto L15;
                Iterator<UserInfoKS> r1 = r0.iterator();
            L11:
                if (r1.hasNext() == false) goto L16;
                UserInfoKS r2 = r1.next();
                e.JR(this.b.b).updateUserInfo(r2.uid, r2);
                goto L11
            L16:
                return;
            }
        }

        j(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            u.W(new a(this, com.yy.base.utils.json.a.i(this.a, Long.class)));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("IndieGamePlayer", e);
        }
    }

    class k implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        k(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = com.yy.base.utils.json.a.f(this.a).getInt("showAppVolumeControl");     // Catch: Exception -> L8
            e r1 = this.b;     // Catch: Exception -> L8
            if (r0 > 3) goto L5;
            if (r0 < 0) goto L5;
        L6:
            e.KR(r1, r0);     // Catch: Exception -> L8
            return;
        L5:
            r0 = 0;
        L8:
            e = move-exception;
            com.yy.base.logger.m.e("IndieGamePlayer", e);
        }
    }

    class l implements com.yy.hiyo.voice.base.roomvoice.a {
        final /* synthetic */ e a;

        l(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.voice.base.roomvoice.a
        public void Am(com.yy.hiyo.voice.base.roomvoice.e r1, int r2) {
            e.wR(this.a, null);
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

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e b;
        final /* synthetic */ e c;

        m(e r1, String r2, com.yy.hiyo.voice.base.roomvoice.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.json.a.f(this.a).getString(RemoteMessageConst.Notification.CHANNEL_ID);     // Catch: JSONException -> L14
            com.yy.hiyo.voice.base.roomvoice.e r1 = this.b;     // Catch: JSONException -> L14
            if (r1 != null) goto L5;
            return;
        L5:
            if (r1.a != 0) goto L8;
            return;
        L8:
            if (p1.E(r0) == false) goto L10;
            return;
        L10:
            if (r0.equals(this.b.a.mSessionId) == false) goto L21;
            ((com.yy.hiyo.voice.base.roomvoice.b) this.c.getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(this.b, 9);     // Catch: JSONException -> L14
            return;
        L21:
            return;
        L14:
            e = move-exception;
            com.yy.base.logger.m.e("IndieGamePlayer", e);
        }
    }

    class n implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ e d;

        n(e r1, String r2, boolean r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject r0 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L4
            r0.put(RemoteMessageConst.Notification.CHANNEL_ID, this.a);     // Catch: JSONException -> L4
            r0.put("operateMic", this.b);     // Catch: JSONException -> L4
            r0.put("code", this.c);     // Catch: JSONException -> L4
            this.d.jP().d().JE(CocosProxyType.operateMicCallback, r0.toString());     // Catch: JSONException -> L4
            return;
        L4:
            e = move-exception;
            com.yy.base.logger.m.e("IndieGamePlayer", e);
        }
    }

    static {
        e0 = 500L;
        f0 = 20000L;
    }

    public e(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.Z = new HashMap();
        this.a0 = new f(this);
        this.b0 = new g(this);
        this.c0 = new h(this);
        this.d0 = new com.yy.base.event.kvo.helper.a(this);
        this.U = new com.yy.game.gamemodule.simplegame.protocol.a(r1);
    }

    static /* synthetic */ void AR(e r0) {
        r0.OQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j BR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j CR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j DR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j ER(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j FR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j GR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j HR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j IR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j JR(e r0) {
        return r0.a;
    }

    static /* synthetic */ int KR(e r0, int r1) {
        r0.Y = r1;
        return r1;
    }

    private boolean LR() {
        GameResultWebBean r0 = this.d;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.getExt() == null) goto L9;
        if (this.d.getExt().getMatchMode() != 1) goto L9;
        return true;
    }

    private void MR(String r3) {
        v.r().e(com.yy.hiyo.channel.cbase.d.Q, r3);
    }

    private void NR(GameInfo r10, String r11, String r12, @Nullable GameAction r13) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (p1.G(r10.getGid()) == false) goto L20;
        u.X(this.c0, f0.longValue());
        if (p1.G(r12) == false) goto L9;
        this.a.addExtendValue("extend_from_h5", r12);
    L9:
        if (r13 != null) goto L11;
        r13 = GameAction.getDEFAULT();
    L11:
        d1.y("key_game_action", r13.toJson());
        String r1 = "";
        String r14 = this.a.getExtendValue("mpl_id", "").toString();
        if (TextUtils.isEmpty(r14) == true) goto L15;
        com.yy.appbase.data.f r0 = com.yy.appbase.data.f.e();
        r0.f("src", "mlp").f("id", r14);
        r1 = r0.a();
    L17:
        boolean r7 = ((Boolean) this.a.getExtendValue("createNewIfNoRoom", Boolean.FALSE)).booleanValue();
        com.yy.game.gamemodule.simplegame.protocol.a r2 = this.U;
        String r3 = r10.getGid();
        r2.yO(r3, r11, r12, r1, r7, this);
        return;
    L15:
        if (TextUtils.isEmpty("") == false) goto L17;
        r1 = this.a.getExtendValue("js_paylod", "").toString();
        goto L17
    }

    private void OR(@NonNull com.yy.hiyo.game.service.bean.j r4) {
        String r0 = (String) r4.getExtendValue("extend_channel_id", "");
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = EnterParam.obtain(r0, 29);
        sendMessage(r1);
        if (WR(r4.mFrom) == false) goto L6;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_return_group_click").p("gameid", r4.getGameInfo().gid));
        return;
    }

    private void QR() {
        com.yy.hiyo.game.framework.k.h("indieGameTag", "on exit dialog ok click", new Object[0]);
        if (p1.E(this.a.getGameResult()) == false) goto L9;
        Object[] r1 = new Object[1];
        if (this.a.getGameInfo() == null) goto L7;
        String r3 = this.a.getGameInfo().gid;
    L8:
        r1[0] = r3;
        com.yy.hiyo.game.framework.k.h("indieGameTag", "on user escape form game, gid:%s", r1);
        jP().e().tO().uO(this.a.getPlayerSessionId());
        u.X(this.b0, e0.longValue());
        return;
    L7:
        r3 = "";
        goto L8
    L9:
        u.W(new c(this));
    }

    private void RR(String r2, long r3, int r5, String r6) {
        if (CocosProxyType.gameForceExit.getEvent() != r5) goto L12;
        com.yy.base.logger.m.l("IndieGamePlayer", "foreExit", new Object[0]);
        com.yy.hiyo.game.service.bean.j r4 = this.a;
        if (r4 != null) goto L7;
    L9:
        String r7 = "";
    L10:
        com.yy.hiyo.game.framework.module.growth.a.a.c(r7, false, new i(this, r6), true);
        return;
    L7:
        if (r4.getGameInfo() == null) goto L9;
        r7 = this.a.getGameInfo().getGid();
        goto L10
    L12:
        if (CocosProxyType.notifyAppAllPlayersRes.getEvent() != r5) goto L15;
        SR(r6);
        return;
    L15:
        if (CocosProxyType.showAppVolumeControl.getEvent() != r5) goto L18;
        TR(r6);
        return;
    L18:
        if (CocosProxyType.joinVoiceRoom.getEvent() != r5) goto L21;
        XR(r6);
        return;
    L21:
        if (CocosProxyType.leaveVoiceRoom.getEvent() != r5) goto L24;
        ZR(r6);
        return;
    L24:
        if (CocosProxyType.operateMic.getEvent() != r5) goto L27;
        aS(r2, r3, r6);
        return;
    L27:
        if (CocosProxyType.micStatusQuery.getEvent() != r5) goto L36;
        cS(r2, r3, r6);
        return;
    }

    private void SR(String r4) {
        com.yy.base.logger.m.l("IndieGamePlayer", "handleGameNotifyAppPlayers json: %s", new Object[]{r4});
        u.q(new j(this, r4));
    }

    private void TR(String r4) {
        com.yy.base.logger.m.l("IndieGamePlayer", "handleShowAppVolumeControl json: %s", new Object[]{r4});
        u.q(new k(this, r4));
    }

    private boolean WR(GameContextDef$JoinFrom r2) {
        if (r2 != GameContextDef$JoinFrom.FROM_GAME_GROUP) goto L5;
    L8:
        return true;
    L5:
        if (r2 == GameContextDef$JoinFrom.FROM_GAME_INNER_MSG) goto L8;
        return false;
    }

    private void XR(String r5) {
        com.yy.base.logger.m.l("IndieGamePlayer", "joinVoiceRoom json: %s", new Object[]{r5});
        if (p1.E(r5) == false) goto L5;
        return;
    L5:
        this.Z.clear();
        String r6 = com.yy.base.utils.json.a.f(r5).getString(RemoteMessageConst.Notification.CHANNEL_ID);     // Catch: Exception -> L16
        if (p1.E(r6) == false) goto L9;
        return;
    L9:
        com.yy.hiyo.voice.base.roomvoice.e r7 = ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).Ia(r6, 9, new l(this));     // Catch: Exception -> L16
        this.X = r7;     // Catch: Exception -> L16
        if (r7 == null) goto L21;
        T r8 = r7.a;     // Catch: Exception -> L16
        if (r8 == 0) goto L14;
        this.d0.d(r8.mMyStatus);     // Catch: Exception -> L16
    L14:
        this.d0.d(this.X.a);     // Catch: Exception -> L16
        return;
    L21:
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.e("IndieGamePlayer", e);
    }

    private void YR() {
        this.d0.a();
        com.yy.hiyo.voice.base.roomvoice.e r0 = this.X;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.a != 0) goto L9;
        this.X = null;
        return;
    L9:
        ((com.yy.hiyo.voice.base.roomvoice.b) getServiceManager().U(com.yy.hiyo.voice.base.roomvoice.b.class)).m6(r0, 9);
    }

    private void ZR(String r4) {
        com.yy.base.logger.m.l("IndieGamePlayer", "leaveVoiceRoom json: %s", new Object[]{r4});
        this.Z.clear();
        if (p1.E(r4) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.voice.base.roomvoice.e r0 = this.X;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.a != 0) goto L12;
        this.X = null;
        return;
    L12:
        u.q(new m(this, r4, r0));
    }

    private void aS(String r10, long r11, String r13) {
        com.yy.base.logger.m.l("IndieGamePlayer", "operateMic json: %s", new Object[]{r13});
        if (p1.E(r13) == false) goto L16;
        return;
    L16:
        JSONObject r14 = com.yy.base.utils.json.a.f(r13);     // Catch: Exception -> L13
        String r6 = r14.getString(RemoteMessageConst.Notification.CHANNEL_ID);     // Catch: Exception -> L13
        boolean r15 = r14.getBoolean("operateMic");     // Catch: Exception -> L13
        com.yy.hiyo.voice.base.roomvoice.e r0 = this.X;     // Catch: Exception -> L13
        if (r0 == null) goto L11;
        T r1 = r0.a;     // Catch: Exception -> L13
        if (r1 == 0) goto L11;
        bS(r10, r11, r6, this.X.a.getMyStatus().isMicOpen(), r1.changeMicStatus(r15));     // Catch: Exception -> L13
        return;
    L11:
        bS(r10, r11, r6, false, 6);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("IndieGamePlayer", e);
    }

    private void bS(String r1, long r2, String r4, boolean r5, int r6) {
        com.yy.base.logger.m.l("IndieGamePlayer", "operateMicCallback roomId: %s, isOpen: %s, code: %s", new Object[]{r4, Boolean.valueOf(r5), Integer.valueOf(r6)});
        u.q(new n(this, r4, r5, r6));
    }

    private void cS(String r8, long r9, String r11) {
        u.q(new a(this, r11, r8, r9));
    }

    private void dS() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.voice.base.roomvoice.e r1 = this.X;
        if (r1 == null) goto L10;
        T r2 = r1.a;
        if (r2 == 0) goto L10;
        Iterator<RoomUserMicStatus> r3 = r2.getRoomUserMicStatusList().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        RoomUserMicStatus r4 = r3.next();
        r0.add(new MicStatusBean(Long.valueOf(r4.getUid()), r4.isMicOpen() ? 1 : 0));
    L10:
        jP().d().Hb(this.a.getPlayerSessionId(), CocosProxyType.onMicStatusChange.getEvent(), r0);
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j tR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j uR(e r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e vR(e r0) {
        return r0.X;
    }

    static /* synthetic */ com.yy.hiyo.voice.base.roomvoice.e wR(e r0, com.yy.hiyo.voice.base.roomvoice.e r1) {
        r0.X = r1;
        return r1;
    }

    static /* synthetic */ void xR(e r0) {
        r0.QR();
    }

    static /* synthetic */ void yR(e r0) {
        r0.NQ();
    }

    static /* synthetic */ com.yy.hiyo.game.service.bean.j zR(e r0) {
        return r0.a;
    }

    @Override // com.yy.game.gamemodule.simplegame.protocol.callback.a
    public void Cn(int r10, String r11, String r12, String r13) {
        String r0 = this.a.getPlayerSessionId();
        if (r13 != null) goto L5;
        r13 = "";
    L5:
        if (r0 != null) goto L7;
        String r6 = "";
    L8:
        this.a.setPlayerSessionId(r13);
        this.a.setGameUrl(r12);
        Xs().e(r12);
        this.V = this.a.buildGameModel();
        com.yy.base.logger.m.l("IndieGamePlayer", "[onGetSingleGameUrl] res: %d, gameId: %s, url: %s", new Object[]{Integer.valueOf(r10), r11, r12});
        if (p1.G(r11) == true) goto L11;
    L30:
        com.yy.base.logger.m.d("IndieGamePlayer", "[onGetSingleGameUrl] no waiting this game", new Object[0]);
        return;
    L11:
        if (p1.m(r11, this.a.getGameInfo().getGid()) == false) goto L30;
        if (r10 != ERet.kRetSuccess.getValue()) goto L22;
        u.Z(this.c0);
        if (iP() == null) goto L17;
        iP().A();
        return;
    L17:
        com.yy.base.logger.m.d("IndieGamePlayer", "SingleGamePlayer onGetSingleGameUrl game window does not exist.", new Object[0]);
        if (com.yy.base.g.f == true) goto L21;
        return;
    L21:
        throw new IllegalArgumentException("game window does not exist.");
    L22:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.single_game_enter_fail), 1);
        cP(8);
        Object r14 = this.a.getExtendValue("extend_channel_id", "");
        t r15 = (t) ServiceManagerProxy.getService(t.class);
        if (r15 == null) goto L25;
        r15.Gv(new com.yy.hiyo.game.service.bean.indiegame.a(String.valueOf(r14), r11, r10, r6, System.currentTimeMillis()));
    L25:
        com.yy.hiyo.game.service.bean.j r16 = this.a;
        if (r16 != null) goto L28;
        return;
    L28:
        if (r16.mFrom != GameContextDef$JoinFrom.FROM_INDIE_GAME_INVITE) goto L34;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_invalidation_prompt_show").p("gid", r11));
        return;
    L34:
        return;
    L7:
        r6 = r0;
        goto L8
    }

    @Override // com.yy.game.gamemodule.simplegame.indie.b
    public void H(@NotNull String r5) {
        if (this.a.getOtherUserInfo() == null) goto L5;
        this.R = com.yy.hiyo.game.framework.utils.d.c(com.yy.appbase.account.b.n(), this.a.getOtherUserInfo().uid);
        this.W = this.a.getOtherUserInfo().uid;
    L5:
        u.q(new d(this, r5));
        com.yy.hiyo.game.service.bean.j r6 = this.a;
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.getGameInfo() == null) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20029429").p("function_id", "result_receive").p("gid", this.a.getGameInfo().gid));
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    protected int MQ() {
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.user_escape), 0);
        com.yy.hiyo.game.framework.report.h.m(this.a.buildGameModel(), (int) (System.currentTimeMillis() - SQ()), this.a.getFrom().getId(), GameStateDef$GAME_FINISH_REASON.NOT_START.value(), 0, this.f966J);
        if (this.a.getFrom().getId() != IGameService.GAME_FROM.FROM_IM.value()) goto L5;
        return 1;
    L5:
        if (this.a.getFrom().getId() != IGameService.GAME_FROM.FROM_NOTIFY.value()) goto L8;
        return 1;
    L8:
        if (this.a.getFrom() != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L11;
        return 5;
    L11:
        return 2;
    }

    @Override // com.yy.game.gamemodule.simplegame.indie.b
    public void O() {
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.yy.hiyo.game.framework.module.growth.a.a.a(r1, new b(this, r1));
        return;
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.a.getGameInfo().getGid();
        goto L8
    }

    public void PR() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", this.W);
        r1.putString("im_game_id", this.a.getGameInfo().getGid());
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_scene", 1);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        sendMessageSync(r0);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        return new com.yy.game.gamemodule.simplegame.indie.c(getEnvironment(), jP().d(), this);
    }

    public void UR() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public BaseGameView<? extends com.yy.hiyo.game.framework.core.gameview.b> VR() {
        com.yy.hiyo.game.framework.container.window.b r6 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        SimpleGameWindow r7 = new SimpleGameWindow(this.mContext, this, this.a0, AbstractWindow.WindowLayerType.USE_ALL_LAYER, 103, r6);
        r7.getLoadingPage().setCallBack(new C0912e(this));
        return new com.yy.hiyo.game.framework.core.gameview.f(r7, this.A);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void WP(com.yy.hiyo.game.service.bean.j r4, int r5) {
        super.WP(r4, r5);
        com.yy.base.logger.m.l("IndieGamePlayer", "SingleGamePlayer onGameExitedInner", new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGameInfo() == null) goto L37;
        HashMap<String, Object> r0 = this.a.getExtendData();
        if (r0 == null) goto L14;
        Object r1 = r0.get("key_show_result_mode");
        if ((r1 instanceof String) == false) goto L14;
        if (p1.k((String) r1, "2") == false) goto L14;
        wQ(11);
    L14:
        UR();
        if (iP() == null) goto L17;
        iP().m();
    L17:
        this.Y = 0;
        YR();
        GameContextDef$JoinFrom r6 = r4.mFrom;
        if (r6 != GameContextDef$JoinFrom.FROM_INDIE_GAME_INVITE) goto L20;
    L30:
        OR(r4);
        return;
    L20:
        if (WR(r6) == true) goto L30;
        if (LR() == false) goto L26;
        PR();
        return;
    L26:
        if (r4.mFrom == GameContextDef$JoinFrom.FROM_HOME) goto L28;
        return;
    L28:
        if (this.D == false) goto L35;
        MR(r4.getGameInfo().getGid());
        return;
    L35:
        return;
    }

    public synchronized void eS(UserSpeakStatus r5) {
        monitor-enter(this);
        if (r5 != null) goto L20;
        monitor-exit(this);
        return;
    L20:
        Integer r0 = this.Z.get(Long.valueOf(r5.getUid()));     // Catch: Throwable -> L17
        if (r0 != null) goto L9;
    L12:
        this.Z.put(Long.valueOf(r5.getUid()), Integer.valueOf(r5.getStatus()));     // Catch: Throwable -> L17
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L17
        r1.add(new GameUserSpeakStatus(r5.getUid(), r5.getStatus()));     // Catch: Throwable -> L17
        if (xP() == true) goto L15;
        jP().d().Hb(this.a.getPlayerSessionId(), CocosProxyType.appStateSpeaking.getEvent(), r1);     // Catch: Throwable -> L17
    L15:
        monitor-exit(this);
        return;
    L9:
        if (r0.intValue() != r5.getStatus()) goto L12;
        monitor-exit(this);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public void fS() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.x(new m0(x0.k(R.string.game_exit), true, true, null));
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        cP(7);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(com.yy.hiyo.game.service.bean.j r4, int r5) {
        super.kQ(r4, r5);
        if (r4 == null) goto L15;
        if (r4.getGameInfo() == null) goto L15;
        com.yy.base.logger.m.l("IndieGamePlayer", "SingleGamePlayer onPlayGameFinish = " + r5, new Object[0]);
        if (r5 != 1) goto L10;
    L11:
        cP(1);
    L12:
        com.yy.game.gamemodule.simplegame.d.d(r4.getGameInfo().getGid());
        com.yy.game.gamemodule.simplegame.d.e(r4.getGameInfo().getGid());
        return;
    L10:
        if (r5 != 2) goto L12;
    L15:
        if (com.yy.base.g.f == true) goto L18;
        return;
    L18:
        throw new IllegalStateException("game play context or info can not be null");
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(com.yy.hiyo.game.service.bean.j r8, int r9) {
        com.yy.base.logger.m.l("IndieGamePlayer", "SingleGamePlayer onLoadGameFinish = " + r9, new Object[0]);
        if (r9 != 0) goto L7;
        u.Z(this.c0);
        if (iP() == null) goto L12;
        iP().A0();
    L12:
        GameReportV1.Companion.reportGameStartPlayedTime(this.a.getGameInfo().getGid(), 0, Integer.toString(r9), "");
        if (r8 != null) goto L15;
        return;
    L15:
        if (WR(r8.mFrom) == false) goto L19;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enter_urala_game_show").p("gameid", r8.getGameInfo().gid));
        return;
    L19:
        return;
    L7:
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_loading_fail), 0);
        cP(16);
        if (r8 == null) goto L12;
        if (r8.getGameInfo() == null) goto L12;
        com.yy.game.gamemodule.simplegame.d.c(r8.getGameInfo().getGid());
        goto L12
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void mQ(com.yy.hiyo.game.service.bean.j r4) {
        super.mQ(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGameInfo() == null) goto L15;
        com.yy.base.logger.m.l("IndieGamePlayer", "IndieGamePlayer onPlayGameStart", new Object[0]);
        com.yy.game.gamemodule.simplegame.protocol.a r0 = this.U;
        if (r0 == null) goto L12;
        GameModel r1 = this.V;
        if (r1 == null) goto L12;
        r0.xO(r1, r1.getRoomid());
    L12:
        com.yy.game.gamemodule.simplegame.d.b(r4.getGameInfo().getGid(), r4.getGameInfo().getGameMode());
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    protected void mR(UserSpeakStatus r1) {
        eS(r1);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(com.yy.hiyo.game.service.bean.j r4) {
        super.oQ(r4);
        com.yy.base.logger.m.l("IndieGamePlayer", "SingleGamePlayer onPreGameExitInner", new Object[0]);
        u.Y(this.b0);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGameInfo() == null) goto L13;
        fS();
        u.Z(this.c0);
        com.yy.game.gamemodule.simplegame.protocol.a r5 = this.U;
        if (r5 == null) goto L12;
        r5.uO();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(com.yy.hiyo.game.service.bean.j r2) {
        if (r2 == null) goto L8;
        if (r2.getGameInfo() == null) goto L8;
        return 0;
    L8:
        if (com.yy.base.g.f == true) goto L12;
        return 1;
    L12:
        throw new IllegalArgumentException("onPreloadGame game info is null.");
    }

    @KvoMethodAnnotation(name = "micOpen", sourceClass = RoomUserMicStatus.class, thread = 1)
    public void onMyMicStatusChange(com.yy.base.event.kvo.b r3) {
        RoomUserMicStatus r4 = (RoomUserMicStatus) r3.t();
        if (r4 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.game.framework.k.a("indieGameTag", "RoomUserMicStatus %s", new Object[]{Boolean.valueOf(r4.isMicOpen())});
        dS();
    }

    @KvoMethodAnnotation(name = "mRoomUserMicStatusList", sourceClass = AbsVoiceRoom.class, thread = 1)
    public void onRoomMicStatusChanged(com.yy.base.event.kvo.b r3) {
        com.yy.hiyo.game.framework.k.a("indieGameTag", "onRoomMicStatusChanged %s", new Object[]{r3});
        dS();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[]{CocosProxyType.gameForceExit, CocosProxyType.notifyAppAllPlayersRes, CocosProxyType.showAppVolumeControl, CocosProxyType.joinVoiceRoom, CocosProxyType.leaveVoiceRoom, CocosProxyType.operateMic, CocosProxyType.micStatusQuery};
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@Nonnull com.yy.hiyo.game.service.bean.j r4) {
        super.qQ(r4);
        iP().f();
        if ((r4 instanceof IndieGamePlayContext) == false) goto L6;
        GameInfo r0 = r4.getGameInfo();
        String r1 = r4.getPlayerSessionId();
        IndieGamePlayContext r5 = (IndieGamePlayContext) r4;
        NR(r0, r1, r5.getPayload(), r5.getGameAction());
        return;
    L6:
        if ((r4 instanceof com.yy.hiyo.game.service.bean.pkgame.a) == false) goto L8;
        Cn(0, r4.getGameInfo().gid, r4.getGameUrl(), r4.getPlayerSessionId());
        return;
    L8:
        NR(r4.getGameInfo(), r4.getPlayerSessionId(), "", null);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r8, long r9, int r11, Vector<String> r12) {
        super.rQ(r8, r9, r11, r12);
        if (r12 != null) goto L5;
    L7:
        String r13 = "";
    L8:
        String r6 = r13;
        com.yy.base.logger.m.l("IndieGamePlayer", "SingleGamePlayer onReceiveGameEvent event: %d , result: %s", new Object[]{Integer.valueOf(r11), r6});
        RR(r8, r9, r11, r6);
        return;
    L5:
        if (r12.size() <= 0) goto L7;
        r13 = r12.get(0);
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return VR();
    }
}
