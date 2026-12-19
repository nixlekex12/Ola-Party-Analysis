package com.yy.hiyo.game.framework.msg.controller;

import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends k {
    com.yy.hiyo.game.service.c a;
    private IGameCallAppHandler[] b;

    public b(m r1, com.yy.hiyo.game.service.c r2, IGameCallAppHandler[] r3) {
        super(r1);
        this.a = r2;
        this.b = r3;
    }

    public final void init() {
        wO();
        xO();
    }

    public void tO() {
    }

    public com.yy.hiyo.game.service.c uO() {
        return this.a;
    }

    public IGameCallAppHandler[] vO() {
        return this.b;
    }

    protected abstract void wO();

    public void xO() {
    }
}
