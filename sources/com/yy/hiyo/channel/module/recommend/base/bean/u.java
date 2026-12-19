package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends n {
    private final long j;

    @NotNull
    private String k;
    private int l;

    @NotNull
    private final List<String> m;

    @NotNull
    private String n;

    public u(long r1) {
        this.j = r1;
        this.k = "";
        this.m = new ArrayList();
        this.n = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final List<String> q() {
        return this.m;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void s(int r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "GroupStyle4(id=" + c() + ", name='" + d() + "', desc='" + b() + "', bgImg='" + this.k + "', channelNum=" + this.l + ", channelIcons=" + this.m + ", pos=" + e() + ')';
    }
}
