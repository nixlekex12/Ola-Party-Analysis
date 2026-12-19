package com.yy.hiyo.game.base.protocol;

import androidx.annotation.MainThread;
import com.yy.hiyo.game.base.GameLifeBean;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameLifeCallBack {
    @MainThread
    void onGameLifeChange(String r1, GameLifeBean r2);
}
