package com.yy.hiyo.gamelist.home.adapter.item.rank;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class RankItemData extends AGameItemData {
    private final boolean isHorizonGrid;
    private final int rank;
    private final int rankChange;

    public RankItemData(int r1, int r2, boolean r3) {
        this.rank = r1;
        this.rankChange = r2;
        this.isHorizonGrid = r3;
        setViewType(20036);
    }

    public /* synthetic */ RankItemData(int r1, int r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = true;
    L8:
        this(r1, r2, r3);
    }

    public final int getRank() {
        return this.rank;
    }

    public final int getRankChange() {
        return this.rankChange;
    }

    public final boolean isHorizonGrid() {
        return this.isHorizonGrid;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
