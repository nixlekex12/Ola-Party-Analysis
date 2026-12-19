package com.yy.game.gamemodule.simplegame.single.list.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class SingleGameReliveInfo implements Serializable {

    @SerializedName("gameid")
    public String mGameId;
    public int mRemainCount;
    public long mTime;

    public SingleGameReliveInfo() {
    }
}
