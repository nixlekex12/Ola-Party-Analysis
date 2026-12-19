package com.yy.hiyo.channel.component.channellist;

import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements com.yy.hiyo.channel.cbase.widget.c {
    public e() {
    }

    @Override // com.yy.hiyo.channel.cbase.widget.c
    @NotNull
    public com.yy.hiyo.channel.cbase.widget.b Jt(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        return new ChannelDrawerManagerImpl(r2);
    }
}
