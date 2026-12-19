package com.yy.hiyo.plugintools.base.bomb;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private long a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private long e;

    public a() {
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    public final int c() {
        return this.b;
    }

    public final long d() {
        return this.e;
    }

    public final long e() {
        return this.a;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void h(int r1) {
        this.b = r1;
    }

    public final void i(long r1) {
        this.e = r1;
    }

    public final void j(long r1) {
        this.a = r1;
    }
}
