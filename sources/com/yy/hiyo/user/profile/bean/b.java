package com.yy.hiyo.user.profile.bean;

import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final MyJoinChannelItem b;

    @NotNull
    private final ChannelExtInfo c;

    public b(@NotNull String r2, @NotNull MyJoinChannelItem r3, @NotNull ChannelExtInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r4, "extInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final ChannelExtInfo b() {
        return this.c;
    }

    @NotNull
    public final MyJoinChannelItem c() {
        return this.b;
    }
}
