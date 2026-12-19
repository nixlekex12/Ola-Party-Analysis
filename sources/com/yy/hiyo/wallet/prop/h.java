package com.yy.hiyo.wallet.prop;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class h {
    private final int a;
    private final int b;
    private final int c;

    @Nullable
    private final String d;
    private final boolean e;

    public h(int r1, int r2, int r3, @Nullable String r4, boolean r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(h.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.wallet.prop.PropCacheKey");
        h r6 = (h) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (this.c == r6.c) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.d, r6.d) == true) goto L22;
        return false;
    L22:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.c) * 31;
        String r1 = this.d;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.e);
    L5:
        r2 = 0;
        goto L7
    }
}
