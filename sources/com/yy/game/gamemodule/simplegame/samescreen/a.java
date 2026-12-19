package com.yy.game.gamemodule.simplegame.samescreen;

import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.core.player.s;
import com.yy.hiyo.game.service.protocol.d;
import com.yy.hiyo.game.service.protocol.e;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.hiyo.game.framework.a {
    public a(m r1, int r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    public void AO(com.yy.hiyo.game.service.callback.m r3) {
        super.AO(r3);
        s r4 = this.a;
        if (r4 == null) goto L6;
        r4.dP(1004, 2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.match.a tO(d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public s uO(com.yy.hiyo.game.service.protocol.c r3) {
        s r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        b r1 = new b(getEnvironment(), r3);
        this.a = r1;
        return r1;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(e r3) {
        com.yy.hiyo.game.framework.b r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        c r1 = new c(getEnvironment(), r3);
        this.c = r1;
        return r1;
    }
}
