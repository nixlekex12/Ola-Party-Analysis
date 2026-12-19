package com.yy.hiyo.channel.base.service;

import com.yy.hiyo.channel.base.bean.ChannelToolsBean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface t extends com.hgrouter.service.b {
    @NotNull
    ChannelToolsBean K4(@NotNull com.yy.hiyo.mvp.base.h r1);

    @Nullable
    com.yy.hiyo.channel.base.bean.e ep(int r1, int r2);

    void nG(int r1, int r2, @NotNull com.yy.hiyo.mvp.base.h r3);

    void onDestroy();
}
