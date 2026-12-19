package com.yy.mobile.framework.revenuesdk.gift.requestparam;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class l {
    private final long a;
    private final int b;
    private final int c;

    public l(long r1, int r3, int r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof l) == true) goto L8;
        return false;
    L8:
        l r9 = (l) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "PropsDynamicResourceParam(uid=" + this.a + ", usedChannel=" + this.b + ", currencyType=" + this.c + ')';
    }
}
