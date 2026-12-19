package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private boolean c;
    private boolean d;

    @Nullable
    private String e;

    public b2() {
        this.a = "";
        this.b = "";
        this.e = "";
    }

    public final boolean a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.e;
    }

    public final boolean c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final void f(boolean r1) {
        this.c = r1;
    }

    public final void g(@Nullable String r1) {
        this.e = r1;
    }

    public final void h(boolean r1) {
        this.d = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
