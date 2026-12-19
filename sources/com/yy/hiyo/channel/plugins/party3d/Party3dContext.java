package com.yy.hiyo.channel.plugins.party3d;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dContext extends ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> {
    public Party3dContext(@NotNull e0 r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParams");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        super(r2, r3);
    }
}
