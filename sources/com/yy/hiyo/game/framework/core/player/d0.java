package com.yy.hiyo.game.framework.core.player;

import android.app.Activity;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GameResultDBBean;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.game.framework.module.ads.BannerAdPresent;
import com.yy.hiyo.game.framework.module.ads.InterstitialAdPresent;
import com.yy.hiyo.game.framework.module.ads.RewardAdPresent;
import com.yy.hiyo.game.framework.module.common.AppCallGamePresent;
import com.yy.hiyo.game.framework.module.common.ComGameCallAppRouter;
import com.yy.hiyo.game.framework.module.common.CurrencyChangedPresenter;
import com.yy.hiyo.game.framework.module.common.GameProfileCardPresenter;
import com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy.GameRpcProxyPresent;
import com.yy.hiyo.game.framework.module.relation.RelationPresenter;
import com.yy.hiyo.game.framework.report.GameReport;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d0 extends s implements u {
    GameMvpContext B;
    private final com.yy.appbase.util.m C;
    protected boolean D;
    protected long E;
    protected long F;
    private final com.yy.hiyo.game.framework.module.common.a G;
    private final CopyOnWriteArrayList<com.yy.hiyo.game.service.callback.m> H;
    private final androidx.lifecycle.t<CocoViewBean> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected boolean f966J;
    private long K;
    public com.yy.hiyo.game.framework.msg.controller.a L;
    private com.yy.hiyo.game.framework.msg.controller.c M;
    private com.yy.hiyo.game.framework.module.audiorecord.h N;
    private com.yy.hiyo.game.framework.module.group.f O;
    private com.yy.hiyo.game.framework.module.common.e P;
    private boolean Q;
    protected String R;
    androidx.lifecycle.t<Boolean> S;
    Runnable T;

    public d0(com.yy.framework.core.m r2, com.yy.hiyo.game.service.protocol.c r3) {
        super(r2, r3);
        this.H = new CopyOnWriteArrayList();
        this.I = new androidx.lifecycle.t();
        this.f966J = false;
        this.L = new com.yy.hiyo.game.framework.msg.controller.a();
        this.Q = false;
        this.S = new androidx.lifecycle.t(Boolean.TRUE);
        this.C = new com.yy.appbase.util.m();
        this.G = new com.yy.hiyo.game.framework.module.common.a(r2, jP().d());
    }

    public static /* synthetic */ void DQ(d0 r0) {
        r0.dR();
    }

    public static /* synthetic */ void EQ(d0 r0, String r1, String r2, long r3) {
        r0.ZQ(r1, r2, r3);
    }

    public static /* synthetic */ void FQ(d0 r0) {
        r0.eR();
    }

    public static /* synthetic */ void GQ(d0 r0, String r1) {
        r0.gR(r1);
    }

    public static /* synthetic */ void HQ(d0 r0, BaseGamePresenter r1) {
        r0.aR(r1);
    }

    public static /* synthetic */ void IQ(d0 r0, String r1, int r2, int r3) {
        r0.fR(r1, r2, r3);
    }

    public static /* synthetic */ void JQ(d0 r0, CocoViewBean r1) {
        r0.cR(r1);
    }

    public static /* synthetic */ void KQ(d0 r0, GameInfo r1, com.yy.hiyo.game.service.bean.j r2, GameInfo r3, int r4) {
        r0.bR(r1, r2, r3, r4);
    }

    static /* synthetic */ FragmentActivity LQ(d0 r0) {
        return super.getActivity();
    }

    private List<Class<? extends BaseGamePresenter>> UQ() {
        ArrayList r0 = new ArrayList();
        r0.add(ComGameCallAppRouter.class);
        r0.add(BannerAdPresent.class);
        r0.add(RewardAdPresent.class);
        r0.add(InterstitialAdPresent.class);
        r0.add(GameProfileCardPresenter.class);
        r0.add(GameRpcProxyPresent.class);
        r0.add(CurrencyChangedPresenter.class);
        r0.add(AppCallGamePresent.class);
        r0.add(RelationPresenter.class);
        return r0;
    }

    private void XQ(final String r8, final long r9, final String r11) {
        com.yy.base.taskexecutor.u.q(new b0(this, r11, r8, r9));
    }

    private /* synthetic */ void ZQ(String r12, String r13, long r14) {
        int r2 = com.yy.base.utils.json.a.f(r12).optInt("eventId", -1);     // Catch: JSONException -> L11
        if (r2 != (-1)) goto L6;
    L5:
        boolean r3 = false;
    L9:
        JSONObject r4 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L11
        r4.put("eventId", r2);     // Catch: JSONException -> L11
        r4.put("isSupport", r3);     // Catch: JSONException -> L11
        jP().d().y8(r13, r14, CocosProxyType.isEventCurrentSupportCallback, r4.toString());     // Catch: JSONException -> L11
        return;
    L6:
        com.yy.hiyo.game.service.c r5 = this.f;     // Catch: JSONException -> L11
        if (r5 == null) goto L5;
        r3 = r5.Ox(r2);     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
        com.yy.hiyo.game.framework.k.f("normalPlayer", "isEventCurrentSupport parse exception,json:%s", new Object[]{r12});
    }

    private /* synthetic */ void aR(BaseGamePresenter r2) {
        r2.a = this.a;
        r2.c = getEnvironment();
        r2.d = jP().d();
        r2.g = this.q;
        r2.m774if(this.L);
    }

    private /* synthetic */ void bR(GameInfo r1, com.yy.hiyo.game.service.bean.j r2, GameInfo r3, int r4) {
        if (r1.gid.equals(r3.gid) == false) goto L6;
        pQ(r2);
        return;
    }

    private /* synthetic */ void cR(CocoViewBean r5) {
        if (this.I == null) goto L15;
        if (r5 == null) goto L16;
        CocoViewBean r0 = new CocoViewBean();
        r0.setHeight(r5.getHeight());
        r0.setWidth(r5.getWidth());
        int[] r6 = r5.getLocation();
        if (this.mDeviceMgr != null) goto L8;
    L13:
        r0.setLocation(r6);
        this.I.q(r0);
        return;
    L8:
        if (com.yy.framework.core.ui.t.u() == false) goto L13;
        if (r6 == null) goto L13;
        if (r6.length != 2) goto L13;
        r6[1] = r6[1] - SystemUtils.m(this.mContext);
        goto L13
    L16:
        return;
    }

    private /* synthetic */ void dR() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20027421").p("function_Id", "7").p("event_time", String.valueOf(System.currentTimeMillis())).p("error_code", "0").p("room_id", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid());
        com.yy.base.logger.m.l("NormalGamePlayer", com.yy.base.utils.json.a.o(r0), new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(r0);
    }

    private /* synthetic */ void eR() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20027421").p("function_Id", "5").p("event_time", String.valueOf(System.currentTimeMillis())).p("error_code", "0").p("room_id", this.a.getPlayerSessionId()).p("gid", this.a.getGameInfo().getGid());
        com.yy.base.logger.m.l("NormalGamePlayer", com.yy.base.utils.json.a.o(r0.i()), new Object[0]);
        com.yy.yylite.commonbase.hiido.i.O(r0);
    }

    private /* synthetic */ void fR(String r1, int r2, int r3) {
        qR(r1, r2, r3);
    }

    private /* synthetic */ void gR(String r5) {
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L4
        final String r0 = r6.optString(RemoteMessageConst.Notification.URL, "");     // Catch: JSONException -> L4
        final int r1 = r6.optInt("width", 0);     // Catch: JSONException -> L4
        final int r7 = r6.optInt("height", 0);     // Catch: JSONException -> L4
        com.yy.base.taskexecutor.u.W(new c0(this, r0, r1, r7));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("NormalGamePlayer", e);
    }

    private void nR() {
        ArrayList r0 = new ArrayList(UQ());
        if (VQ() == null) goto L5;
        r0.addAll(VQ());
    L5:
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Class r2 = (Class) r1.next();
        this.B.getPresenter(r2);
        goto L7
    }

    private void pR() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.u, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.n, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.b, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.C, this);
    }

    private void qR(String r3, int r4, int r5) {
        if (iP() != null) goto L6;
        return;
    L6:
        if (com.yy.base.utils.r.e(r3) == false) goto L8;
        return;
    L8:
        com.yy.appbase.ui.webview.a r0 = new com.yy.appbase.ui.webview.a(this.mContext);
        r0.Y(r3, r4, r5);
        iP().getViewPanelLayer().xc(r0, false);
    }

    private void rR() {
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 != null) goto L5;
    L8:
        this.C.b(getActivity());
        return;
    L5:
        if (r0.R2().yf().mode == (-1)) goto L8;
        com.yy.base.logger.m.l("NormalGamePlayer", "unDoKeepScreenOn return: cid: %s, %d", new Object[]{r0.e(), Integer.valueOf(r0.R2().yf().mode)});
    }

    private void sR() {
        unregisterFromMsgDispatcher();
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.u, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.b, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.n, this);
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.C, this);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public androidx.lifecycle.t<CocoViewBean> BG() {
        return this.I;
    }

    @Override // com.yy.hiyo.game.framework.core.player.u
    @Nullable
    public ViewGroup FL() {
        if (iP() != null) goto L5;
        return null;
    L5:
        if (iP().h() != null) goto L7;
        return null;
    L7:
        return iP().h().getExtLayer();
    }

    @Override // com.yy.hiyo.game.framework.core.player.u
    public void He(@NotNull Runnable r1, boolean r2) {
        this.T = r1;
        this.Q = r2;
        cP(1);
    }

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
        return 6;
    }

    protected void NQ() {
        GameResultBean r0 = this.a.getGameResultBean();
        GameResultWebBean r1 = this.d;
        int r2 = 1;
        if (r1 == null) goto L21;
        if (r1.getResult() == null) goto L21;
        if (r1.getResult().getUsers() == null) goto L21;
        if (p1.E(r1.getResult().getResulttype()) == true) goto L26;
        String r3 = r1.getResult().getResulttype();
        r3.hashCode();
        if (r3.equals("not_draw") == false) goto L15;
        if (r0 == null) goto L26;
    L27:
        cP(r2);
        return;
    L15:
        if (r3.equals("notstart") == false) goto L27;
        r2 = MQ();
    L26:
        r2 = 5;
    L21:
        if (com.yy.base.g.f == false) goto L26;
        boolean r4 = d1.g("gameautofirstpage", false);
        boolean r5 = d1.g("gameautoopen", false);
        if (r4 == true) goto L27;
        if (r5 == false) goto L26;
        goto L26
    }

    protected synchronized void OQ() {
        monitor-enter(this);
        boolean r0 = false;
        this.d = (GameResultWebBean) com.yy.base.utils.json.a.j(this.a.getGameResult(), GameResultWebBean.class);     // Catch: Throwable -> L6 Exception -> L8
    L10:
        GameResultBean r1 = com.yy.hiyo.game.framework.module.result.a.a(this.d, this.a);     // Catch: Throwable -> L6
        if (r1 == null) goto L16;
        GameResultBean.Builder r2 = GameResultBean.newBuilder(r1);     // Catch: Throwable -> L6
        if (mP() != 2) goto L15;
        r0 = true;
    L15:
        r1 = r2.isExitFromGame(r0).sessionId(this.R).build();     // Catch: Throwable -> L6
    L16:
        this.a.setGameResultBean(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("NormalGamePlayer", e.getMessage(), new Object[0]);     // Catch: Throwable -> L6
        goto L10
    }

    @Override // com.yy.hiyo.game.framework.core.player.u
    @NotNull
    public e0 PL() {
        return iP().getViewPanelLayer();
    }

    public com.yy.hiyo.game.framework.msg.controller.a PQ() {
        return this.L;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void QP(com.yy.hiyo.game.service.callback.m r2) {
        if (r2 == null) goto L4;
        this.H.add(r2);
    L4:
        hR();
    }

    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        return null;
    }

    protected final long RQ() {
        return this.F;
    }

    protected final long SQ() {
        return this.E;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void TP(GameMessageModel r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.yy.hiyo.game.framework.k.h("baseGame", "notifyGameInvite", new Object[0]);
        com.yy.hiyo.game.framework.msg.controller.a r0 = this.L;
        if (r0 == null) goto L9;
        r0.a(r4, AppNotifyGameDefine.NotifyInvitation);
        return;
    }

    public final GameMvpContext TQ() {
        return this.B;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void UP(final CocoViewBean r2) {
        com.yy.base.taskexecutor.u.W(new z(this, r2));
    }

    public List<Class<? extends BaseGamePresenter>> VQ() {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public synchronized void WP(com.yy.hiyo.game.service.bean.j r4, int r5) {
        monitor-enter(this);
        sR();     // Catch: Throwable -> L34
        if (r4 != null) goto L6;
    L10:
        com.yy.hiyo.game.framework.msg.controller.c r6 = this.M;     // Catch: Throwable -> L34
        if (r6 == null) goto L13;
        r6.tO();     // Catch: Throwable -> L34
        this.M = null;     // Catch: Throwable -> L34
    L13:
        com.yy.hiyo.game.framework.module.audiorecord.h r7 = this.N;     // Catch: Throwable -> L34
        if (r7 == null) goto L16;
        r7.tO();     // Catch: Throwable -> L34
        this.N = null;     // Catch: Throwable -> L34
    L16:
        com.yy.hiyo.game.framework.module.common.e r8 = this.P;     // Catch: Throwable -> L34
        if (r8 == null) goto L19;
        r8.IO();     // Catch: Throwable -> L34
        this.P = null;     // Catch: Throwable -> L34
    L19:
        com.yy.hiyo.game.framework.module.group.f r9 = this.O;     // Catch: Throwable -> L34
        if (r9 == null) goto L22;
        r9.destroy();     // Catch: Throwable -> L34
        this.O = null;     // Catch: Throwable -> L34
    L22:
        this.G.yO();     // Catch: Throwable -> L34
        Iterator<com.yy.hiyo.game.service.callback.m> r10 = this.H.iterator();     // Catch: Throwable -> L34
    L24:
        if (r10.hasNext() == false) goto L28;
        com.yy.hiyo.game.service.callback.m r0 = r10.next();     // Catch: Throwable -> L34
        if (r0 == null) goto L24;
        r0.a(this.a.getGameInfo(), this.a);     // Catch: Throwable -> L34
        goto L24
    L28:
        this.H.clear();     // Catch: Throwable -> L34
        Runnable r11 = this.T;     // Catch: Throwable -> L34
        if (r11 == null) goto L31;
        r11.run();     // Catch: Throwable -> L34
    L31:
        this.T = null;     // Catch: Throwable -> L34
        monitor-exit(this);
        return;
    L6:
        if (r4.getGameInfo() == null) goto L10;
        if (r4.getGameInfo().getGameMode() == 8) goto L10;
        rR();     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }

    public void WQ(GameResultBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getWinners() == null) goto L13;
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).Pk(GameResultDBBean.class);
        if (r0 != null) goto L9;
        return;
    L9:
        if (r3.isDraw() == true) goto L14;
        com.yy.hiyo.game.framework.bean.p.f().g(r3, r0);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void YP() {
        this.D = true;
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getGameInfo() != null) goto L7;
        return;
    L7:
        if (this.a.getGameInfo().getGameMode() == 8) goto L12;
        this.C.a(getActivity());
        return;
    }

    public boolean YQ() {
        return this.Q;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    @CallSuper
    public int Yx(final GameInfo r8, final com.yy.hiyo.game.service.bean.j r9) {
        this.a = r9;
        this.f966J = false;
        this.Q = false;
        this.p.d();
        GameReport r1 = this.p;
        String r2 = r8.gid;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1.p(r2);
        GameReport r4 = this.p;
        if (r8.getModulerVer() == null) goto L9;
        r3 = r8.getModulerVer();
    L9:
        r4.q(r3);
        this.p.r(this.a);
        if (r9 == null) goto L20;
        r9.setGameInfo(r8);
        if (this.a.getGameInfo().isWebGame() == true) goto L19;
        String r5 = com.yy.hiyo.game.framework.download.j.h(this.a.getGameInfo());
        if (d1.g("key_game_local_dev", false) == false) goto L18;
        String r6 = d1.o("key_game_local_dev_path");
        if (p1.G(r6) == false) goto L18;
        r5 = r6;
    L18:
        this.a.gamePath = r5;
    L19:
        this.f966J = ((Boolean) r9.getExtendValue("isGoldGame", Boolean.FALSE)).booleanValue();
    L20:
        GameMvpContext r7 = new GameMvpContext(getActivity(), new v(this));
        this.B = r7;
        this.q.b = this.o;
        r7.d = SP();
        nP().E0(Lifecycle.Event.ON_CREATE);
        nP().E0(Lifecycle.Event.ON_START);
        this.o.p();
        boolean r10 = true;
        if (oR(r9) != 0) goto L40;
        lR();
        nR();
        String[] r11 = com.yy.appbase.util.d.c("game");     // Catch: Exception -> L33
        if (r11 != null) goto L26;
    L35:
        r10 = false;
    L36:
        if (r10 == true) goto L38;
        pQ(r9);
    L39:
        return 0;
    L38:
        com.yy.hiyo.game.framework.download.d.g().d(new w(this, r8, r9));
        goto L39
    L26:
        if (r11.length <= 0) goto L35;
        int r12 = r11.length;     // Catch: Exception -> L33
        int r13 = 0;
    L28:
        if (r13 >= r12) goto L35;
        if (r11[r13].contains(r8.gid) == true) goto L36;
        r13 = r13 + 1;
    L33:
        e = move-exception;
        com.yy.base.logger.m.d("NormalGamePlayer", "joinGame error: " + Log.getStackTraceString(e), new Object[0]);
        goto L35
    L40:
        ZP(1005);
        return 1;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void bQ() {
        String r1 = this.a.getGameInfo().gid;
        if (this.a.getPlayerSessionId() != null) goto L5;
        String r2 = "";
    L6:
        com.yy.hiyo.game.framework.net.moitor.a r0 = new com.yy.hiyo.game.framework.net.moitor.a(r1, "proxy", r2);
        jP().f(this.a);
        jP().e().uO().yO(r0);
        return;
    L5:
        r2 = this.a.getPlayerSessionId();
        goto L6
    }

    @Override // com.yy.hiyo.game.service.b
    public Activity getContext() {
        return LQ(this);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void hQ(com.yy.hiyo.game.service.bean.j r10, int r11) {
        long r0 = 0;
        if (r11 != 1) goto L19;
        if (com.yy.base.g.f == false) goto L8;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_info_error), 0);
    L8:
        if (xP() == true) goto L15;
        if (r10.mFrom != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L12;
        int r2 = 14;
    L13:
        cP(r2);
        goto L15
    L12:
        r2 = 12;
    L15:
        if (this.a.getGameInfo() == null) goto L17;
        com.yy.base.taskexecutor.u.q(new x(this));
    L17:
        GameModel r3 = GameModel.newBuilder().gameInfo(this.a.getGameInfo()).roomid(this.a.getPlayerSessionId()).build();
        int r4 = (int) (System.currentTimeMillis() - this.E);
        int r5 = this.a.getFrom().getId();
        GameStateDef$GAME_FINISH_REASON r6 = GameStateDef$GAME_FINISH_REASON.INIT_ERROR;
    L38:
        com.yy.hiyo.game.framework.report.h.m(r3, r4, r5, r6.value(), 0, this.f966J);
    L42:
        kR(r10, r11);
        com.yy.hiyo.game.service.bean.j r12 = this.a;
        if (r12 == null) goto L45;
        GameInfo r13 = r12.getGameInfo();
    L46:
        if (r13 == null) goto L52;
        GameReportV1.Companion r7 = GameReportV1.Companion;
        String r14 = r13.gid;
        if (r11 != 0) goto L50;
        r0 = System.currentTimeMillis() - this.E;
    L50:
        r7.reportGameFirstFrameTime(r14, r0, Integer.toString(r11));
        return;
    L52:
        return;
    L45:
        r13 = null;
        goto L46
    L19:
        if (r11 == 6) goto L21;
        if (r11 != 0) goto L36;
        this.F = System.currentTimeMillis();
        if (this.a.getGameInfo() == null) goto L28;
        com.yy.base.taskexecutor.u.q(new y(this));
    L28:
        if (r10.getGameInfo().isWebGame() == false) goto L30;
    L33:
        IComGameCallAppCallBack r8 = new com.yy.hiyo.game.framework.msg.controller.g(0, jP().d());
    L34:
        this.L.d(r8);
        goto L42
    L30:
        if (r10.getGameInfo().isUnityGame() == true) goto L33;
        r8 = new com.yy.hiyo.game.framework.msg.controller.f(r10.getPlayerSessionId(), 0, jP().d());
        goto L34
    L36:
        if (r11 != 3) goto L40;
        r3 = this.a.buildGameModel();
        r4 = (int) (System.currentTimeMillis() - this.E);
        r5 = this.a.getFrom().getId();
        r6 = GameStateDef$GAME_FINISH_REASON.OVER_TIME;
        goto L38
    L40:
        if (r11 != 4) goto L42;
        cP(16);
        goto L42
    L21:
        if (xP() == true) goto L42;
        gP(17, r10.mFrom);
        goto L42
    }

    public abstract void hR();

    public void iR(boolean r1) {
    }

    public void jR(boolean r1) {
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public int kL(GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
        return 1;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void kQ(com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    public void kR(com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    @CallSuper
    void lR() {
        ((ComGameCallAppRouter) this.B.getPresenter(ComGameCallAppRouter.class)).lf(this);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void mQ(com.yy.hiyo.game.service.bean.j r1) {
    }

    protected void mR(UserSpeakStatus r1) {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r6) {
        super.notify(r6);
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.a0.u) goto L8;
        if (iP() == null) goto L34;
        iP().j();
        return;
    L34:
        return;
    L8:
        if (r0 != com.yy.framework.core.e.e) goto L24;
        com.yy.base.logger.m.o();
        boolean r7 = ((Boolean) r6.b).booleanValue();
        if (iP() == null) goto L36;
        iR(r7);
        iP().p(r7, this.mWindowMgr.f());
        com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a r1 = jP().e().vO();
        String r2 = Xj().getPlayerSessionId();
        if (r7 == false) goto L14;
        r1.vO(r2);
    L15:
        long r3 = System.currentTimeMillis();
        if (r7 == false) goto L22;
        long r4 = r3 - this.K;
        com.yy.base.logger.m.l("NormalGamePlayer", "enter background duration:%d", new Object[]{Long.valueOf(r4)});
        if (isPlaying() == true) goto L20;
        return;
    L20:
        if (r4 < 86400000) goto L38;
        cP(1);
        return;
    L38:
        return;
    L22:
        this.K = r3;
        return;
    L14:
        r1.uO(r2);
        goto L15
    L36:
        return;
    L24:
        if (r0 != com.yy.appbase.notify.a.C) goto L29;
        Object r8 = r6.b;
        if ((r8 instanceof UserSpeakStatus) == false) goto L41;
        mR((UserSpeakStatus) r8);
        return;
    L41:
        return;
    L29:
        if (r0 != com.yy.framework.core.e.n) goto L43;
        Object r9 = r6.b;
        if ((r9 instanceof Boolean) == false) goto L44;
        jR(((Boolean) r9).booleanValue());
        return;
    L44:
        return;
    }

    @Override // com.yy.hiyo.game.service.b
    public com.yy.hiyo.game.service.bean.c o2() {
        if (iP() != null) goto L5;
        return null;
    L5:
        if (iP().h() != null) goto L7;
        return null;
    L7:
        return iP().h().getEngineContext();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void oQ(com.yy.hiyo.game.service.bean.j r1) {
    }

    public abstract int oR(com.yy.hiyo.game.service.bean.j r1);

    @Override // com.yy.hiyo.game.framework.core.player.s, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowExitEvent(boolean r1) {
        super.onWindowExitEvent(r1);
        rR();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        if (YQ() == true) goto L5;
    L7:
        rR();
        return;
    L5:
        if (iP() == null) goto L7;
        iP().m();
        goto L7
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r5, KeyEvent r6) {
        if (r5 != 4) goto L13;
        if (r6.getAction() != 1) goto L13;
        androidx.lifecycle.t<Boolean> r7 = this.k;
        if (r7 != null) goto L9;
    L11:
        return true;
    L9:
        if (r7.f().booleanValue() == false) goto L11;
        d();
    L13:
        if (r5 != 24) goto L21;
        if (r6.getAction() != 0) goto L21;
        com.yy.base.logger.m.l("NormalGamePlayer", "KEYCODE_VOLUME_UP", new Object[0]);
        if (iP() == null) goto L28;
        iP().k(true);
        return true;
    L28:
        return false;
    L21:
        if (r5 != 25) goto L28;
        if (r6.getAction() != 0) goto L28;
        com.yy.base.logger.m.l("NormalGamePlayer", "VOLUME_KEY_DOWN", new Object[0]);
        if (iP() == null) goto L28;
        iP().k(false);
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        super.onWindowShown(r2);
        if (this.D == false) goto L6;
        this.C.a(getActivity());
        return;
    }

    public androidx.lifecycle.t<Boolean> pP() {
        return this.S;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    void pQ(com.yy.hiyo.game.service.bean.j r5) {
        com.yy.hiyo.game.framework.msg.controller.c r0 = QQ();
        this.M = r0;
        if (r0 == null) goto L5;
        r0.vO(r5.getGameInfo());
    L5:
        super.pQ(r5);
        com.yy.hiyo.game.framework.module.audiorecord.h r1 = new com.yy.hiyo.game.framework.module.audiorecord.h(getEnvironment(), jP().d(), this.L);
        this.N = r1;
        r1.vO(r5.getGameInfo());
        this.G.init();
        com.yy.hiyo.game.framework.module.common.e r2 = new com.yy.hiyo.game.framework.module.common.e(getEnvironment(), this, jP().d());
        this.P = r2;
        r2.init();
        com.yy.hiyo.game.framework.module.group.f r3 = new com.yy.hiyo.game.framework.module.group.f(getEnvironment(), jP().d(), PQ());
        this.O = r3;
        r3.vO(r5.getGameInfo());
        jP().d().uk(this.G);
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    @CallSuper
    public void qQ(@Nonnull com.yy.hiyo.game.service.bean.j r3) {
        pR();
        this.F = 0;
        this.E = System.currentTimeMillis();
        if (com.yy.base.g.t == true) goto L6;
        this.K = System.currentTimeMillis();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public GameInfo qw() {
        return this.a.getGameInfo();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected CocosProxyType[] rP() {
        return new CocosProxyType[]{CocosProxyType.isEventCurrentSupport, CocosProxyType.showWebViewDialog};
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r1, long r2, int r4, Vector<String> r5) {
    }

    @Override // com.yy.hiyo.game.service.b
    public com.yy.hiyo.game.service.bean.j s() {
        return Xj();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected boolean sQ(String r3, long r4, int r6, Vector<String> r7) {
        if (r7 != null) goto L4;
    L6:
        final String r0 = "";
    L8:
        if (r6 != CocosProxyType.showWebViewDialog.getEvent()) goto L12;
        com.yy.base.taskexecutor.u.q(new a0(this, r0));
        return true;
    L12:
        if (r6 != CocosProxyType.isEventCurrentSupport.getEvent()) goto L15;
        XQ(r3, r4, r0);
    L15:
        return super.sQ(r3, r4, r6, r7);
    L4:
        if (r7.size() <= 0) goto L6;
        r0 = r7.get(0);
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> vP() {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void vQ() {
        super.vQ();
        this.d = null;
    }

    @Override // com.yy.hiyo.game.service.b
    public GameInfo yG() {
        return qw();
    }
}
