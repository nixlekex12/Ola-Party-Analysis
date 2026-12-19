package com.yy.mobile.framework.revenuesdk.baseapi.deliver;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {
    private long a;
    private double b;
    private int c;
    private long d;

    @NotNull
    private String e;

    @NotNull
    private String f;
    private int g;

    @NotNull
    private String h;

    @NotNull
    private String i;
    private int j;
    private long k;
    private int l;
    private boolean m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    public a() {
        this.e = "";
        this.f = "";
        this.h = "";
        this.i = "";
        this.n = "";
        this.o = "";
        this.p = "";
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.n;
    }

    @NotNull
    public final String c() {
        return this.o;
    }

    @NotNull
    public final String d() {
        return this.p;
    }

    public final long e() {
        return this.a;
    }

    public final void f(double r1) {
        this.b = r1;
    }

    public final void g(int r1) {
        this.j = r1;
    }

    public final void h(long r1) {
        this.k = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void j(long r1) {
        this.d = r1;
    }

    public final void k(int r1) {
        this.c = r1;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void n(boolean r1) {
        this.m = r1;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void r(int r1) {
        this.l = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    public final void t(long r1) {
        this.a = r1;
    }

    public final void u(int r1) {
        this.g = r1;
    }
}
