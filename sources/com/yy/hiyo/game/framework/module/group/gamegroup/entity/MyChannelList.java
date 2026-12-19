package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MyChannelList {

    @NotNull
    private final List<MyJoinChannel> channels;

    public MyChannelList(@NotNull List<MyJoinChannel> r2) {
        Intrinsics.checkNotNullParameter(r2, "channels");
        this.channels = r2;
    }

    @NotNull
    public final List<MyJoinChannel> getChannels() {
        return this.channels;
    }
}
