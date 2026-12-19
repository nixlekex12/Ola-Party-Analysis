package com.yy.hiyo.wallet.prop.data.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @Nullable
    private Long a;

    @Nullable
    private String b;

    @Nullable
    private Long c;
    private int d;

    public c(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "nick");
        this.a = Long.valueOf(r2);
        this.b = r4;
        this.c = 0L;
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @Nullable
    public final Long b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    @Nullable
    public final Long d() {
        return this.c;
    }

    public final void e(int r1) {
        this.d = r1;
    }
}
