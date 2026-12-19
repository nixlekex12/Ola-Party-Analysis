package com.yy.hiyo.game.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class SameScreenGameListRsp {

    @SerializedName("list")
    public List<SameScreenDataItem> list;

    @SerializedName("version")
    public String version;

    public SameScreenGameListRsp() {
    }

    public String toString() {
        return "SameScreenGameListRsp{version='" + this.version + "'list.size='" + r.t(this.list) + "'}";
    }
}
