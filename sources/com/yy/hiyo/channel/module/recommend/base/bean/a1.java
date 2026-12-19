package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 {
    private long a;
    private long b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private long e;
    private long f;
    private boolean g;

    public a1() {
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    public final long b() {
        return this.f;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void e(boolean r1) {
        this.g = r1;
    }

    public final void f(long r1) {
        this.f = r1;
    }

    public final void g(long r1) {
        this.a = r1;
    }

    public final void h(long r1) {
        this.e = r1;
    }

    public final void i(long r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "RankingItem(uid=" + this.a + ", rank=" + this.f + ')';
    }
}
