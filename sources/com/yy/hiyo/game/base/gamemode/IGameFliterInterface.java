package com.yy.hiyo.game.base.gamemode;

import com.yy.hiyo.game.base.FilterRunnable;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameFliterInterface {
    boolean filter(FilterRunnable r1);

    int getFilterPriority();
}
