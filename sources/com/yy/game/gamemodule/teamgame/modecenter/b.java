package com.yy.game.gamemodule.teamgame.modecenter;

import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;

/* JADX INFO: loaded from: classes5.dex */
public class b extends com.yy.hiyo.game.service.bean.a {
    private GameInfo a;

    public b(GameContextDef$JoinFrom r1) {
        super(r1);
    }

    public GameInfo getGameInfo() {
        return this.a;
    }

    public void setGameInfo(GameInfo r1) {
        this.a = r1;
    }
}
