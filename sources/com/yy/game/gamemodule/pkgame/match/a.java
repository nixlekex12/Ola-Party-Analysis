package com.yy.game.gamemodule.pkgame.match;

import com.yy.base.utils.d1;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class a extends g {
    public a(m r1, com.yy.hiyo.game.service.protocol.d r2) {
        super(r1, r2);
    }

    private void yP() {
        if (this.h.getGameMode() != 5) goto L6;
        d1.u("game_match_tips_show" + com.yy.appbase.account.b.n(), true);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public boolean Bq() {
        return !d1.g("game_match_tips_show" + com.yy.appbase.account.b.n(), false);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public com.yy.hiyo.game.framework.match.c Wd(GameInfo r3) {
        return new com.yy.game.module.matchgame.ui.a(this.mContext, this, true);
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g, com.yy.hiyo.game.framework.match.d
    public void Xl() {
        yP();
        super.Xl();
    }

    @Override // com.yy.game.gamemodule.pkgame.match.g
    synchronized void ZO() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (d1.g("game_match_tips_show" + com.yy.appbase.account.b.n(), false) == false) goto L6;
        super.ZO();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }
}
