package com.yy.base.taskexecutor.monitor;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    public c() {
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.g;
    }

    @NotNull
    public final String h() {
        return this.h;
    }

    @NotNull
    public final String i() {
        return this.i;
    }

    @NotNull
    public final String j() {
        return this.j;
    }

    public final void k(int r1) {
        this.a = r1;
    }

    public final void l(int r1) {
        this.b = r1;
    }

    public final void m(int r1) {
        this.c = r1;
    }

    public final void n(int r1) {
        this.d = r1;
    }

    public final void o(int r1) {
        this.e = r1;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    @NotNull
    public String toString() {
        return "(i1=" + this.a + ", i2=" + this.b + ", i3=" + this.c + ", i4=" + this.d + ", i5=" + this.e + ", s1='" + this.f + "', s2='" + this.g + "', s3='" + this.h + "', s4='" + this.i + "', s5='" + this.j + "')";
    }
}
