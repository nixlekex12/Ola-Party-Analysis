package com.yy.hiyo.bbs.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private String a;
    private long b;

    @NotNull
    private String c;

    @NotNull
    private List<String> d;
    private int e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    public e() {
        this.a = "";
        this.c = "";
        this.d = new ArrayList();
        this.e = -1;
        this.f = "";
        this.g = "";
    }

    @NotNull
    public final List<String> a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public final int f() {
        return this.e;
    }

    public final long g() {
        return this.b;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void l(int r1) {
        this.e = r1;
    }

    public final void m(long r1) {
        this.b = r1;
    }
}
