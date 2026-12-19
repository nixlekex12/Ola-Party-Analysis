package com.yy.hiyo.channel.plugins.radio.screenrecord;

import com.yy.appbase.kvo.UserInfoKS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends com.yy.hiyo.mvp.base.e {
    void B6();

    @Nullable
    UserInfoKS Zc();

    void cancelRecord();

    void nc(@NotNull String r1);

    void sc();

    void stopRecord();
}
