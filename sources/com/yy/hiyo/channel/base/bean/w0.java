package com.yy.hiyo.channel.base.bean;

import biz.ChannelMember;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.online.srv.online.OnlineStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    @NotNull
    private final String a;
    private final long b;

    @Nullable
    private final List<ChannelMember> c;

    @Nullable
    private final List<OnlineStatus> d;

    public w0(@NotNull String r2, long r3, @Nullable List<ChannelMember> r5, @Nullable List<OnlineStatus> r6) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final List<ChannelMember> b() {
        return this.c;
    }

    @Nullable
    public final List<OnlineStatus> c() {
        return this.d;
    }

    public final long d() {
        return this.b;
    }
}
