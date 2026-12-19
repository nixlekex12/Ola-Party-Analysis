package com.yy.hiyo.gamelist.home.adapter.module.minirank;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MiniRankModuleData extends AModuleData {
    public MiniRankModuleData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10024;
    }
}
