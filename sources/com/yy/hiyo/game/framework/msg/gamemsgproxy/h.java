package com.yy.hiyo.game.framework.msg.gamemsgproxy;

import com.yy.framework.core.k;
import com.yy.framework.core.m;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class h extends k {
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice.a a;
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.gamedataservice.a b;
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a c;
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a d;

    h(m r2, b r3) {
        super(r2);
        this.a = new com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice.a(r2, r3);
        this.b = new com.yy.hiyo.game.framework.msg.gamemsgproxy.gamedataservice.a(r2, r3);
        this.c = new com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a(r2, r3);
        this.d = new com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a(r2, r3);
        this.b.xO();
    }

    public com.yy.hiyo.game.framework.msg.gamemsgproxy.gamebaseservice.a tO() {
        return this.a;
    }

    public com.yy.hiyo.game.framework.msg.gamemsgproxy.gamedataservice.a uO() {
        return this.b;
    }

    public com.yy.hiyo.game.framework.msg.gamemsgproxy.gameinfoservice.a vO() {
        return this.c;
    }

    public com.yy.hiyo.game.framework.msg.gamemsgproxy.gameutilservice.a wO() {
        return this.d;
    }
}
