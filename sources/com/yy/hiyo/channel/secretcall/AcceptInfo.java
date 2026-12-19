package com.yy.hiyo.channel.secretcall;

import com.yy.base.event.kvo.e;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AcceptInfo extends e {

    @Nullable
    private String channelId;
    private long code;

    @Nullable
    private Integer inviteType;

    public AcceptInfo() {
        this.code = -1;
        this.channelId = "";
        this.inviteType = 0;
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    public final long getCode() {
        return this.code;
    }

    @Nullable
    public final Integer getInviteType() {
        return this.inviteType;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    public final void setCode(long r1) {
        this.code = r1;
    }

    public final void setInviteType(@Nullable Integer r1) {
        this.inviteType = r1;
    }
}
