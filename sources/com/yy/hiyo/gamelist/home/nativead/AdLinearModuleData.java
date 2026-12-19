package com.yy.hiyo.gamelist.home.nativead;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;

/* JADX INFO: loaded from: classes8.dex */
public final class AdLinearModuleData extends LinearModuleItemData {
    private boolean hasAdData;

    public AdLinearModuleData(boolean r1) {
        this.hasAdData = r1;
    }

    public final boolean getHasAdData() {
        return this.hasAdData;
    }

    public final void setHasAdData(boolean r1) {
        this.hasAdData = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        if (this.hasAdData == true) goto L5;
    L7:
        return false;
    L5:
        if (super.visible() == false) goto L7;
        return true;
    }
}
