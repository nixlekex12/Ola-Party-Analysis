package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 extends n {
    private final long j;

    @NotNull
    private final List<String> k;

    public e1(long r2, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "channelIcons");
        this.j = r2;
        this.k = r4;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final List<String> q() {
        return this.k;
    }
}
