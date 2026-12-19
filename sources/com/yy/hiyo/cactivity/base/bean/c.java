package com.yy.hiyo.cactivity.base.bean;

import com.yy.base.utils.s1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private boolean a;
    private long b;
    private long c;
    private long d;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;

    @NotNull
    private String j;

    @NotNull
    private final List<Theme> k;
    private boolean l;
    private boolean m;

    @NotNull
    private String n;

    public c() {
        this.c = s1.a.a(1);
        this.d = 7200;
        this.e = 7200;
        this.f = 15;
        this.g = 30;
        this.h = 500;
        this.i = s1.a.a(7);
        this.j = "120";
        this.k = new ArrayList();
        this.n = "";
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.d * ((long) 1000);
    }

    public final long c() {
        return this.e * ((long) 1000);
    }

    @NotNull
    public final String d() {
        return this.j;
    }

    public final boolean e() {
        return this.m;
    }

    public final long f() {
        return this.f;
    }

    public final long g() {
        return this.h;
    }

    public final long h() {
        return this.i;
    }

    public final long i() {
        return this.g;
    }

    @NotNull
    public final String j() {
        return this.n;
    }

    public final long k() {
        return (this.b * ((long) 60)) * ((long) 1000);
    }

    public final boolean l() {
        return this.l;
    }

    @NotNull
    public final List<Theme> m() {
        return this.k;
    }

    public final boolean n() {
        return this.a;
    }

    public final void o(long r1) {
        this.c = r1;
    }

    public final void p(long r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        this.d = r4;
    }

    public final void q(long r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        this.j = String.valueOf(r4 / ((long) 60));
        this.e = r4;
    }

    public final void r(boolean r1) {
        this.m = r1;
    }

    public final void s(long r1) {
        this.f = r1;
    }

    public final void t(long r1) {
        this.h = r1;
    }

    public final void u(long r1) {
        this.i = r1;
    }

    public final void v(long r1) {
        this.g = r1;
    }

    public final void w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void x(long r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        this.b = r4;
    }

    public final void y(boolean r1) {
        this.l = r1;
    }

    public final void z(boolean r1) {
        this.a = r1;
    }
}
