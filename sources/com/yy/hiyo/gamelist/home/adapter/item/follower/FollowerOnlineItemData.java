package com.yy.hiyo.gamelist.home.adapter.item.follower;

import com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FollowerOnlineItemData extends RoomItemData {

    @NotNull
    private String followerAvatar;

    @NotNull
    private String followerNick;
    private long followerUid;
    private boolean isFriend;
    private boolean onSeat;
    private int viewType;

    public FollowerOnlineItemData() {
        this.followerNick = "";
        this.followerAvatar = "";
        this.viewType = 20053;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(FollowerOnlineItemData.class, r2) == true) goto L13;
        return false;
    L13:
        if (super.equals(r8) == true) goto L15;
        return false;
    L15:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.follower.FollowerOnlineItemData");
        FollowerOnlineItemData r9 = (FollowerOnlineItemData) r8;
        if (this.followerUid == r9.followerUid) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.followerNick, r9.followerNick) == true) goto L22;
        return false;
    L22:
        if (Intrinsics.c(this.followerAvatar, r9.followerAvatar) == true) goto L25;
        return false;
    L25:
        if (this.onSeat == r9.onSeat) goto L28;
        return false;
    L28:
        if (this.isFriend == r9.isFriend) goto L31;
        return false;
    L31:
        if (this.viewType == r9.viewType) goto L33;
        return false;
    L33:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @NotNull
    public final String getFollowerAvatar() {
        return this.followerAvatar;
    }

    @NotNull
    public final String getFollowerNick() {
        return this.followerNick;
    }

    public final long getFollowerUid() {
        return this.followerUid;
    }

    public final boolean getOnSeat() {
        return this.onSeat;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String getPrimaryKey() {
        return String.valueOf(this.followerUid);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public int getRoomEntry() {
        return 159;
    }

    public final int getViewType() {
        return this.viewType;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.followerUid)) * 31) + this.followerNick.hashCode()) * 31) + this.followerAvatar.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.onSeat)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.isFriend)) * 31) + this.viewType;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public boolean isBackToList() {
        return false;
    }

    public final boolean isFriend() {
        return this.isFriend;
    }

    public final boolean isLargeStyle() {
        if (this.viewType != 20055) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setFollowerAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.followerAvatar = r2;
    }

    public final void setFollowerNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.followerNick = r2;
    }

    public final void setFollowerUid(long r1) {
        this.followerUid = r1;
    }

    public final void setFriend(boolean r1) {
        this.isFriend = r1;
    }

    public final void setOnSeat(boolean r1) {
        this.onSeat = r1;
    }

    public final void setViewType(int r1) {
        this.viewType = r1;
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
