package com.yy.game.gamemodule.simplegame.single;

import android.os.Message;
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
    public void AO(com.yy.hiyo.game.service.callback.m r2) {
        super.AO(r2);
        s r3 = this.a;
        if (r3 == null) goto L6;
        r3.cP(7);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r1) {
        super.handleMessage(r1);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r1) {
        return super.handleMessageSync(r1);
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
