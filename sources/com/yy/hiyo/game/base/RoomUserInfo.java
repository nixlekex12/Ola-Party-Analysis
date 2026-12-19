package com.yy.hiyo.game.base;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class RoomUserInfo {
    boolean canControlGame;
    boolean isOwner;
    long uid;

    public RoomUserInfo() {
    }

    public void setCanControlGame(boolean r1) {
        this.canControlGame = r1;
    }

    public void setOwner(boolean r1) {
        this.isOwner = r1;
    }

    public void setUid(long r1) {
        this.uid = r1;
    }
}
