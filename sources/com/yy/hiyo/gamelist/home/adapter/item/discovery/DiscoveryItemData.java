package com.yy.hiyo.gamelist.home.adapter.item.discovery;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class DiscoveryItemData extends EntItemData {
    public List<com.yy.hiyo.mixmodule.base.discover.b> rotateIconInfos;

    public DiscoveryItemData() {
        this.rotateIconInfos = new ArrayList();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20008;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
