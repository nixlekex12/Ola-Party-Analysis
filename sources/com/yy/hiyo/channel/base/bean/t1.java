package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 extends d {
    private boolean l;

    @NotNull
    private String m;

    public t1() {
        this.m = "";
    }

    public final boolean w() {
        return this.l;
    }

    public final void x(boolean r1) {
        this.l = r1;
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }
}
