package com.yy.hiyo.gamelist.home.adapter.item.nosupport;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
public class NoSupportItemData extends AItemData {
    public NoSupportItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 30000;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
