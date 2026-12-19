package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends d {

    @NotNull
    private String l;
    private boolean m;

    public o1() {
        this.l = "";
    }

    @NotNull
    public final String w() {
        return this.l;
    }

    public final boolean x() {
        return this.m;
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void z(boolean r1) {
        this.m = r1;
    }
}
