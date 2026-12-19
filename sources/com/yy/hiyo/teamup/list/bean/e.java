package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    private String a;
    private long b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private long e;
    private boolean f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    public e() {
        this.a = "";
        this.c = "";
        this.d = "";
        this.g = "";
        this.h = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.h;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    public final long f() {
        return this.e;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void l(boolean r1) {
        this.f = r1;
    }

    public final void m(long r1) {
        this.e = r1;
    }

    public final void n(long r1) {
        this.b = r1;
    }
}
