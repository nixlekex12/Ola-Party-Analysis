package com.yy.hiyo.channel.base.service;

import com.yy.appbase.popmanager.PopupManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface e0 extends j {
    @NotNull
    com.yy.hiyo.channel.base.bean.s a();

    @NotNull
    PopupManager d();

    long getOwnerUid();

    @Nullable
    String l();

    @NotNull
    j q();

    @NotNull
    ChannelDetailInfo t();
}
