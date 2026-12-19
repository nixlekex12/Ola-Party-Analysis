package com.yy.hiyo.gamelist.home.adapter.item.ad;

import com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class AdItemData extends ARowModuleData {
    public com.yy.socialplatformbase.data.a adEntity;

    public AdItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20011;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        if (this.adEntity == null) goto L5;
        return true;
    L5:
        return false;
    }
}
