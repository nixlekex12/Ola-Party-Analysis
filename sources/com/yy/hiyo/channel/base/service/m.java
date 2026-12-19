package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface m extends com.hgrouter.service.b {
    @NotNull
    ChannelJoinStatus fg(@NotNull String r1);

    void vh(@NotNull String r1, @NotNull ChannelJoinStatus r2);
}
