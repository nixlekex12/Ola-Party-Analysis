package com.yy.hiyo.gamelist.home.adapter.item.coingradegame;

import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinGradeItemData extends AGameItemData {

    @Nullable
    private CoinGradeInfo coinGradeInfo;

    public CoinGradeItemData() {
    }

    @Nullable
    public final CoinGradeInfo getCoinGradeInfo() {
        return this.coinGradeInfo;
    }

    public final void setCoinGradeInfo(@Nullable CoinGradeInfo r1) {
        this.coinGradeInfo = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20062;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
