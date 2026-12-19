package com.yy.hiyo.game.base.event;

import com.yy.hiyo.game.base.GameModel;

/* JADX INFO: loaded from: classes8.dex */
public class OnGameMatchEvent {
    GameModel gameModel;

    public OnGameMatchEvent(GameModel r1) {
        this.gameModel = r1;
    }

    public GameModel getGameModel() {
        return this.gameModel;
    }
}
