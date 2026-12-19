package com.yy.hiyo.gamelist.home.adapter.module.rubygame;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;

/* JADX INFO: loaded from: classes8.dex */
public final class RubyGameModuleData extends LinearModuleItemData {
    private int listBgHeight;

    public RubyGameModuleData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    public final int getListBgHeight() {
        return this.listBgHeight;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return false;
    }

    public final void setListBgHeight(int r1) {
        this.listBgHeight = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10017;
    }
}
