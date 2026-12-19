package com.yy.hiyo.gamelist.home.adapter.item.room;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ChannelSpecialItemData extends RoomItemData {

    @Nullable
    private ChannelSpecialDataCenter dataCenter;
    private boolean isLive;

    @Nullable
    private String labelContent;
    private int labelId;

    @Nullable
    private String middleWare;
    private int ownerSex;
    private long tabId;

    @Nullable
    private String tagContent;

    @Nullable
    private String videoCover;

    public ChannelSpecialItemData() {
    }

    @Nullable
    public final ChannelSpecialDataCenter getDataCenter() {
        return this.dataCenter;
    }

    @Nullable
    public final String getLabelContent() {
        return this.labelContent;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    @Nullable
    public final String getMiddleWare() {
        return this.middleWare;
    }

    public final int getOwnerSex() {
        return this.ownerSex;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData
    public int getRoomEntry() {
        if (this.isLive == false) goto L5;
        return 164;
    L5:
        return 165;
    }

    @Nullable
    public final String getSpecialCover() {
        int r0 = ChannelSpecialDataCenter.j.o();
        if (r0 == 1) goto L9;
        if (r0 == 2) goto L11;
        return null;
    L11:
        return this.videoCover;
    L9:
        return this.middleWare;
    }

    public final int getSpecialCoverType() {
        return ChannelSpecialDataCenter.j.o();
    }

    public final long getTabId() {
        return this.tabId;
    }

    @Nullable
    public final String getTagContent() {
        return this.tagContent;
    }

    @Nullable
    public final String getVideoCover() {
        return this.videoCover;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public final boolean isSpecialCoverTarget() {
        String r0 = this.roomId;
        ChannelSpecialDataCenter r1 = this.dataCenter;
        if (r1 == null) goto L5;
        String r2 = r1.H();
    L7:
        return Intrinsics.c(r0, r2);
    L5:
        r2 = null;
        goto L7
    }

    public final boolean matchSpecialCoverState(@NotNull int... r4) {
        Intrinsics.checkNotNullParameter(r4, "states");
        ChannelSpecialDataCenter.a r0 = ChannelSpecialDataCenter.j;
        String r1 = this.roomId;
        Intrinsics.checkNotNullExpressionValue(r1, "roomId");
        return r0.s(r1, Arrays.copyOf(r4, r4.length));
    }

    public final void setDataCenter(@Nullable ChannelSpecialDataCenter r1) {
        this.dataCenter = r1;
    }

    public final void setLabelContent(@Nullable String r1) {
        this.labelContent = r1;
    }

    public final void setLabelId(int r1) {
        this.labelId = r1;
    }

    public final void setLive(boolean r1) {
        this.isLive = r1;
    }

    public final void setMiddleWare(@Nullable String r1) {
        this.middleWare = r1;
    }

    public final void setOwnerSex(int r1) {
        this.ownerSex = r1;
    }

    public final void setSpecialCoverStateIf(int r4, @NotNull int... r5) {
        Intrinsics.checkNotNullParameter(r5, "ifState");
        ChannelSpecialDataCenter.a r0 = ChannelSpecialDataCenter.j;
        String r1 = this.roomId;
        Intrinsics.checkNotNullExpressionValue(r1, "roomId");
        r0.t(r1, r4, Arrays.copyOf(r5, r5.length));
    }

    public final void setTabId(long r1) {
        this.tabId = r1;
    }

    public final void setTagContent(@Nullable String r1) {
        this.tagContent = r1;
    }

    public final void setVideoCover(@Nullable String r1) {
        this.videoCover = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "RoomItemData{roomId='" + this.roomId + "', contentId='" + this.contentId + "', ownerUid=" + this.ownerUid + ", ownerSex=" + this.ownerSex + ", avatar='" + this.avatar + "', name='" + this.name + "', tagId='" + this.tagId + "', tagContent='" + this.tagContent + "', playNum=" + this.playNum + ", color='" + this.color + "', isFollow=" + this.isFollow + ", roomTagConfig=" + this.roomTagConfig + ", avatarList=" + this.avatarList + ", pluginType=" + this.pluginType + ", entranceIconText='" + this.entranceIconText + "', entranceIconUrl='" + this.entranceIconUrl + "', labelId: " + this.labelId + ", labelContent:'" + this.labelContent + "', isLive: " + this.isLive + ", middleWare: '" + this.middleWare + "', videoCover: '" + this.videoCover + "'}";
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        if (this.isLive == false) goto L5;
        return 20045;
    L5:
        return 20044;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.room.RoomItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
