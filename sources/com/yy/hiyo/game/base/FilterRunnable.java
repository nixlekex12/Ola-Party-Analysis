package com.yy.hiyo.game.base;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class FilterRunnable implements Runnable {
    public final a gameContext;
    public final GameInfo gameInfo;

    public FilterRunnable(GameInfo r1, a r2) {
        this.gameInfo = r1;
        this.gameContext = r2;
    }
}
