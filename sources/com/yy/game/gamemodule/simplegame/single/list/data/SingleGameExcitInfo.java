package com.yy.game.gamemodule.simplegame.single.list.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameExcitInfo {

    @SerializedName("actReward")
    public String actReward;

    @SerializedName("overFriends")
    public List<Long> overFriends;

    @SerializedName("overPeoples")
    public int overPeoples;

    @SerializedName("ranks")
    public int ranks;

    @SerializedName("isToRank")
    public boolean toRank;

    public SingleGameExcitInfo() {
    }

    public String toString() {
        return "SingleGameExcitInfo{overFriends=" + this.overFriends + ", overPeoples=" + this.overPeoples + ", ranks=" + this.ranks + ", toRank=" + this.toRank + ", actReward='" + this.actReward + "'}";
    }
}
