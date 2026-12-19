package com.yy.hiyo.channel.module.main.enter.upgard.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private int a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private boolean d;
    private boolean e;

    public a() {
        this.b = "";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void h(int r1) {
        this.a = r1;
    }

    public final void i(boolean r1) {
        this.d = r1;
    }

    public final void j(boolean r1) {
        this.e = r1;
    }
}
