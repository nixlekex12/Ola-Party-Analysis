package com.yy.game.gamemodule.simplegame.samescreen;

import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.ui.toast.h;
import com.yy.base.g;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.gamemodule.simplegame.SimpleGameType;
import com.yy.game.gamemodule.simplegame.SimpleGameWindow;
import com.yy.game.gamemodule.simplegame.d;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.core.gameview.BaseGameView;
import com.yy.hiyo.game.framework.core.gameview.f;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.e;
import java.util.HashMap;
import java.util.Vector;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public class b extends d0 {
    private long U;
    private com.yy.game.gamemodule.simplegame.a V;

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
            return SimpleGameType.SAMESCREEN;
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

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.samescreen.b$b, reason: collision with other inner class name */
    class C0914b implements Function1<Boolean, Unit> {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.samescreen.b$b$a */
        class a implements IGameDialogCallback {
            final /* synthetic */ C0914b a;

            a(C0914b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onCancel() {
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onOk() {
                this.a.a.dP(1002, 2);
            }
        }

        C0914b(b r1) {
            this.a = r1;
        }

        public Unit a(Boolean r5) {
            if (r5.booleanValue() == true) goto L5;
        L7:
            this.a.cP(2);
            return null;
        L5:
            if (this.a.iP() == null) goto L7;
            this.a.iP().E(x0.k(R.string.samescreen_game_exit_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), new a(this));
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    b(m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.V = new a(this);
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

    private void yR() {
        if (com.yy.appbase.account.b.r() == false) goto L11;
        long r0 = d1.m("play_game_time");
        if (r0 > 0) goto L9;
        com.yy.base.logger.m.l("SameScreenGamePlayer", "KEY_PLAY_GAME lastTime <= 0", new Object[0]);
    L7:
        d1.r("play_game_count");
        return;
    L9:
        if ((System.currentTimeMillis() - r0) <= 86400000) goto L13;
        com.yy.base.logger.m.l("SameScreenGamePlayer", "KEY_PLAY_GAME >", new Object[0]);
        goto L7
    L13:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void WP(j r7, int r8) {
        super.WP(r7, r8);
        com.yy.base.logger.m.l("SameScreenGamePlayer", "SameScreenPlayer onGameExitedInner", new Object[0]);
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.getGameInfo() == null) goto L19;
        wR();
        if (iP() == null) goto L10;
        iP().m();
    L10:
        yR();
        if (this.U <= 0) goto L14;
        d.f(r7.getGameInfo().getGid(), this.U);
        this.U = 0;
    L14:
        if (r8 != 1) goto L18;
        ((e) getServiceManager().U(e.class)).play("samescreenGameOver");
        HashMap r9 = new HashMap(2);
        r9.put("reportType", "1");
        r9.put("gameId", r7.getGameInfo().getGid());
        HttpUtil.httpReq(UriProvider.j("/single/sameScreen/report"), r9, 2, null);
        return;
    L18:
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
        com.yy.hiyo.game.framework.module.growth.a.a.a(r1, new C0914b(this));
        return;
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.a.getGameInfo().getGid();
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        dP(1004, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(j r4, int r5) {
        super.kQ(r4, r5);
        if (r4 == null) goto L17;
        if (r4.getGameInfo() == null) goto L17;
        com.yy.base.logger.m.l("SameScreenGamePlayer", "SingleGamePlayer onPlayGameFinish = " + r5, new Object[0]);
        if (r5 != 1) goto L10;
    L11:
        cP(1);
        d.d(r4.getGameInfo().getGid());
    L12:
        if (r5 != 1) goto L14;
        d.g(r4.getGameInfo().getGid());
    L14:
        d.e(r4.getGameInfo().getGid());
        return;
    L10:
        if (r5 != 2) goto L12;
    L17:
        if (g.f == true) goto L20;
        return;
    L20:
        throw new IllegalStateException("game play context or info can not be null");
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(j r5, int r6) {
        super.kR(r5, r6);
        com.yy.base.logger.m.l("SameScreenGamePlayer", "SingleGamePlayer onLoadGameFinish = " + r6, new Object[0]);
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.getGameInfo() == null) goto L16;
        if (r6 == 0) goto L9;
        h.c(x0.k(R.string.game_loading_fail), 0);
        dP(1006, 2);
        d.c(r5.getGameInfo().getGid());
        return;
    L9:
        if (iP() == null) goto L14;
        iP().A0();
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void mQ(j r2) {
        super.mQ(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getGameInfo() == null) goto L10;
        com.yy.game.gamemodule.simplegame.c.a();
        d.b(r2.getGameInfo().getGid(), r2.getGameInfo().getGameMode());
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void oQ(j r2) {
        super.oQ(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getGameInfo() == null) goto L10;
        zR();
        d.a(r2.getGameInfo().getGid(), 2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(j r2) {
        if (r2 == null) goto L8;
        if (r2.getGameInfo() == null) goto L8;
        return 0;
    L8:
        if (g.f == true) goto L12;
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
        return new CocosProxyType[0];
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@Nonnull j r2) {
        super.qQ(r2);
        if (iP() == null) goto L5;
        iP().f();
        iP().A();
    L5:
        ((e) getServiceManager().U(e.class)).play("samescreenSelectGame");
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void rQ(String r1, long r2, int r4, Vector<String> r5) {
        com.yy.base.logger.m.l("SameScreenGamePlayer", "SameScreenPlayer onReceiveGameEvent: %d", new Object[]{Integer.valueOf(r4)});
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return xR();
    }

    public void wR() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public BaseGameView<? extends com.yy.hiyo.game.framework.core.gameview.b> xR() {
        com.yy.hiyo.game.framework.container.window.b r6 = new com.yy.hiyo.game.framework.container.window.b(this.a.getGameInfo().isSupportFullScreen());
        SimpleGameWindow r7 = new SimpleGameWindow(this.mContext, this, this.V, AbstractWindow.WindowLayerType.USE_ALL_LAYER, 103, r6);
        if (this.a.getGameInfo().getScreenDire() != 2) goto L5;
        int r0 = 0;
    L6:
        r7.setScreenOrientationType(r0);
        return new f(r7, this.A);
    L5:
        r0 = 3;
        goto L6
    }

    public void zR() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L6;
        r0.x(new m0(x0.k(R.string.game_exit), true, true, null));
        return;
    }
}
