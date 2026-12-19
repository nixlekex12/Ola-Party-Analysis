package com.yy.hiyo.gamelist.home.adapter.item.room;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class RoomPartyItemData extends AItemData {
    public String bgColor;
    public String bgUrl;
    public int cCount;
    public String cId;
    public String cName;
    public int chanTagId;
    public long entType;
    public List<String> femaleList;
    public String jumpUrl;
    public List<String> maleList;
    public long owner;
    public int pCount;
    public long tId;
    public String tName;
    public String url;
    public boolean useNewStyle;

    public RoomPartyItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public String toString() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        String r0 = this.cId;
        if (r0 != null) goto L11;
        return "";
    L11:
        return r0;
    L5:
        return "RoomPartyItemData{chanTagId=" + this.chanTagId + ", cId='" + this.cId + "', cName='" + this.cName + "', owner=" + this.owner + ", pCount=" + this.pCount + ", url='" + this.url + "', entType=" + this.entType + ", bgColor='" + this.bgColor + "', bgUrl='" + this.bgUrl + "', tId=" + this.tId + ", jumpUrl='" + this.jumpUrl + "', tName='" + this.tName + "', useNewStyle=" + this.useNewStyle + '}';
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        if (this.useNewStyle == false) goto L5;
        return 20043;
    L5:
        return 20040;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        return false;
    }
}
