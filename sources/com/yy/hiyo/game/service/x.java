package com.yy.hiyo.game.service;

import com.yy.hiyo.game.base.bean.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface x {
    void RM(int r1, int r2);

    @Nullable
    com.yy.hiyo.game.service.callback.t getRoomGameBridge();

    @NotNull
    GameInfo l();
}
