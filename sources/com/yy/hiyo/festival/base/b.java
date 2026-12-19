package com.yy.hiyo.festival.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String a;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
