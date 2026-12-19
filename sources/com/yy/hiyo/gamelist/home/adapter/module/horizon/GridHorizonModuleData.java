package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class GridHorizonModuleData extends AModuleData {
    private int column;
    private int row;

    public GridHorizonModuleData() {
        AModuleData.a r0 = this.contentMargin;
        r0.d = AModuleData.DP_5;
    }

    private final CommonGameCardItemData copy(AGameItemData r3) {
        CommonGameCardItemData r0 = new CommonGameCardItemData();
        r0.squareCover = r3.squareCover;
        r0.rectangleCover = r3.rectangleCover;
        r0.bgColor = r3.bgColor;
        r0.tagUrl = r3.tagUrl;
        r0.title = r3.title;
        r0.gameSvgaUrl = r3.gameSvgaUrl;
        r0.player = r3.player;
        r0.desc = r3.desc;
        r0.dataType = r3.dataType;
        r0.jumpUri = r3.jumpUri;
        r0.tag = r3.tag;
        r0.keyNoteDesc = r3.keyNoteDesc;
        r0.setFlagIcon(r3.getFlagIcon());
        r0.iconAbId = r3.iconAbId;
        r0.moduleData = r3.moduleData;
        r0.contentId = r3.contentId;
        r0.moduleRow = r3.moduleRow;
        r0.moduleColumn = r3.moduleColumn;
        r0.itemId = r3.itemId;
        r0.isGold = r3.isGold;
        r0.setUiType(2);
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return this.row;
    }

    public final int getColumn() {
        return this.column;
    }

    public final int getRow() {
        return this.row;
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
        Iterator<AItemData> r1 = this.itemList.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        AItemData r2 = r1.next();
        if ((r2 instanceof AGameItemData) == false) goto L8;
        List<AItemData> r3 = r0.itemList;
        CommonGameCardItemData r4 = copy((AGameItemData) r2);
        r4.moduleData = r0;
        r3.add(r4);
        goto L8
    L12:
        Iterator<AItemData> r5 = this.moreList.iterator();
    L14:
        if (r5.hasNext() == false) goto L18;
        AItemData r6 = r5.next();
        if ((r6 instanceof AGameItemData) == false) goto L14;
        List<AItemData> r7 = r0.itemList;
        CommonGameCardItemData r8 = copy((AGameItemData) r6);
        r8.moduleData = r0;
        r7.add(r8);
        goto L14
    L18:
        r0.pageLevel = 2;
        r0.moduleId = this.moduleId;
        r0.moduleToken = this.moduleToken;
        r0.startRow = 0;
        if (r.f(this.tagIds) == true) goto L21;
        List<String> r9 = r0.tagIds;
        List<String> r10 = this.tagIds;
        Intrinsics.checkNotNullExpressionValue(r10, "tagIds");
        r9.addAll(r10);
    L21:
        return r0;
    }

    public final void setColumn(int r1) {
        this.column = r1;
    }

    public final void setRow(int r1) {
        this.row = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10008;
    }
}
