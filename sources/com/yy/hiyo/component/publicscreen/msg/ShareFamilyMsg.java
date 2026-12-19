package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareFamilyMsg extends BaseImMsg {

    @Nullable
    private String channelId;

    @NotNull
    private final JoinChannelState joinChannelState;
    private boolean joined;

    public ShareFamilyMsg() {
        this.joinChannelState = new JoinChannelState();
    }

    public ShareFamilyMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
        this.joinChannelState = new JoinChannelState();
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final JoinChannelState getJoinChannelState() {
        return this.joinChannelState;
    }

    public final boolean getJoined() {
        return this.joined;
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }

    public final void setJoined(boolean r1) {
        this.joined = r1;
    }
}
