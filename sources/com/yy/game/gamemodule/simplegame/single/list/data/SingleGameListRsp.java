package com.yy.game.gamemodule.simplegame.single.list.data;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.bean.SingleGameListItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameListRsp {

    @SerializedName("list")
    public List<SingleGameListItem> list;

    @SerializedName("version")
    public String version;

    public SingleGameListRsp() {
    }

    public String toString() {
        return "SingleGameListRsp{version='" + this.version + "'list.size='" + r.t(this.list) + "'}";
    }
}
