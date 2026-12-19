package com.yy.hiyo.gamelist.home.adapter.item.roomgamematch;

import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemData;
import com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomGameMatchItem extends GridItemData {
    private int adapterPos;
    private boolean isExpose;

    @NotNull
    private final com.yy.hiyo.gamelist.home.roogamematch.bean.c roomGamePlayerItem;

    public RoomGameMatchItem(@NotNull com.yy.hiyo.gamelist.home.roogamematch.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "roomGamePlayerItem");
        super(GridItemSpan.NORMAL);
        this.roomGamePlayerItem = r2;
    }

    public final int getAdapterPos() {
        return this.adapterPos;
    }

    @NotNull
    public final com.yy.hiyo.gamelist.home.roogamematch.bean.c getRoomGamePlayerItem() {
        return this.roomGamePlayerItem;
    }

    public final boolean isExpose() {
        return this.isExpose;
    }

    public final void setAdapterPos(int r1) {
        this.adapterPos = r1;
    }

    public final void setExpose(boolean r1) {
        this.isExpose = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20041;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.horizon.GridItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
