package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGameContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InteractiveGameContext extends RoomGameContext {
    public InteractiveGameContext(@NotNull e0 r2, @NotNull EnterParam r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParams");
        super(r2, r3);
    }
}
