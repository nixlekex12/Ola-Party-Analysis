package com.yy.hiyo.bbs.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements e0 {

    @NotNull
    private String a;

    @NotNull
    private List<e> b;
    private boolean c;

    @NotNull
    private String d;
    private boolean f;

    @NotNull
    private DiscoverUserSource g;

    @NotNull
    private List<o> h;

    public f() {
        this.a = "";
        this.b = new ArrayList();
        this.c = true;
        this.d = "";
        this.g = DiscoverUserSource.SQUARE;
        this.h = new ArrayList();
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final List<o> b() {
        return this.h;
    }

    public final boolean c() {
        return this.f;
    }

    public final boolean d() {
        return this.c;
    }

    @NotNull
    public final DiscoverUserSource e() {
        return this.g;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    @NotNull
    public final List<e> g() {
        return this.b;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void i(@NotNull List<o> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void j(boolean r1) {
        this.f = r1;
    }

    public final void k(@NotNull DiscoverUserSource r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
