package com.yy.hiyo.gamelist.home.adapter.module.videogame;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoGameModuleData extends LinearModuleItemData {
    public VideoGameModuleData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10019;
    }
}
