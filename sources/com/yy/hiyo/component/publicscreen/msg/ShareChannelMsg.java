package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareChannelMsg extends BaseImMsg {

    @Nullable
    private String channelId;

    @NotNull
    private final JoinChannelState joinChannelState;

    public ShareChannelMsg() {
        this.joinChannelState = new JoinChannelState();
    }

    public ShareChannelMsg(@NotNull BaseImMsg r2) {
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

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setChannelId(@Nullable String r1) {
        this.channelId = r1;
    }
}
