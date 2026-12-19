package com.yy.hiyo.videorecord;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c1 {
    private int a;
    private int b;

    @NotNull
    private String c;

    public c1() {
        this.a = com.yy.base.utils.w0.j(com.yy.base.g.b) / 4;
        this.b = com.yy.base.utils.w0.g(com.yy.base.g.b) / 4;
        this.c = "";
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void f(int r1) {
        this.a = r1;
    }
}
