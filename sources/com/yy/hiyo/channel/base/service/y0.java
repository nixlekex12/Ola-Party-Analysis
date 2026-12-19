package com.yy.hiyo.channel.base.service;

import androidx.annotation.MainThread;
import com.yy.hiyo.channel.base.bean.OnlineUserSearchData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface y0 {
    @MainThread
    void i0(@NotNull String r1, long r2);

    @MainThread
    void resetData();

    @NotNull
    OnlineUserSearchData y7();
}
