package com.yy.hiyo.wallet.base.revenue.ad;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    public a(long r2, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cusParam");
        this.a = r2;
        this.b = r4;
        this.c = r6;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "locId = " + this.a + ", actId = " + this.b + ", cusParam = " + this.c + ' ';
    }
}
