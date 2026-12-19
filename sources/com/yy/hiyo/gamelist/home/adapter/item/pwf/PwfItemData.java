package com.yy.hiyo.gamelist.home.adapter.item.pwf;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class PwfItemData extends EntItemData {
    public String headIconUrl;
    List<UserInfoKS> newFriends;
    String nickname;
    public List<com.yy.hiyo.mixmodule.base.discover.b> rotateIconInfos;
    int sex;
    int type;

    public PwfItemData() {
        this.rotateIconInfos = new ArrayList();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20009;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
