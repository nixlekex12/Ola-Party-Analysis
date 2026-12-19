package com.yy.base.monitor;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    @NotNull
    private b a;
    private int b;
    private int c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "monitor");
        this.a = r2;
    }

    @NotNull
    public final b a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.d;
    }

    public abstract void f();

    public final void g(int r1) {
        this.c = r1;
    }

    public final void h(@Nullable String r1) {
        this.e = r1;
    }

    public final void i(int r1) {
        this.b = r1;
    }

    public final void j(@Nullable String r1) {
        this.d = r1;
    }
}
