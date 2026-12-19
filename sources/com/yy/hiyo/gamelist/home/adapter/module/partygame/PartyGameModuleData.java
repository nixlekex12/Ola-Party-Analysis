package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PartyGameModuleData extends LinearModuleItemData {

    @Nullable
    private String gid;

    public PartyGameModuleData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    @Nullable
    public final String getGid() {
        return this.gid;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return false;
    }

    public final void setGid(@Nullable String r1) {
        this.gid = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10020;
    }
}
