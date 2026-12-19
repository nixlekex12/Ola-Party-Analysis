package com.yy.hiyo.gamelist.home.adapter.item.favourite;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FavoriteModuleData extends LinearModuleItemData {

    @Nullable
    private FavouriteDataCenter dataCenter;

    public FavoriteModuleData() {
        this.viewType = 10010;
        this.clearMarginOnGone = true;
    }

    @Nullable
    public final FavouriteDataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final void setDataCenter(@Nullable FavouriteDataCenter r1) {
        this.dataCenter = r1;
    }
}
