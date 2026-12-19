package com.yy.hiyo.game.framework.match;

import android.os.SystemClock;
import com.live.party.R;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.callback.o;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends k {
    protected com.yy.hiyo.game.service.protocol.d a;
    public MatchGameWindow b;
    private volatile boolean c;
    protected volatile boolean d;
    protected long f;
    public volatile i g;
    public volatile GameInfo h;
    public volatile GameInfo i;

    public a(m r1, com.yy.hiyo.game.service.protocol.d r2) {
        super(r1);
        this.a = r2;
    }

    public void AO(MatchGameWindow r5) {
        com.yy.base.logger.m.l("AbsGameMatcher", "showMatchGameView", new Object[0]);
        this.b = r5;
        if (r5 == null) goto L6;
        this.mWindowMgr.r(r5, false);
        return;
    }

    public boolean HJ() {
        return this.c;
    }

    public abstract void R6(GameInfo r1, i r2, o r3);

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        int r0 = r4.a;
        if (r0 != com.yy.framework.core.e.e) goto L11;
        if (this.b != null) goto L7;
        return;
    L7:
        if (((Boolean) r4.b).booleanValue() == false) goto L9;
        tO(true);
        return;
    L9:
        tO(false);
        return;
    L11:
        if (r0 == com.yy.framework.core.e.p) goto L13;
        return;
    L13:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L20;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        wO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.b != r2) goto L6;
        this.b = null;
        return;
    }

    public abstract void tO(boolean r1);

    public void uO(GameInfo r2, i r3) {
        this.c = true;
        com.yy.hiyo.game.service.protocol.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r2, r3);
        return;
    }

    public void vO(GameInfo r2, i r3, int r4) {
        this.c = false;
        com.yy.hiyo.game.service.protocol.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.e(r2, r3, r4);
        return;
    }

    public abstract void wO();

    protected synchronized boolean xO(GameInfo r11, i r12, String r13, String r14) {
        monitor-enter(this);
    L38:
        th = move-exception;
        throw th;
    L4:
        if (this.b == null) goto L36;
        if (r11 == null) goto L36;
        if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L10;
        long r2 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;     // Catch: Throwable -> L38
    L11:
        com.yy.hiyo.game.framework.report.metric.a.a = 0;     // Catch: Throwable -> L38
        if (p1.E(r14) == false) goto L17;
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r2, "10006");     // Catch: Throwable -> L38
        monitor-exit(this);
        return false;
    L17:
        if (this.d == false) goto L22;
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r2, "10007");     // Catch: Throwable -> L38
        monitor-exit(this);
        return false;
    L22:
        if (p1.k(r13, r11.getGid()) == true) goto L27;
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r2, "10005");     // Catch: Throwable -> L38
        monitor-exit(this);
        return false;
    L27:
        this.d = true;     // Catch: Throwable -> L38
        if (r12 != null) goto L30;
    L32:
        boolean r9 = false;
    L33:
        GameDataModel.instance.postGameMatch(this.g.n(r11));     // Catch: Throwable -> L38
        com.yy.hiyo.game.framework.report.h.m(this.g.n(this.h), (int) (System.currentTimeMillis() - this.f), 0, GameStateDef$GAME_FINISH_REASON.FINISH.value(), 1, r9);     // Catch: Throwable -> L38
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchNotify", r2, "0");     // Catch: Throwable -> L38
        com.yy.base.logger.m.l("AbsGameMatcher", "onGameMatchSuccess", new Object[0]);     // Catch: Throwable -> L38
        monitor-exit(this);
        return true;
    L30:
        if (((Boolean) r12.getExtendValue("isGoldGame", Boolean.FALSE)).booleanValue() == false) goto L32;
        r9 = true;
        goto L33
    L10:
        r2 = 0;
    L36:
        monitor-exit(this);
        return false;
    }

    public void yO(boolean r4) {
        MatchGameWindow r0 = this.b;
        if (r0 == null) goto L8;
        this.mWindowMgr.p(false, r0);
        if (r4 == false) goto L9;
        this.b = null;
        return;
    L9:
        return;
    }

    public void zO() {
        this.c = false;
    }
}
