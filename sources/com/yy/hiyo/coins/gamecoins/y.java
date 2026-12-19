package com.yy.hiyo.coins.gamecoins;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class y implements com.yy.framework.core.t {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private FilterRunnable b;
    private w c;
    private com.yy.hiyo.coins.base.d d;
    private boolean f;
    private IGameFliterInterface g;

    class a implements IGameFliterInterface {
        final /* synthetic */ y a;

        /* JADX INFO: renamed from: com.yy.hiyo.coins.gamecoins.y$a$a, reason: collision with other inner class name */
        class C1782a implements com.yy.hiyo.coins.base.callback.a {
            final /* synthetic */ a a;

            C1782a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.coins.base.callback.a
            public void a() {
                y.b(this.a.a, null);
            }

            @Override // com.yy.hiyo.coins.base.callback.a
            public void b() {
                if (y.a(this.a.a) == null) goto L6;
                y.a(this.a.a).run();
                y.b(this.a.a, null);
                return;
            }
        }

        a(y r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public boolean filter(FilterRunnable r12) {
            if (y.a(this.a) == null) goto L6;
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter filter click coins frequently!!!!", new Object[0]);
            return true;
        L6:
            if (r12 == null) goto L38;
            GameInfo r0 = r12.gameInfo;
            if (r0 == null) goto L38;
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter start filter gid : %s  isGoldMode: %s", new Object[]{r0.getGid(), Boolean.valueOf(r12.gameInfo.isGoldMode())});
            if (r12.gameInfo.isGoldMode() == true) goto L13;
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter not goldGame : %s !!!!", new Object[]{r12.gameInfo.getGid()});
            return false;
        L13:
            boolean r1 = y.c(this.a, r12.gameInfo);
            com.yy.hiyo.game.service.bean.a r5 = r12.gameContext;
            Boolean r6 = Boolean.FALSE;
            boolean r7 = ((Boolean) r5.getExtendValue("isGoldGame", r6)).booleanValue();
            y r8 = this.a;
            if (r1 == false) goto L17;
            if (r7 == false) goto L17;
            boolean r9 = true;
        L18:
            y.e(r8, r9);
            com.yy.hiyo.game.service.bean.a r10 = r12.gameContext;
            if (r10 == null) goto L31;
            boolean r11 = ((Boolean) r10.getExtendValue("coins_game_from_invite", r6)).booleanValue();
            boolean r13 = ((Boolean) r12.gameContext.getExtendValue("coins_game_exit", r6)).booleanValue();
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter is invite: %s, isExitFromCoinGame:%b", new Object[]{Boolean.valueOf(r11), Boolean.valueOf(r13)});
            if (r11 == false) goto L23;
            return false;
        L23:
            y.f(this.a, r12.gameContext, r12.gameInfo);
            ((Boolean) r12.gameContext.getExtendValue("coins_game_need_update_coins", Boolean.TRUE)).booleanValue();
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter isGoldGame: %s !!!", new Object[]{Boolean.valueOf(r7)});
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter isShowUI: %s !!!!", new Object[]{Boolean.valueOf(r1)});
            r12.gameContext.addExtendValue("coins_game_show_flag_ui", Boolean.valueOf(y.d(this.a)));
            com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter gameFrom: %s ", new Object[]{r12.gameContext.mFrom});
            GameContextDef$JoinFrom r2 = r12.gameContext.getFrom();
            if (r2 != GameContextDef$JoinFrom.FROM_GAME) goto L26;
        L30:
            return false;
        L26:
            if (r2 == GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L30;
            if (r13 == true) goto L30;
            boolean r3 = r12.gameContext.getExtendValue("coin_grade", null) instanceof CoinGradeInfo;
        L32:
            y.b(this.a, r12);
            if (r3 == true) goto L36;
            y.b(this.a, null);
            return false;
        L36:
            ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).EN(y.a(this.a).gameInfo, ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getCoinGradeInfo(y.a(this.a).gameContext), new C1782a(this));
            return true;
        L31:
            r3 = false;
        L17:
            r9 = false;
        L38:
            return false;
        }

        @Override // com.yy.hiyo.game.base.gamemode.IGameFliterInterface
        public int getFilterPriority() {
            return 1;
        }
    }

    public y(com.yy.framework.core.ui.dialog.frame.h r3) {
        this.g = new a(this);
        this.a = r3;
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.p, this);
        this.c = (w) ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).kn();
        this.d = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).wi();
    }

    static /* synthetic */ FilterRunnable a(y r0) {
        return r0.b;
    }

    static /* synthetic */ FilterRunnable b(y r0, FilterRunnable r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ boolean c(y r0, GameInfo r1) {
        return r0.h(r1);
    }

    static /* synthetic */ boolean d(y r0) {
        return r0.f;
    }

    static /* synthetic */ boolean e(y r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ void f(y r0, com.yy.hiyo.game.service.bean.a r1, GameInfo r2) {
        r0.i(r1, r2);
    }

    private boolean h(GameInfo r8) {
        if (r8.isGoldMode() == true) goto L6;
        return false;
    L6:
        if (r8.getGoldDayStartTime() <= 0) goto L8;
    L10:
        Calendar r2 = Calendar.getInstance();
        int r3 = r2.get(11);
        long r4 = (r2.get(13) + (r2.get(12) * 60)) + ((r3 * 60) * 60);
        if (r8.getGoldDayStartTime() <= r4) goto L13;
    L15:
        return false;
    L13:
        if (r8.getGoldDayEndTime() < r4) goto L15;
        return true;
    L8:
        if (r8.getGoldDayEndTime() > 0) goto L10;
        return true;
    }

    private void i(com.yy.hiyo.game.service.bean.a r5, GameInfo r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L22;
        boolean r0 = r6.isGoldMode();
        if ((r5 instanceof com.yy.hiyo.game.service.bean.i) == false) goto L9;
        com.yy.hiyo.game.service.bean.i r7 = (com.yy.hiyo.game.service.bean.i) r5;
        r7.addExtendValue("hasPlayGoldGame", Boolean.valueOf(this.d.d()));
        r7.addExtendValue("isGoldGame", Boolean.valueOf(r0));
        r7.addExtendValue("goldGameEntry", Integer.valueOf(this.c.q(r6)));
        return;
    L9:
        if ((r5 instanceof com.yy.hiyo.game.service.bean.l) == false) goto L21;
        com.yy.hiyo.game.service.bean.l r8 = (com.yy.hiyo.game.service.bean.l) r5;
        r8.v(r0);
        if (r0 == true) goto L13;
    L17:
        r8.u(this.c.q(r6));
        return;
    L13:
        if (r8.getFrom() == GameContextDef$JoinFrom.FROM_GAME) goto L17;
        if (r8.getFrom() == GameContextDef$JoinFrom.FROM_PLAY_AGAIN) goto L17;
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter startTeam gid: %s is goldMode setAutoMatch", new Object[]{r6.getGid()});
        r8.p(true);
        goto L17
    L21:
        return;
    L22:
        return;
    }

    public void g() {
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).Ki(24, this.g);
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        if (r3.a != com.yy.appbase.notify.a.p) goto L8;
        com.yy.base.featurelog.d.b("FTGameCoins", "GameCoinsMatchFilter notify START_COINS_GAME_FROM_GUIDE", new Object[0]);
        FilterRunnable r4 = this.b;
        if (r4 == null) goto L9;
        r4.run();
        this.b = null;
        return;
    L9:
        return;
    }
}
