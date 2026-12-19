package com.yy.hiyo.channel.module.js.event;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
final class ChannelCreateAndInviteParam {

    @SerializedName("gid")
    @NotNull
    private final String gid;

    @SerializedName("inviteeUid")
    private final long inviteeUid;

    public ChannelCreateAndInviteParam() {
        this.gid = "";
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final long getInviteeUid() {
        return this.inviteeUid;
    }
}
