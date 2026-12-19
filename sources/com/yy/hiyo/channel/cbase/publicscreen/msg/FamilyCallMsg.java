package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyCallMsg extends BaseImMsg {

    @NotNull
    private String desc;
    private long endTime;

    @NotNull
    private String fid;

    @NotNull
    private String ownerAvatar;

    @NotNull
    private String ownerNick;

    @NotNull
    private String roomId;
    private long startTime;

    public FamilyCallMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
        this.roomId = "";
        this.ownerAvatar = "";
        this.ownerNick = "";
        this.desc = "";
        this.fid = "";
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getFid() {
        return this.fid;
    }

    @NotNull
    public final String getOwnerAvatar() {
        return this.ownerAvatar;
    }

    @NotNull
    public final String getOwnerNick() {
        return this.ownerNick;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    public final void setEndTime(long r1) {
        this.endTime = r1;
    }

    public final void setFid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.fid = r2;
    }

    public final void setOwnerAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerAvatar = r2;
    }

    public final void setOwnerNick(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerNick = r2;
    }

    public final void setRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomId = r2;
    }

    public final void setStartTime(long r1) {
        this.startTime = r1;
    }
}
