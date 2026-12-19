package com.yy.hiyo.channel.plugins.voiceroom.plugin.amongus;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AmongUsRoomContext extends ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> {
    public AmongUsRoomContext(@NotNull e0 r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParams");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        super(r2, r3);
    }
}
