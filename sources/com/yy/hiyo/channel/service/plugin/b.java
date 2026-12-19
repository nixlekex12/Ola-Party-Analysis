package com.yy.hiyo.channel.service.plugin;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {
    public b(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.service.plugin.k
    public /* bridge */ /* synthetic */ boolean c(ChannelPluginData r1) {
        return g(r1);
    }

    public boolean g(@NotNull ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.mode != 300) goto L5;
        return true;
    L5:
        return false;
    }
}
