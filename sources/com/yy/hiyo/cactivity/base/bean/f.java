package com.yy.hiyo.cactivity.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;

    public f(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "coverUrl");
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }
}
