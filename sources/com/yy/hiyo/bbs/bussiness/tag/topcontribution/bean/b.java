package com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private int d;
    private int e;

    @NotNull
    private List<d> f;

    public b() {
        this.b = "";
        this.c = "";
        this.f = new ArrayList();
    }

    @NotNull
    public final List<d> a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public final long f() {
        return this.a;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void i(int r1) {
        this.d = r1;
    }

    public final void j(int r1) {
        this.e = r1;
    }

    public final void k(long r1) {
        this.a = r1;
    }
}
