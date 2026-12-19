package com.yy.hiyo.im;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class o {
    public static final boolean a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "cid");
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r1);
        if (r2 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r2.R2();
        if (r3 == null) goto L9;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L9;
        return r4.isPaidLive();
    L9:
        return false;
    }
}
