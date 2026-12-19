package com.yy.hiyo.game.base.bean;

import com.yy.hiyo.game.base.protocol.IGameLifecycle;

/* JADX INFO: loaded from: classes8.dex */
public class GameRunningDataContainer implements IGameLifecycle {
    private String curGameLang;

    public GameRunningDataContainer() {
    }

    public String getCurGameLang() {
        return this.curGameLang;
    }

    public void reset() {
        this.curGameLang = null;
    }

    public void setCurGameLang(String r1) {
        this.curGameLang = r1;
    }
}
