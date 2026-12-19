package com.yy.hiyo.channel.base.bean.plugins;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.appconfigcenter.PluginSubType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static final int a(@NotNull ChannelPluginData r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isVideoMode() == true) goto L5;
        PluginSubType r2 = PluginSubType.PluginSubTypeAudio;
    L10:
        return r2.getValue();
    L5:
        if (r1.isPaidLive() == false) goto L7;
        r2 = PluginSubType.PluginSubTypePaidForLive;
        goto L10
    L7:
        r2 = PluginSubType.PluginSubTypeVideo;
        goto L10
    }
}
