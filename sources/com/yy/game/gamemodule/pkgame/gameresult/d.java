package com.yy.game.gamemodule.pkgame.gameresult;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.game.gamemodule.pkgame.gameresult.pkevent.PkEventResultPage;
import com.yy.game.gamemodule.pkgame.gameresult.pkevent.PkEventResultService;
import com.yy.game.gamemodule.pkgame.gameresult.ui.rank.GameResultSupportRank;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameCommonConfig;
import com.yy.hiyo.game.base.config.GameCommonConfigData;
import com.yy.hiyo.game.service.v;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static volatile d a;

    private d() {
    }

    public static d b() {
        if (a != null) goto L15;
        monitor-enter(d.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new d();     // Catch: Throwable -> L11
    L9:
        monitor-exit(d.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private boolean c(com.yy.hiyo.game.service.bean.i r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (((v) ServiceManagerProxy.getService(v.class)).gf(r2) == false) goto L6;
        return true;
    }

    private boolean d(l r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.K2() != null) goto L6;
        return false;
    L6:
        return r2.K2().isSupportRank;
    }

    private boolean e(l r6) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_COMMON_CONFIG);
        if ((r0 instanceof GameCommonConfig) == false) goto L7;
        GameCommonConfigData r1 = ((GameCommonConfig) r0).getData();
        if (r1 == null) goto L7;
        boolean r2 = r1.getGameResultPageWithGallery();
    L8:
        com.yy.base.logger.m.l("GameResultViewFactory", "GameCommonConfig getGameResultPageWithGallery=" + r2, new Object[0]);
        if (r2 == false) goto L11;
        boolean r3 = com.yy.appbase.abtest.serverab.c.d.matchB();
        com.yy.base.logger.m.l("GameResultViewFactory", "SOCIAL_GAME_MATCH=" + r3, new Object[0]);
    L12:
        if (r3 == true) goto L20;
        if (r6 != null) goto L15;
        com.yy.hiyo.game.service.bean.j r7 = null;
    L16:
        Object r8 = com.yy.framework.core.v.r().m(com.yy.appbase.growth.l.h0, r7);
        if ((r8 instanceof Boolean) == false) goto L21;
        boolean r4 = ((Boolean) r8).booleanValue();
        com.yy.base.logger.m.l("GameResultViewFactory", "PK_MATCH_INTERACTION_HIT=" + r4, new Object[0]);
        return r4;
    L21:
        return r3;
    L15:
        r7 = r6.K2();
        goto L16
    L20:
        return r3;
    L11:
        r3 = false;
    L7:
        r2 = false;
        goto L8
    }

    @NonNull
    public n a(Context r5, GameInfo r6, l r7) {
        if (r6 == null) goto L46;
        if (r6.getGameMode() != 1) goto L26;
        if (r6.getScreenDire() != 1) goto L22;
        if (c(r7.K2().getPkMatchContext()) == false) goto L12;
        return new PkEventResultPage(r5, new PkEventResultService(r7));
    L12:
        if (e(r7) == false) goto L16;
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.i(r5, r7, r6);
    L16:
        if (d(r7) == false) goto L20;
        return new GameResultSupportRank(r5, r7, r6);
    L20:
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.l(r5, r7, r6);
    L22:
        if (r6.getScreenDire() != 2) goto L44;
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.j(r5, r7, r6);
    L44:
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.m(r5, r7);
    L26:
        if (r6.getGameMode() != 5) goto L36;
        if (r6.getScreenDire() != 1) goto L32;
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.f(r5, r7);
    L32:
        if (r6.getScreenDire() != 2) goto L44;
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.e(r5, r7);
    L36:
        if (r6.getGameMode() != 7) goto L44;
        if (r6.getScreenDire() != 1) goto L42;
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.b(r5, r7);
    L42:
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.a(r5, r7);
    L46:
        return new com.yy.game.gamemodule.pkgame.gameresult.ui.m(r5, r7);
    }
}
