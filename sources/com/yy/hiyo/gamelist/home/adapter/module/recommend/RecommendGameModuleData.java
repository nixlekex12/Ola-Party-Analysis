package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import common.Page;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RecommendGameModuleData extends GridModuleItemData {

    @NotNull
    private Page page;
    private boolean useAlgorithm;

    public RecommendGameModuleData() {
        this.page = new Page(0L, 0L, 20L, 0L);
    }

    @NotNull
    public final Page getPage() {
        return this.page;
    }

    public final boolean getUseAlgorithm() {
        return this.useAlgorithm;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return true;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @NotNull
    public AModuleData morePageData() {
        RecommendGameModuleData r0 = new RecommendGameModuleData();
        r0.setPage(this.page);
        r0.tabId = this.tabId;
        r0.jumpUri = this.jumpUri;
        r0.title = this.title;
        r0.column = 3;
        List<AItemData> r1 = r0.itemList;
        List<AItemData> r2 = this.moreList;
        Intrinsics.checkNotNullExpressionValue(r2, "moreList");
        r1.addAll(r2);
        Iterator<AItemData> r3 = r0.itemList.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        AItemData r4 = r3.next();
        if (r4 == null) goto L4;
        r4.moduleData = r0;
        goto L4
    L8:
        r0.pageLevel = 2;
        r0.moduleId = this.moduleId;
        r0.moduleToken = this.moduleToken;
        r0.startRow = 0;
        if (r.f(this.tagIds) == true) goto L11;
        List<String> r5 = r0.tagIds;
        List<String> r6 = this.tagIds;
        Intrinsics.checkNotNullExpressionValue(r6, "tagIds");
        r5.addAll(r6);
    L11:
        r0.viewType = viewType();
        List<AItemData> r7 = r0.itemList;
        List<AItemData> r8 = this.itemList;
        Intrinsics.checkNotNullExpressionValue(r8, "itemList");
        r7.addAll(0, r8);
        return r0;
    }

    public final void setPage(@NotNull Page r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        m.l("FTHomePage.Data.RecommendGameModuleData", "set page from " + this.page + " to " + r4, new Object[0]);
        this.page = r4;
    }

    public final void setUseAlgorithm(boolean r1) {
        this.useAlgorithm = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10030;
    }
}
