package com.yy.hiyo.gamelist.home.adapter.item.room;

import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomCategoryPartData extends LinearModuleItemData {
    private int category;

    @Nullable
    private List<RoomCategoryItemData> roomList;
    private int toTab;

    public RoomCategoryPartData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData
    public boolean disableSplit() {
        return true;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomCategoryPartData) == true) goto L8;
        return false;
    L8:
        RoomCategoryPartData r6 = (RoomCategoryPartData) r5;
        if (this.category == r6.category) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.roomList, r6.roomList) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getCategory() {
        return this.category;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String getPrimaryKey() {
        return this.title + '_' + this.category;
    }

    @Nullable
    public final List<RoomCategoryItemData> getRoomList() {
        return this.roomList;
    }

    public final int getToTab() {
        return this.toTab;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return true;
    }

    public int hashCode() {
        int r0 = this.category * 31;
        List<RoomCategoryItemData> r1 = this.roomList;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    public final void setCategory(int r1) {
        this.category = r1;
    }

    public final void setRoomList(@Nullable List<RoomCategoryItemData> r1) {
        this.roomList = r1;
    }

    public final void setToTab(int r1) {
        this.toTab = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "{category: " + this.category + ", title: '" + this.title + "', itemList: " + this.itemList + '}';
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10026;
    }
}
