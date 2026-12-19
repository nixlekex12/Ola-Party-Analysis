package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class GameGoldChangeBean {
    long coinChange;
    long coinCount;

    public GameGoldChangeBean() {
    }

    public long getCoinChange() {
        return this.coinChange;
    }

    public long getCoinCount() {
        return this.coinCount;
    }

    public void setCoinChange(long r1) {
        this.coinChange = r1;
    }

    public void setCoinCount(long r1) {
        this.coinCount = r1;
    }

    public String toString() {
        return "GameGoldChangeBean{coinCount=" + this.coinCount + ", coinChange=" + this.coinChange + '}';
    }
}
