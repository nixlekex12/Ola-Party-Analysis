package com.yy.hiyo.wallet.prop;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class g {
    private final int a;
    private final int b;

    public g(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(g.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.wallet.prop.PropCacheChannel");
        g r6 = (g) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (this.b == r6.b) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }
}
