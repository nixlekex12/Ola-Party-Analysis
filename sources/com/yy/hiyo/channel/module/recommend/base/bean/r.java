package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends n {
    private final long j;

    @NotNull
    private String k;
    private int l;

    @NotNull
    private final List<String> m;

    public r(long r1) {
        this.j = r1;
        this.k = "";
        this.m = new ArrayList();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.k;
    }

    @NotNull
    public final List<String> r() {
        return this.m;
    }

    public final int s() {
        return this.l;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "GroupStyle2(id=" + c() + ", name='" + d() + "', desc='" + b() + "', bgImg='" + this.k + "', channelNum=" + this.l + ", channelIcons=" + this.m + ", pos=" + e() + ')';
    }

    public final void u(int r1) {
        this.l = r1;
    }
}
