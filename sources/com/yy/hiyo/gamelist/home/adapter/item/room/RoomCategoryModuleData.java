package com.yy.hiyo.gamelist.home.adapter.item.room;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomCategoryModuleData extends LinearModuleItemData {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private List<Integer> categoryList;

    @NotNull
    private Map<Integer, RoomCategoryPartData> categoryMap;
    private int maxCount;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public RoomCategoryModuleData() {
        this.contentMargin.a();
        this.categoryMap = j0.h();
        this.categoryList = kotlin.collections.r.m();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData
    public boolean disableSplit() {
        return true;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomCategoryModuleData) == true) goto L8;
        return false;
    L8:
        RoomCategoryModuleData r6 = (RoomCategoryModuleData) r5;
        if (Intrinsics.c(this.categoryList, r6.categoryList) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.categoryMap, r6.categoryMap) == true) goto L15;
        return false;
    L15:
        if (this.maxCount == r6.maxCount) goto L17;
        return false;
    L17:
        return true;
    }

    public final void finishCategoryList() {
        List<AItemData> r0 = new ArrayList();
        Iterator<Integer> r1 = this.categoryList.iterator();
    L4:
        if (r1.hasNext() == false) goto L19;
        int r2 = r1.next().intValue();
        RoomCategoryPartData r3 = this.categoryMap.get(Integer.valueOf(r2));
        StringBuilder r4 = new StringBuilder();
        r4.append("finishCategoryList category: ");
        r4.append(r2);
        r4.append(", list: ");
        if (r3 == null) goto L10;
        List<RoomCategoryItemData> r5 = r3.getRoomList();
        if (r5 == null) goto L10;
        Integer r6 = Integer.valueOf(r5.size());
    L11:
        r4.append(r6);
        String r7 = r4.toString();
        int r8 = 0;
        com.yy.base.logger.m.b("RoomCategoryModuleParser", r7, new Object[0]);
        if (r3 == null) goto L4;
        List<RoomCategoryItemData> r9 = r3.getRoomList();
        if (r9 == null) goto L17;
        r8 = r9.size();
    L17:
        if (r8 < 3) goto L4;
        r0.add(r3);
        r3.replaceItemList(r3.getRoomList());
    L10:
        r6 = null;
        goto L11
    L19:
        replaceItemList(r0);
        notifyItemDataChange();
        notifyDataSetChange();
    }

    @NotNull
    public final List<Integer> getCategoryList() {
        return this.categoryList;
    }

    @NotNull
    public final Map<Integer, RoomCategoryPartData> getCategoryMap() {
        return this.categoryMap;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hadTab() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return false;
    }

    public int hashCode() {
        return (((this.categoryMap.hashCode() * 31) + this.categoryList.hashCode()) * 31) + this.maxCount;
    }

    public final void setCategoryList(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.categoryList = r2;
    }

    public final void setCategoryMap(@NotNull Map<Integer, RoomCategoryPartData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.categoryMap = r2;
    }

    public final void setMaxCount(int r1) {
        this.maxCount = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "{maxCount: " + this.maxCount + ", itemList: " + this.itemList + '}';
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10025;
    }
}
