package com.yy.hiyo.im.session.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class k0 {
    private int a;
    private boolean b;
    private boolean c;

    @NotNull
    private List<String> d;

    public k0() {
        this.a = -1;
        this.d = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.d;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final void e(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void f(boolean r1) {
        this.c = r1;
    }

    public final void g(boolean r1) {
        this.b = r1;
    }

    public final void h(int r1) {
        this.a = r1;
    }
}
