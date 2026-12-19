package com.yy.hiyo.ktvtool.audioeffect;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private int a;
    private boolean b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    public a() {
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(int r1) {
        this.a = r1;
    }

    public final void h(boolean r1) {
        this.b = r1;
    }
}
