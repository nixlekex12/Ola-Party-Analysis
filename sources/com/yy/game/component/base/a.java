package com.yy.game.component.base;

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
    public com.yy.hiyo.game.framework.match.a tO(d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public s uO(com.yy.hiyo.game.service.protocol.c r3) {
        if (this.a != null) goto L6;
        this.a = new c(getEnvironment(), r3);
    L6:
        return this.a;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(e r1) {
        return null;
    }
}
