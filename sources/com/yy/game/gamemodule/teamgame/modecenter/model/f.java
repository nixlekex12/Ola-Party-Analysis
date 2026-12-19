package com.yy.game.gamemodule.teamgame.modecenter.model;

import com.yy.hiyo.game.base.gamemode.GameModeInfo;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends a {
    private GameModeInfo a;
    private int b;
    private boolean c;

    public f(GameModeInfo r1) {
        this.a = r1;
        this.b = r1.getStatus();
    }

    public GameModeInfo b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public boolean d() {
        return this.c;
    }

    public void e(int r1) {
        this.b = r1;
    }

    public void f(boolean r1) {
        this.c = r1;
    }
}
