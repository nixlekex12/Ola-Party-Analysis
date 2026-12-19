package com.yy.hiyo.channel.service.plugin;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class r extends i<ChannelPluginData, ChannelPluginData, ChannelPluginData> {
    public r() {
    }

    public final void c(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "curPluginData");
        Iterator<T> r0 = b().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        k r1 = (k) r0.next();
        if (r1.c(r4) == false) goto L4;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.service.plugin.IPluginDataFilter");
        ((l) r1).clear();
        goto L4
    }

    public final boolean d(@NotNull NotifyDataDefine.o r5) {
        Intrinsics.checkNotNullParameter(r5, "start");
        Iterator<T> r0 = b().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        k r1 = (k) r0.next();
        ChannelPluginData r2 = r5.a;
        Intrinsics.checkNotNullExpressionValue(r2, "start.pluginData");
        if (r1.c(r2) == false) goto L4;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.service.plugin.IPluginDataFilter");
        return ((l) r1).a(r5);
    L9:
        return false;
    }

    @NotNull
    public ChannelPluginData e(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        Iterator<T> r0 = b().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        k r1 = (k) r0.next();
        if (r1.c(r4) == false) goto L4;
        return (ChannelPluginData) r1.b(r4);
    L12:
        return r4;
    }
}
