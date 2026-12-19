package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    private int a;
    private long b;
    private int c;
    private long d;
    private long e;
    private int f;

    public b(int r1, long r2, int r4, long r5, long r7, int r9) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r9;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public int hashCode() {
        return (((((((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f;
    }

    @NotNull
    public String toString() {
        return "ExchangeResult(srcCurrencyType=" + this.a + ", srcRemainAmount=" + this.b + ", destCurrencyType=" + this.c + ", descRemainAmount=" + this.d + ", exchangeDestAmount=" + this.e + ", exchangeAmount=" + this.f + ')';
    }
}
