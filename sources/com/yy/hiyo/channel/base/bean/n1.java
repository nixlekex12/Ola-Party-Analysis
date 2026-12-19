package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 extends d {
    private boolean l;

    @NotNull
    private String m;

    @NotNull
    private String n;

    @NotNull
    private String o;

    public n1() {
        this.m = "";
        this.n = "";
        this.o = "";
    }

    public final void A(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.n = r2;
    }

    public final void B(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void C(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final boolean w() {
        return this.l;
    }

    @NotNull
    public final String x() {
        return this.n;
    }

    @NotNull
    public final String y() {
        return this.o;
    }

    public final void z(boolean r1) {
        this.l = r1;
    }
}
