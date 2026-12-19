package com.yy.hiyo.gamelist.home.adapter.item.space;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
public class SpaceItemData extends AItemData {
    public int height;
    public int width;

    public SpaceItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 29999;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
