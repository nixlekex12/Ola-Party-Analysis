package com.yy.hiyo.gamelist.home.adapter.item.room;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomCategoryItemData extends RoomItemData {
    private int allSeatNum;
    private int onSeatNum;
    private int ownerSex;
    private int viewType;

    public RoomCategoryItemData() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(RoomCategoryItemData.class, r2) == true) goto L13;
        return false;
    L13:
        if (super.equals(r5) == true) goto L15;
        return false;
    L15:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.room.RoomCategoryItemData");
        RoomCategoryItemData r6 = (RoomCategoryItemData) r5;
        if (this.viewType == r6.viewType) goto L19;
        return false;
    L19:
        if (this.ownerSex == r6.ownerSex) goto L22;
        return false;
    L22:
        if (this.onSeatNum == r6.onSeatNum) goto L25;
        return false;
    L25:
        if (this.allSeatNum == r6.allSeatNum) goto L27;
        return false;
    L27:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final int getAllSeatNum() {
        return this.allSeatNum;
    }

    public final int getOnSeatNum() {
        return this.onSeatNum;
    }

    public final int getOwnerSex() {
        return this.ownerSex;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String getPrimaryKey() {
        String r0 = this.roomId;
        Intrinsics.checkNotNullExpressionValue(r0, "roomId");
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public int getRoomEntry() {
        return 162;
    }

    public final int getViewType() {
        return this.viewType;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public int hashCode() {
        return (((((((super.hashCode() * 31) + this.viewType) * 31) + this.ownerSex) * 31) + this.onSeatNum) * 31) + this.allSeatNum;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public boolean isBackToList() {
        return false;
    }

    public final void setAllSeatNum(int r1) {
        this.allSeatNum = r1;
    }

    public final void setOnSeatNum(int r1) {
        this.onSeatNum = r1;
    }

    public final void setOwnerSex(int r1) {
        this.ownerSex = r1;
    }

    public final void setViewType(int r1) {
        this.viewType = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "{roomId: '" + this.roomId + "', viewType: " + this.viewType + ", onSeatNum: " + this.onSeatNum + ", allSeatNum: " + this.allSeatNum + '}';
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return this.viewType;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
