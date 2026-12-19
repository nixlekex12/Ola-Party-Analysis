package com.yy.hiyo.gamelist.home.adapter.module.coin;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class CoinBannerItemData extends BannerItemData {
    public CoinBannerItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20026;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
