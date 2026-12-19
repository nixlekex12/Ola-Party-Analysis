package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final ChannelDetailInfo b;
    private final int c;
    private final boolean d;

    public d0(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull ChannelDetailInfo r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "channelInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final ChannelDetailInfo a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }
}
