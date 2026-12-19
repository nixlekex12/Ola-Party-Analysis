package com.yy.mediaservice;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c extends h {

    @NotNull
    private final z c;

    @NotNull
    private final String d;

    public c(@NotNull z r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "rtcComponent");
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.c = r2;
        this.d = r3;
    }

    @NotNull
    protected final String l() {
        return this.d;
    }

    @NotNull
    public final z m() {
        return this.c;
    }
}
