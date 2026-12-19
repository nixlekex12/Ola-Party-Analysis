package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements i0 {

    @NotNull
    private final String a;

    public f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
