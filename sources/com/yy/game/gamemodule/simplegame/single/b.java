package com.yy.game.gamemodule.simplegame.single;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.live.party.R;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.toast.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamemodule.activity.mpl.i;
import com.yy.game.gamemodule.activity.mpl.k;
import com.yy.game.gamemodule.activity.mpl.l;
import com.yy.game.gamemodule.simplegame.SimpleGameType;
import com.yy.game.gamemodule.simplegame.SimpleGameWindow;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameExceptionBean;
import com.yy.game.gamemodule.simplegame.single.model.SingleGameRecordState;
import com.yy.game.module.jscallappmodule.model.GameScore;
import com.yy.game.module.jscallappmodule.model.SingleGameBestScoreReq;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.framework.bean.MplInvalidType;
import com.yy.hiyo.game.framework.core.gameview.BaseGameView;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.service.bean.j;
import common.ERet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b extends d0 implements com.yy.game.gamemodule.simplegame.protocol.callback.a {
    private static final Long c0 = null;
    private final com.yy.game.gamemodule.simplegame.protocol.a U;
    private i V;
    private boolean W;
    private long X;
    private GameModel Y;
    private SimpleGameWindow Z;
    private com.yy.game.gamemodule.simplegame.a a0;
    private Runnable b0;

    class a implements com.yy.game.gamemodule.simplegame.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public void O() {
            this.a.d();
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public SimpleGameType P() {
            return SimpleGameType.SINGLE;
        }

        @Override // com.yy.game.gamemodule.simplegame.a
        public String getGameId() {
            if (b.tR(this.a) != null) goto L5;
            return "";
        L5:
            if (b.uR(this.a).getGameInfo() != null) goto L7;
            return "";
        L7:
            return b.vR(this.a).getGameInfo().getGid();
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.single.b$b, reason: collision with other inner class name */
    class RunnableC0918b implements Runnable {
        final /* synthetic */ b a;

        RunnableC0918b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.g(x0.k(R.string.game_loading_fail), 0);
            this.a.cP(8);
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ b d;

        c(b r1, String r2, String r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameBestScoreReq r0 = (SingleGameBestScoreReq) com.yy.base.utils.json.a.j(this.a, SingleGameBestScoreReq.class);
            if (r0 == null) goto L10;
            List<String> r1 = r0.gameIds;
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.isEmpty() == true) goto L12;
            b.wR(this.d, r0.gameIds, this.b, this.c);
            return;
        L12:
            return;
        }
    }

    class d implements Function1<Boolean, Unit> {
        final /* synthetic */ b a;

        class a implements IGameDialogCallback {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onCancel() {
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onOk() {
                b.yR(this.a.a, false);
                m.l("SingleGamePlayer", "foreExit", new Object[0]);
                this.a.a.jP().e().tO().uO(b.zR(this.a.a).getPlayerSessionId());
                this.a.a.dP(1002, 2);
            }
        }

        d(b r1) {
            this.a = r1;
        }

        public Unit a(Boolean r5) {
            if (r5.booleanValue() == true) goto L5;
            b.yR(this.a, false);
            m.l("SingleGamePlayer", "foreExit", new Object[0]);
            this.a.jP().e().tO().uO(b.AR(this.a).getPlayerSessionId());
            this.a.cP(2);
            return null;
        L5:
            if (this.a.CR() != null) goto L7;
            return null;
        L7:
            if (b.xR(this.a) == false) goto L9;
            int r6 = R.string.single_game_save_record_tip;
        L10:
            String r7 = x0.k(r6);
            this.a.CR().E(r7, x0.k(R.string.single_game_exit_game_sure), x0.k(R.string.single_game_exit_game_cancel), new a(this));
            return null;
        L9:
            r6 = R.string.single_game_not_save_record_tip;
            goto L10
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    class e implements INetRespCallback<List<com.yy.hiyo.game.kvomodule.d>> {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ List c;
        final /* synthetic */ b d;

        e(b r1, String r2, long r3, List r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(g r7, Exception r8, int r9) {
            m.c("SingleGamePlayer", "[requestBestHistory]", r8, new Object[0]);
            this.d.jP().d().y8(this.a, this.b, CocosProxyType.getSingleGameBestScoreCallback, com.yy.base.utils.json.a.o(this.c));
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r7, BaseResponseBean<List<com.yy.hiyo.game.kvomodule.d>> r8, int r9) {
            if (m.o() == true) goto L6;
            m.o();
        L6:
            if (r8 != null) goto L8;
        L13:
            Object[] r0 = new Object[1];
            if (r8 != null) goto L16;
            String r10 = "null res";
        L17:
            r0[0] = r10;
            m.d("SingleGamePlayer", "[requestBestHistory] msg: %s", r0);
        L18:
            this.d.jP().d().y8(this.a, this.b, CocosProxyType.getSingleGameBestScoreCallback, com.yy.base.utils.json.a.o(this.c));
            return;
        L16:
            r10 = r8.message;
            goto L17
        L8:
            if (r8.isSuccess() == false) goto L13;
            List<com.yy.hiyo.game.kvomodule.d> r11 = r8.data;
            if (r11 == null) goto L12;
            this.c.addAll(b.BR(this.d, r11));
            goto L18
        L12:
            m.d("SingleGamePlayer", "[requestBestHistory] null data", new Object[0]);
            goto L18
        }
    }

    class f implements com.yy.game.gamemodule.activity.mpl.ui.a {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.activity.mpl.ui.a
        public void onDismiss() {
        }
    }

    static {
        c0 = 5000L;
    }

    public b(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.a0 = new a(this);
        this.b0 = new RunnableC0918b(this);
        this.U = new com.yy.game.gamemodule.simplegame.protocol.a(r1);
    }

    static /* synthetic */ j AR(b r0) {
        return r0.a;
    }

    static /* synthetic */ List BR(b r0, List r1) {
        return r0.OR(r1);
    }

    private String DR() {
        j r0 = this.a;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.getGameInfo() != null) goto L7;
        return "";
    L7:
        return this.a.getGameInfo().getGid();
    }

    private void ER(GameInfo r11) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (p1.G(r11.getGid()) == false) goto L14;
        u.X(this.b0, c0.longValue());
        String r2 = "";
        String r0 = this.a.getExtendValue("mpl_id", "").toString();
        if (TextUtils.isEmpty(r0) == true) goto L9;
        com.yy.appbase.data.f r1 = com.yy.appbase.data.f.e();
        r1.f("src", "mlp").f("id", r0);
        r2 = r1.a();
    L11:
        boolean r8 = ((Boolean) this.a.getExtendValue("createNewIfNoRoom", Boolean.FALSE)).booleanValue();
        com.yy.game.gamemodule.simplegame.protocol.a r3 = this.U;
        String r4 = r11.getGid();
        r3.yO(r4, "", "", r2, r8, this);
        return;
    L9:
        if (TextUtils.isEmpty("") == true) goto L11;
        r2 = this.a.getExtendValue("js_paylod", "").toString();
        goto L11
    }

    private void FR(String r7, long r8, int r10, String r11) {
        if (CocosProxyType.getCurrentSingleGameSaveState.getEvent() != r10) goto L6;
        IR(r11);
        return;
    L6:
        if (CocosProxyType.showSingleGameToastView.getEvent() != r10) goto L9;
        y r9 = y.a(GameNotificationDef.SINGLE_GAME_SHOW_TOAST_VIEW);
        r9.b = r11;
        z.i().l(r9);
        return;
    L9:
        if (CocosProxyType.gameRecordChange.getEvent() != r10) goto L12;
        Message r12 = Message.obtain();
        r12.what = com.yy.hiyo.game.framework.msg.a.o;
        Bundle r13 = new Bundle();
        r13.putString("gameId", DR());
        r13.putString("record", r11);
        r12.setData(r13);
        sendMessage(r12);
        return;
    L12:
        if (CocosProxyType.getSingleGameBestScore.getEvent() != r10) goto L17;
        if (p1.G(r11) == false) goto L35;
        u.q(new c(this, r11, r7, r8));
        return;
    L35:
        return;
    L17:
        if (CocosProxyType.hideBackBtn.getEvent() != r10) goto L22;
        SimpleGameWindow r14 = this.Z;
        if (r14 == null) goto L37;
        r14.Nc();
        return;
    L37:
        return;
    L22:
        if (CocosProxyType.gameForceExit.getEvent() != r10) goto L39;
        this.W = false;
        int r15 = 1001;
        int r16 = 1005;
        JSONObject r17 = com.yy.base.utils.json.a.f(r11);     // Catch: JSONException -> L26
        r16 = r17.optInt("exitCode", 1005);     // Catch: JSONException -> L26
        r15 = r17.optInt("exitType", 1001);     // Catch: JSONException -> L26
    L28:
        eP(r16, r15, 2);
        return;
    L26:
        e = move-exception;
        e.printStackTrace();
        goto L28
    }

    private void IR(String r3) {
        if (p1.E(r3) == false) goto L12;
        return;
    L12:
        SingleGameRecordState r4 = (SingleGameRecordState) com.yy.base.utils.json.a.j(r3, SingleGameRecordState.class);     // Catch: Exception -> L9
        if (r4 == null) goto L14;
        this.W = r4.isSaveRecord;     // Catch: Exception -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        m.d("SingleGamePlayer", "parse json error: %s", new Object[]{e.getMessage()});
    }

    private void JR(List<String> r9, String r10, long r11) {
        ArrayList r5 = new ArrayList();
        List<com.yy.hiyo.game.kvomodule.d> r12 = ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).O(r9, true, new e(this, r10, r11, r5));
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.isEmpty() == true) goto L9;
        jP().d().y8(r10, r11, CocosProxyType.getSingleGameBestScoreCallback, com.yy.base.utils.json.a.o(OR(r12)));
        return;
    }

    private void LR(j r6) {
        int r0 = Integer.parseInt(r6.getExtendValue("mpl_playType", 0).toString());
        String r1 = (String) r6.getExtendValue("mpl_id", "");
        if (p1.G(r1) == true) goto L5;
    L7:
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.game.framework.msg.a.j;
        Bundle r3 = new Bundle();
        GameModel r4 = this.Y;
        if (r4 != null) goto L10;
    L12:
        r3.putString("single_game_result", r6.getGameResult());
        r3.putString("single_game_room_id", r6.getPlayerSessionId());
        r3.putString("single_game_id", r6.getGameInfo().getGid());
        r2.setData(r3);
        sendMessageSync(r2);
        return;
    L10:
        if (p1.k((String) r4.getExt("key_show_result_mode", ""), "2") == false) goto L12;
        r3.putInt("single_game_result_window_visibility", 1);
        cP(1);
        goto L12
    L5:
        if (r0 != 2) goto L7;
        NR(r1, r6);
    }

    private void MR(MplInvalidType r4) {
        f r0 = new f(this);
        new com.yy.game.gamemodule.activity.mpl.ui.d(this.mContext, r4, r0).show();
        if (r4 != MplInvalidType.MONEY_LOW) goto L6;
        k.a.d();
        return;
    L6:
        if (r4 != MplInvalidType.POWER_LOW) goto L10;
        k.a.c();
        return;
    }

    private void NR(String r3, j r4) {
        if (this.V != null) goto L5;
        this.V = new i(getEnvironment());
    L5:
        l r5 = new l(r4.getGameInfo().getGid(), r4.getPlayerSessionId(), r4);
        this.V.DO(r5);
    }

    private List<GameScore> OR(List<com.yy.hiyo.game.kvomodule.d> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.game.kvomodule.d> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        com.yy.hiyo.game.kvomodule.d r1 = r6.next();
        if (r1 == null) goto L4;
        GameScore r2 = new GameScore();
        r2.gameId = r1.a;
        r2.score = r1.b;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    static /* synthetic */ j tR(b r0) {
        return r0.a;
    }

    static /* synthetic */ j uR(b r0) {
        return r0.a;
    }

    static /* synthetic */ j vR(b r0) {
        return r0.a;
    }

    static /* synthetic */ void wR(b r0, List r1, String r2, long r3) {
        r0.JR(r1, r2, r3);
    }

    static /* synthetic */ boolean xR(b r0) {
        return r0.W;
    }

    static /* synthetic */ boolean yR(b r0, boolean r1) {
        r0.W = r1;
        return r1;
    }

    static /* synthetic */ j zR(b r0) {
        return r0.a;
    }

    public BaseGameView<SimpleGameWindow> CR() {
        return (BaseGameView) super.iP();
    }

    @Override // com.yy.game.gamemodule.simplegame.protocol.callback.a
    public void Cn(int r4, String r5, String r6, String r7) {
        this.a.setPlayerSessionId(r7);
        this.a.setGameUrl(r6);
        Xs().e(r6);
        this.Y = this.a.buildGameModel();
        m.l("SingleGamePlayer", "[onGetSingleGameUrl] res: %d, gameId: %s, url: %s", new Object[]{Integer.valueOf(r4), r5, r6});
        if (this.a != null) goto L5;
    L28:
        m.d("SingleGamePlayer", "[onGetSingleGameUrl] no waiting this game", new Object[0]);
        return;
    L5:
        if (p1.G(r5) == false) goto L28;
        if (p1.m(r5, this.a.getGameInfo().getGid()) == false) goto L28;
        if (r4 != ERet.kRetSuccess.getValue()) goto L18;
        u.Z(this.b0);
        if (CR() == null) goto L13;
        CR().A();
        return;
    L13:
        m.d("SingleGamePlayer", "SingleGamePlayer onGetSingleGameUrl game window does not exist.", new Object[0]);
        if (com.yy.base.g.f == true) goto L17;
        return;
    L17:
        throw new IllegalArgumentException("game window does not exist.");
    L18:
        h.c(x0.k(R.string.single_game_enter_fail), 1);
        cP(8);
        if (r4 != 1013) goto L23;
        MplInvalidType r8 = MplInvalidType.GAME_INVALID;
    L21:
        MR(r8);
        return;
    L23:
        if (r4 != 1014) goto L26;
        r8 = MplInvalidType.POWER_LOW;
        goto L21
    L26:
        if (r4 != 1015) goto L32;
        r8 = MplInvalidType.MONEY_LOW;
        goto L21
    }

    public void GR() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public com.yy.hiyo.game.framework.core.gameview.f HR() {
        com.yy.hiyo.game.framework.container.window.b r6 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        SimpleGameWindow r7 = new SimpleGameWindow(this.mContext, this, this.a0, AbstractWindow.WindowLayerType.USE_ALL_LAYER, 103, r6);
        this.Z = r7;
        return new com.yy.hiyo.game.framework.core.gameview.f(r7, this.A);
    }

    public void KR() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.x(new m0(x0.k(R.string.game_exit), true, true, null));
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void WP(j r6, int r7) {
        super.WP(r6, r7);
        m.l("SingleGamePlayer", "SingleGamePlayer onGameExitedInner", new Object[0]);
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.getGameInfo() == null) goto L19;
        GR();
        if (CR() == null) goto L11;
        CR().m();
    L11:
        if (this.X > 0) goto L13;
        return;
    L13:
        if (r7 == 7) goto L15;
        com.yy.game.gamemodule.simplegame.d.h(r6.getGameInfo().getGid(), this.X);
    L15:
        com.yy.game.gamemodule.simplegame.d.i(r6.getGameInfo().getGid(), this.X);
        this.X = 0;
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void d() {
        super.d();
        j r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.yy.hiyo.game.framework.module.growth.a.a.a(r1, new d(this));
        return;
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.a.getGameInfo().getGid();
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        cP(7);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e iP() {
        return CR();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public int kL(GameInfo r2, j r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L7;
        jP().d().JE(CocosProxyType.gamePlayAgain, "{}");
        this.X = System.currentTimeMillis();
        return 0;
    L7:
        return super.kL(r2, r3);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(j r7, int r8) {
        super.kQ(r7, r8);
        if (r7 == null) goto L30;
        if (r7.getGameInfo() == null) goto L30;
        m.l("SingleGamePlayer", "SingleGamePlayer onPlayGameFinish = " + r8, new Object[0]);
        if (r8 != 1) goto L13;
        LR(r7);
        if (this.X <= 0) goto L27;
        com.yy.game.gamemodule.simplegame.d.h(r7.getGameInfo().getGid(), this.X);
        com.yy.game.gamemodule.simplegame.d.j(r7.getGameInfo().getGid(), "", r7.getPlayerSessionId(), this.X);
        this.X = 0;
    L27:
        com.yy.game.gamemodule.simplegame.d.d(r7.getGameInfo().getGid());
        com.yy.game.gamemodule.simplegame.d.e(r7.getGameInfo().getGid());
        return;
    L13:
        if (r8 != 2) goto L27;
        String r9 = r7.getGameResult();
        m.l("SingleGamePlayer", "single game PKExceptionFinish result: %s", new Object[]{r9});
        if (p1.G(r9) == true) goto L34;
    L26:
        cP(1);
        goto L27
    L34:
        SingleGameExceptionBean r10 = (SingleGameExceptionBean) com.yy.base.utils.json.a.j(r9, SingleGameExceptionBean.class);     // Catch: Exception -> L24
        if (r10 == null) goto L26;
        if (p1.G(r10.type) == false) goto L26;
        if ("socket_disconnect".equals(r10.type) == false) goto L26;
        Message r11 = Message.obtain();     // Catch: Exception -> L24
        r11.what = com.yy.hiyo.game.framework.msg.a.n;     // Catch: Exception -> L24
        sendMessageSync(r11);     // Catch: Exception -> L24
    L24:
        e = move-exception;
        m.d("SingleGamePlayer", "single game pk exception: %s", new Object[]{e.toString()});
    L30:
        if (com.yy.base.g.f == true) goto L33;
        return;
    L33:
        throw new IllegalStateException("game play context or info can not be null");
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(j r7, int r8) {
        m.l("SingleGamePlayer", "SingleGamePlayer onLoadGameFinish = " + r8, new Object[0]);
        if (r8 != 0) goto L7;
        u.Z(this.b0);
        if (CR() == null) goto L12;
        CR().A0();
    L12:
        GameReportV1.Companion.reportGameStartPlayedTime(this.a.getGameInfo().getGid(), 0, Integer.toString(r8), "");
        return;
    L7:
        h.c(x0.k(R.string.game_loading_fail), 0);
        dP(1006, 2);
        if (r7 == null) goto L12;
        if (r7.getGameInfo() == null) goto L12;
        com.yy.game.gamemodule.simplegame.d.c(r7.getGameInfo().getGid());
        goto L12
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void mQ(j r4) {
        super.mQ(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGameInfo() == null) goto L15;
        m.d("SingleGamePlayer", "SingleGamePlayer onPlayGameStart", new Object[0]);
        com.yy.game.gamemodule.simplegame.protocol.a r0 = this.U;
        if (r0 == null) goto L12;
        GameModel r1 = this.Y;
        if (r1 == null) goto L12;
        r0.xO(r1, r1.getRoomid());
    L12:
        com.yy.game.gamemodule.simplegame.d.b(r4.getGameInfo().getGid(), r4.getGameInfo().getGameMode());
        this.X = System.currentTimeMillis();
        com.yy.game.gamemodule.simplegame.d.k(r4.getGameInfo().getGid(), r4.getPlayerSessionId());
        d1.u("played_" + r4.getGameInfo().getGid(), true);
        com.yy.game.gamemodule.simplegame.c.b();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(j r4) {
        super.oQ(r4);
        m.l("SingleGamePlayer", "SingleGamePlayer onPreGameExitInner", new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.getGameInfo() == null) goto L13;
        KR();
        u.Z(this.b0);
        com.yy.game.gamemodule.simplegame.d.a(r4.getGameInfo().getGid(), 3);
        com.yy.game.gamemodule.simplegame.protocol.a r5 = this.U;
        if (r5 == null) goto L12;
        r5.uO();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(j r2) {
        if (r2 == null) goto L8;
        if (r2.getGameInfo() == null) goto L8;
        ER(r2.getGameInfo());
        return 0;
    L8:
        if (com.yy.base.g.f == true) goto L12;
        return 1;
    L12:
        throw new IllegalArgumentException("onPreloadGame game info is null.");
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
        return new CocosProxyType[]{CocosProxyType.gameRecordChange, CocosProxyType.showSingleGameToastView, CocosProxyType.getCurrentSingleGameSaveState, CocosProxyType.gameForceExit, CocosProxyType.getSingleGameBestScore, CocosProxyType.hideBackBtn};
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@Nonnull j r1) {
        super.qQ(r1);
        CR().f();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r8, long r9, int r11, Vector<String> r12) {
        super.rQ(r8, r9, r11, r12);
        if (r12 != null) goto L5;
    L7:
        String r13 = "";
    L8:
        String r6 = r13;
        m.l("SingleGamePlayer", "SingleGamePlayer onReceiveGameEvent event: %d , result: %s", new Object[]{Integer.valueOf(r11), r6});
        FR(r8, r9, r11, r6);
        return;
    L5:
        if (r12.size() <= 0) goto L7;
        r13 = r12.get(0);
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return HR();
    }
}
