package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsDiscoverPeopleModuleData extends LinearModuleItemData {
    public BbsDiscoverPeopleModuleData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    protected boolean interceptEvent(@Nullable com.yy.appbase.common.event.a r3) {
        if ((r3 instanceof c) == false) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return true;
    L9:
        return super.interceptEvent(r3);
    L5:
        r0 = r3 instanceof d;
        goto L6
    }

    public final boolean isInserted() {
        if (this.tabId == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10018;
    }
}
