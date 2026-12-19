package com.yy.hiyo.gamelist.home.adapter.module.mix;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowModuleData extends AModuleData {
    private int row;

    public FlowModuleData() {
        this.row = 1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return this.row;
    }

    public final int getRow() {
        return this.row;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }

    public final void setRow(int r1) {
        this.row = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10005;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public boolean visible() {
        List<AItemData> r0 = this.itemList;
        Intrinsics.checkNotNullExpressionValue(r0, "itemList");
        if ((!r0.isEmpty()) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.showModule == false) goto L7;
        return true;
    }
}
