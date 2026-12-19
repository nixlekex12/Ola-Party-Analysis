package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class y extends n {
    private final long j;

    @NotNull
    private final String k;

    @NotNull
    private final List<String> l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;

    @NotNull
    private final String o;

    public y(long r2, @NotNull String r4, @NotNull List<String> r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "subTitle");
        Intrinsics.checkNotNullParameter(r5, "icons");
        Intrinsics.checkNotNullParameter(r6, "cover");
        Intrinsics.checkNotNullParameter(r7, "jumpUrl");
        Intrinsics.checkNotNullParameter(r8, "btnMsg");
        this.j = r2;
        this.k = r4;
        this.l = r5;
        this.m = r6;
        this.n = r7;
        this.o = r8;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.o;
    }

    @NotNull
    public final String r() {
        return this.m;
    }

    @NotNull
    public final List<String> s() {
        return this.l;
    }

    @NotNull
    public final String t() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "H5DetailGroup(id=" + c() + ", subTitle='" + this.k + "', icons=" + this.l + ", cover='" + this.m + "', jumpUrl='" + this.n + "', btnMsg='" + this.o + "')";
    }
}
