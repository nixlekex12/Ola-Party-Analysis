package com.yy.hiyo.gamelist.home.adapter.module.grid;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class GridModuleItemData extends AModuleData {

    @JvmField
    public int column;

    @JvmField
    public boolean hasBottomMore;

    @JvmField
    public boolean isGridEnd;

    @JvmField
    public int row;

    @JvmField
    public int viewType;

    public GridModuleItemData() {
        this.viewType = 10001;
        this.isGridEnd = true;
        AModuleData.a r0 = this.contentMargin;
        r0.a = CommonExtensionsKt.d(10).intValue();
        AModuleData.a r1 = this.contentMargin;
        r1.c = CommonExtensionsKt.d(10).intValue();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        if (this.column <= 0) goto L5;
        int r0 = (int) Math.ceil(((double) (this.itemList.size() * 1.0f)) / ((double) this.column));
    L6:
        this.totalRow = r0;
        return r0;
    L5:
        r0 = 1;
        goto L6
    }

    public boolean disableSplit() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        if (hasMore() == true) goto L6;
        return null;
    L6:
        GridModuleItemData r0 = new GridModuleItemData();
        r0.tabId = this.tabId;
        r0.jumpUri = this.jumpUri;
        r0.title = this.title;
        r0.column = 3;
        List<AItemData> r1 = r0.itemList;
        List<AItemData> r2 = this.moreList;
        Intrinsics.checkNotNullExpressionValue(r2, "moreList");
        r1.addAll(r2);
        Iterator<AItemData> r3 = r0.itemList.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        AItemData r4 = r3.next();
        if (r4 == null) goto L8;
        r4.moduleData = r0;
        goto L8
    L12:
        r0.pageLevel = 2;
        r0.moduleId = this.moduleId;
        r0.moduleToken = this.moduleToken;
        r0.startRow = 0;
        if (r.f(this.tagIds) == true) goto L15;
        List<String> r5 = r0.tagIds;
        List<String> r6 = this.tagIds;
        Intrinsics.checkNotNullExpressionValue(r6, "tagIds");
        r5.addAll(r6);
    L15:
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return this.viewType;
    }
}
