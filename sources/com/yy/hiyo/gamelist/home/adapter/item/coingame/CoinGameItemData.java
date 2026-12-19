package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinGameItemData extends AGameItemData {

    @Nullable
    private List<String> friends;

    public CoinGameItemData() {
    }

    @Nullable
    public final List<String> getFriends() {
        return this.friends;
    }

    public final void setFriends(@Nullable List<String> r1) {
        this.friends = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
