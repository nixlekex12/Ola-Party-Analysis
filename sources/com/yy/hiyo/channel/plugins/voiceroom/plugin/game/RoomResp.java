package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public final class RoomResp {
    private int code;

    @NotNull
    private String msg;

    @NotNull
    private String roomId;

    public RoomResp() {
        this(null, 0, null, 7, null);
    }

    public RoomResp(@NotNull String r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        this.roomId = r2;
        this.code = r3;
        this.msg = r4;
    }

    public /* synthetic */ RoomResp(String r2, int r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 0;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ RoomResp copy$default(RoomResp r0, String r1, int r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.roomId;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.code;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.msg;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final String component1() {
        return this.roomId;
    }

    public final int component2() {
        return this.code;
    }

    @NotNull
    public final String component3() {
        return this.msg;
    }

    @NotNull
    public final RoomResp copy(@NotNull String r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        return new RoomResp(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomResp) == true) goto L8;
        return false;
    L8:
        RoomResp r6 = (RoomResp) r5;
        if (Intrinsics.c(this.roomId, r6.roomId) == true) goto L12;
        return false;
    L12:
        if (this.code == r6.code) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.msg, r6.msg) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final String getRoomId() {
        return this.roomId;
    }

    public int hashCode() {
        return (((this.roomId.hashCode() * 31) + this.code) * 31) + this.msg.hashCode();
    }

    public final void setCode(int r1) {
        this.code = r1;
    }

    public final void setMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.msg = r2;
    }

    public final void setRoomId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.roomId = r2;
    }

    @NotNull
    public String toString() {
        return "RoomResp(roomId=" + this.roomId + ", code=" + this.code + ", msg=" + this.msg + ')';
    }
}
