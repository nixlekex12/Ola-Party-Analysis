package com.duowan.hiyo.dress.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    @Nullable
    private String a;
    private int b;

    @NotNull
    private String c;

    public e() {
        this.c = "";
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final void d(@Nullable String r1) {
        this.a = r1;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void f(int r1) {
        this.b = r1;
    }
}
