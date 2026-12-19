package com.yy.hiyo.game.service.protocol;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    @MainThread
    void onEngineInitFinish(j r1);

    @MainThread
    void onGameExited(j r1, int r2);

    @MainThread
    void onGameReady(j r1);

    @MainThread
    void onGameViewAttach(j r1);

    @MainThread
    void onGameViewDetach(j r1);

    @MainThread
    void onGameViewHide(j r1);

    @MainThread
    void onGameViewInit(j r1);

    @MainThread
    void onGameViewShow(j r1);

    void onJoinGame(j r1);

    @MainThread
    void onLoadGameFinish(j r1, int r2, @Nullable DefaultWindow r3);

    @MainThread
    void onPlayGameFinish(j r1, int r2);

    @MainThread
    void onPlayGameStart(j r1);

    @MainThread
    void onPreGameExit(j r1);

    @MainThread
    void onPreloadGame(j r1);
}
