package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private long a;

    @NotNull
    private String b;

    @Nullable
    private Integer c;

    public a() {
        this.b = "";
        this.c = 0;
    }

    @Nullable
    public final Integer a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public final void d(@Nullable Integer r1) {
        this.c = r1;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 == null) goto L8;
        Class<?> r2 = r4.getClass();
    L10:
        if (Intrinsics.c(a.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.bbs.base.bean.AtUserInfo");
        if (Intrinsics.c(this.c, ((a) r4).c) == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final void f(long r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "AtUserInfo(uid=" + this.a + ", nick='" + this.b + "', index=" + this.c + ')';
    }
}
