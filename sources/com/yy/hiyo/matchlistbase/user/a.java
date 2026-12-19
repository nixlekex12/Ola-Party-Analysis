package com.yy.hiyo.matchlistbase.user;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private int d;
    private int e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private List<Integer> h;
    private boolean i;

    public a(long r1) {
        this.a = r1;
        this.b = "";
        this.c = "";
        this.f = "";
        this.g = "";
        this.h = new ArrayList();
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public final boolean d() {
        return this.i;
    }

    public final void e(int r1) {
        this.e = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void j(int r1) {
        this.d = r1;
    }

    public final void k(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void l(boolean r1) {
        this.i = r1;
    }
}
