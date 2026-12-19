package com.yy.game.gamemodule.simplegame.indie;

import android.os.Message;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.core.player.s;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.hiyo.game.framework.a {
    public d(m r1, int r2) {
        super(r1, r2);
        registerMessage(com.yy.hiyo.game.framework.msg.a.i);
    }

    @Override // com.yy.hiyo.game.framework.a
    public void AO(com.yy.hiyo.game.service.callback.m r3) {
        super.AO(r3);
        s r4 = this.a;
        if (r4 == null) goto L6;
        r4.dP(1004, 2);
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r1) {
        return super.handleMessageSync(r1);
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.match.a tO(com.yy.hiyo.game.service.protocol.d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public s uO(com.yy.hiyo.game.service.protocol.c r3) {
        s r4 = this.a;
        if (r4 == null) goto L5;
        return r4;
    L5:
        e r5 = new e(getEnvironment(), this.f);
        this.a = r5;
        return r5;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(com.yy.hiyo.game.service.protocol.e r1) {
        return null;
    }
}
