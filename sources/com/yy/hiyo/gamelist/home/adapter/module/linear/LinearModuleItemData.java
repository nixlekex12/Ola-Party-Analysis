package com.yy.hiyo.gamelist.home.adapter.module.linear;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class LinearModuleItemData extends AModuleData {
    public int contentFixedHeight;
    public boolean hasInnerDivider;
    public boolean isContentFixedHeight;
    public RecyclerView.l itemDecoration;
    public int marginRight;
    public int orientation;
    public int prefetchItemCount;
    public int row;
    public int viewType;

    public LinearModuleItemData() {
        this.contentFixedHeight = -1;
        this.prefetchItemCount = 3;
        this.viewType = 10002;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        if (this.orientation != 0) goto L5;
        int r0 = 1;
    L6:
        this.totalRow = r0;
        return r0;
    L5:
        r0 = this.itemList.size();
        goto L6
    }

    public boolean disableSplit() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public AModuleData morePageData() {
        if (hasMore() == true) goto L6;
        return null;
    L6:
        LinearModuleItemData r0 = new LinearModuleItemData();
        r0.tabId = this.tabId;
        r0.jumpUri = this.jumpUri;
        r0.title = this.title;
        r0.orientation = this.orientation;
        r0.itemList.addAll(this.moreList);
        Iterator<AItemData> r1 = r0.itemList.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        AItemData r2 = r1.next();
        if ((r2 instanceof AItemData) == false) goto L8;
        r2.moduleData = r0;
        goto L8
    L12:
        r0.pageLevel = 2;
        r0.moduleId = this.moduleId;
        r0.moduleToken = this.moduleToken;
        r0.startRow = 0;
        r0.totalRow = this.moreList.size();
        r0.itemSize = r0.itemList.size();
        if (r.f(this.tagIds) == true) goto L15;
        r0.tagIds.addAll(this.tagIds);
    L15:
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return this.viewType;
    }
}
