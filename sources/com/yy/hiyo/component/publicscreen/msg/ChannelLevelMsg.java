package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelLevelMsg extends BaseImMsg {

    @Nullable
    private ChannelLevelBean bean;

    public ChannelLevelMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
    }

    public ChannelLevelMsg(@NotNull ChannelLevelBean r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        this.bean = r2;
    }

    @Nullable
    public final ChannelLevelBean getBean() {
        return this.bean;
    }

    public final void setBean(@Nullable ChannelLevelBean r1) {
        this.bean = r1;
    }
}
