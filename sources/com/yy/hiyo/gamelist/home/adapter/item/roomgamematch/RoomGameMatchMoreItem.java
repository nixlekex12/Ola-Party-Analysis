package com.yy.hiyo.gamelist.home.adapter.item.roomgamematch;

import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemSpan;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomGameMatchMoreItem extends GridItemData {
    public RoomGameMatchMoreItem() {
        super(GridItemSpan.OVERSPREAD);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20042;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
