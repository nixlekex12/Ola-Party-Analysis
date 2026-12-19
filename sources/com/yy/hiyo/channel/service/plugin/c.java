package com.yy.hiyo.channel.service.plugin;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements l {
    public c(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
    }

    @Override // com.yy.hiyo.channel.service.plugin.l
    public boolean a(@NotNull NotifyDataDefine.o r1) {
        return l.a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.service.plugin.k
    public /* bridge */ /* synthetic */ ChannelPluginData b(ChannelPluginData r1) {
        return e(r1);
    }

    @Override // com.yy.hiyo.channel.service.plugin.k
    public /* bridge */ /* synthetic */ boolean c(ChannelPluginData r1) {
        return d(r1);
    }

    @Override // com.yy.hiyo.channel.service.plugin.l
    public void clear() {
    }

    public boolean d(@NotNull ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.mode == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @NotNull
    public ChannelPluginData e(@NotNull ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return r2;
    }
}
