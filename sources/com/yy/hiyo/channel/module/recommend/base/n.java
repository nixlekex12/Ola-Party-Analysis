package com.yy.hiyo.channel.module.recommend.base;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface n extends com.hgrouter.service.b {
    void AB(boolean r1);

    void Dn(long r1, boolean r3);

    @NotNull
    DiscoveryChannelData a();

    boolean ai(long r1);

    @NotNull
    LiveData<com.yy.hiyo.channel.module.recommend.base.widget.a> db();

    void o5(@Nullable BaseClassifyChannelTab r1);

    void v7();

    @NotNull
    com.yy.hiyo.channel.module.recommend.base.widget.c vE(@NotNull Context r1);

    void z2();
}
