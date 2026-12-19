package com.yy.hiyo.cp.base.bean;

import biz.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @Nullable
    private UserInfo a;

    @Nullable
    private UserInfo b;
    private long c;
    private long d;

    @NotNull
    private String e;

    public e() {
        this.e = "";
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.c;
    }

    @Nullable
    public final UserInfo c() {
        return this.b;
    }

    @Nullable
    public final UserInfo d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public final void f(long r1) {
        this.d = r1;
    }

    public final void g(long r1) {
        this.c = r1;
    }

    public final void h(@Nullable UserInfo r1) {
        this.b = r1;
    }

    public final void i(@Nullable UserInfo r1) {
        this.a = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }
}
