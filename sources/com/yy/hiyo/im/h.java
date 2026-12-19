package com.yy.hiyo.im;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    @Nullable
    private String a;
    private int b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private Long e;

    @Nullable
    private String f;
    private int g;
    private boolean h;

    @NotNull
    private String i;

    public h() {
        this.a = "";
        this.b = 1;
        this.c = "";
        this.d = "";
        this.e = 0L;
        this.i = "";
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.f;
    }

    @Nullable
    public final String c() {
        return this.d;
    }

    public final int d() {
        return this.g;
    }

    public final boolean e() {
        return this.h;
    }

    @Nullable
    public final String f() {
        return this.a;
    }

    public final int g() {
        return this.b;
    }

    @Nullable
    public final Long h() {
        return this.e;
    }

    public final void i(@Nullable String r1) {
        this.c = r1;
    }

    public final void j(@Nullable String r1) {
        this.f = r1;
    }

    public final void k(@Nullable String r1) {
        this.d = r1;
    }

    public final void l(int r1) {
        this.g = r1;
    }

    public final void m(boolean r1) {
        this.h = r1;
    }

    public final void n(@Nullable String r1) {
        this.a = r1;
    }

    public final void o(int r1) {
        this.b = r1;
    }

    public final void p(@Nullable Long r1) {
        this.e = r1;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }
}
