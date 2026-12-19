package com.yy.hiyo.game.framework.bean;

import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.GameResultBean;

/* JADX INFO: loaded from: classes8.dex */
public class c {
    GameModel a;
    GameResultBean b;
    com.yy.hiyo.game.service.bean.j c;

    public c() {
    }

    public GameModel a() {
        if (this.a != null) goto L6;
        this.a = GameModel.newBuilder().build();
    L6:
        return this.a;
    }

    public GameResultBean b() {
        return this.b;
    }

    public com.yy.hiyo.game.service.bean.j c() {
        return this.c;
    }

    public void d(GameModel r1) {
        this.a = r1;
    }

    public void e(GameResultBean r1) {
        this.b = r1;
    }

    public void f(com.yy.hiyo.game.service.bean.j r1) {
        this.c = r1;
    }
}
