package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class RoomGameContext extends ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> {
    public RoomGameContext(@NotNull com.yy.hiyo.channel.base.service.e0 r2, @NotNull EnterParam r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParams");
        super(r2, r3);
    }
}
