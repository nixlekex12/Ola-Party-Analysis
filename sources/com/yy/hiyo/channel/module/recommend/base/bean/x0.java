package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 extends n {
    private final long j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    public x0(long r1) {
        this.j = r1;
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @NotNull
    public final String q() {
        return this.l;
    }

    @NotNull
    public final String r() {
        return this.m;
    }

    @NotNull
    public final String s() {
        return this.n;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "RadioLive(id=" + c() + ", name='" + d() + "', desc='" + b() + "', channels=" + a() + ", pos=" + e() + ')';
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }
}
