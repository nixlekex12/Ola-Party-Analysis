package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends n {
    private final long j;
    private int k;

    @NotNull
    private String l;

    public x(long r1) {
        this.j = r1;
        this.l = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public final void q(int r1) {
        this.k = r1;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "GroupStyle9(id=" + c() + ", name='" + d() + "', desc='" + b() + "', channelNum=" + this.k + ", pos=" + e() + ')';
    }
}
