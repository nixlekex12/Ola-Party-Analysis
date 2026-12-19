package com.yy.game.gamemodule.simplegame.single.list.data;

import com.yy.base.utils.DontProguardClass;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameShortcutInfo implements Serializable {
    public String gameId;
    public String gameName;

    public SingleGameShortcutInfo(String r1, String r2) {
        this.gameId = r1;
        this.gameName = r2;
    }

    public String toString() {
        return "SingleGameShortcutInfo{gameId='" + this.gameId + "', gameName='" + this.gameName + "'}";
    }
}
