package com.yy.game.gamemodule.simplegame.single.list.data;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameMiddleBullet {
    public String avatar;
    public int bulletType;
    public String gameId;
    public String gameName;
    public String nickName;
    public int rank;
    public long uid;

    public SingleGameMiddleBullet() {
    }

    public String toString() {
        return "SingleGameMiddleBullet{uid=" + this.uid + ", bulletType=" + this.bulletType + ", gameId='" + this.gameId + "', rank=" + this.rank + ", avatar='" + this.avatar + "', nickName='" + this.nickName + "', gameName='" + this.gameName + "'}";
    }
}
