package com.yy.game.gamemodule.webgame;

import com.yy.hiyo.game.framework.core.player.s;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.hiyo.game.framework.a {
    public d(com.yy.framework.core.m r1, int r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.match.a tO(com.yy.hiyo.game.service.protocol.d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public s uO(com.yy.hiyo.game.service.protocol.c r3) {
        if (this.a != null) goto L6;
        this.a = new WebGamePlayer(getEnvironment(), r3);
    L6:
        return this.a;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(com.yy.hiyo.game.service.protocol.e r1) {
        return null;
    }
}
