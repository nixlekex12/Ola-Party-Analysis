package com.yy.game.gamemodule.teamgame.teammatch.module;

import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.service.bean.l;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends k {
    public com.yy.game.gamemodule.teamgame.teammatch.services.k a;
    public com.yy.game.gamemodule.teamgame.teammatch.interfaces.c b;

    public a(m r1, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r2) {
        super(r1);
        this.b = r2;
    }

    public com.yy.game.gamemodule.teamgame.teammatch.services.k tO() {
        return this.a;
    }

    public abstract void uO(l r1);

    public abstract void vO();
}
