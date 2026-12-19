package com.yy.hiyo.gamelist.home.adapter.module.banner;

import com.huawei.hms.android.HwBuildEx;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class BannerModuleItemData extends AModuleData {
    public int height;
    private boolean highQuality;
    public int width;

    public BannerModuleItemData() {
        AModuleData.a r0 = this.contentMargin;
        int r1 = AModuleData.DP_15;
        r0.a = r1;
        r0.c = r1;
        int r2 = a1.f().j();
        AModuleData.a r3 = this.contentMargin;
        this.width = (r2 - r3.a) - r3.c;
        this.height = w0.d(110.0f);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        this.totalRow = 1;
        return 1;
    }

    public boolean getHighQuality() {
        return this.highQuality;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public AModuleData morePageData() {
        return null;
    }

    public void setHighQuality(boolean r4) {
        if (this.highQuality == r4) goto L10;
        this.highQuality = r4;
        int r0 = a1.f().j();
        AModuleData.a r1 = this.contentMargin;
        this.width = (r0 - r1.a) - r1.c;
        if (r4 == false) goto L7;
        float r5 = 160.0f;
    L8:
        this.height = w0.d(r5);
        return;
    L7:
        r5 = 110.0f;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    }
}
