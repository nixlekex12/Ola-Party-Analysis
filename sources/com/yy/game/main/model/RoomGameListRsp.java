package com.yy.game.main.model;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class RoomGameListRsp {

    @SerializedName("isradio")
    public Boolean isradio;

    @SerializedName("list")
    public List<n> list;

    @SerializedName("popuplist")
    public List<n> popupList;

    @SerializedName("roomCatGames")
    public List<m> roomCatGames;

    @SerializedName("version")
    public String version;

    public RoomGameListRsp() {
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("RoomGameListRsp{version='");
        r0.append(this.version);
        r0.append('\'');
        r0.append("list.size='");
        r0.append(r.t(this.list));
        r0.append('\'');
        r0.append("popupList.size='");
        r0.append(r.t(this.popupList));
        r0.append('\'');
        r0.append("isradio='");
        Boolean r2 = this.isradio;
        if (r2 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        r0.append(r3);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L5:
        if (r2.booleanValue() == false) goto L7;
        r3 = true;
        goto L8
    }
}
