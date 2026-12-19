package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinSingleItemData extends AGameItemData {
    private final boolean isHorizonScroll;

    public CoinSingleItemData() {
        this(false, 1, null);
    }

    public CoinSingleItemData(boolean r1) {
        this.isHorizonScroll = r1;
        setViewType(20037);
    }

    public /* synthetic */ CoinSingleItemData(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public final boolean isHorizonScroll() {
        return this.isHorizonScroll;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
