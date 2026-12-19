package com.yy.hiyo.gamelist.home.adapter.module;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ARowModuleData extends AItemData {
    public String moduleId;
    public int startRow;
    protected int totalRow;

    public ARowModuleData() {
        this.startRow = 1;
        this.totalRow = -1;
    }

    public abstract int calTotalRow();

    public int getTotalRow() {
        int r0 = this.totalRow;
        if (r0 != (-1)) goto L6;
        r0 = calTotalRow();
    L6:
        return Math.max(1, r0);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
