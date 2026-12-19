package com.yy.hiyo.cactivity.base.param;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    public b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "actId");
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }
}
