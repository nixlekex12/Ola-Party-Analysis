package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 extends d {

    @NotNull
    private final String l;

    public q1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        this.l = r2;
    }

    @NotNull
    public final String w() {
        return this.l;
    }
}
