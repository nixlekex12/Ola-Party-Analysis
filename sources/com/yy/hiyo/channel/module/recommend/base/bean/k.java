package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends n {
    private final long j;

    @NotNull
    private String k;

    public k(long r1) {
        this.j = r1;
        this.k = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.k;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "Friends(id=" + c() + ", name='" + d() + "', icon='" + this.k + "', channels=" + a() + ", pos=" + e() + ')';
    }
}
