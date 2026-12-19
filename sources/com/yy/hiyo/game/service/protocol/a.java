package com.yy.hiyo.game.service.protocol;

import androidx.annotation.Nullable;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes8.dex */
public class a implements c {
    public a() {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onEngineInitFinish(j r1) {
        b.a(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameExited(j r1, int r2) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameReady(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewAttach(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewDetach(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewHide(j r1) {
        b.b(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onGameViewInit(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onGameViewShow(j r1) {
        b.c(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public /* synthetic */ void onJoinGame(j r1) {
        b.d(this, r1);
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onLoadGameFinish(j r1, int r2, @Nullable DefaultWindow r3) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameFinish(j r1, int r2) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPlayGameStart(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreGameExit(j r1) {
    }

    @Override // com.yy.hiyo.game.service.protocol.c
    public void onPreloadGame(j r1) {
    }
}
