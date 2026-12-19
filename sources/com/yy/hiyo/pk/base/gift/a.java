package com.yy.hiyo.pk.base.gift;

import androidx.privacysandbox.ads.adservices.adselection.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final int a;
    private final long b;
    private final float c;
    private final long d;
    private final int e;

    public a(int r1, long r2, float r4, long r5, int r7) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r7;
    }

    public final long a() {
        return this.d;
    }

    public final int b() {
        return this.e;
    }

    public final long c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public final float e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Float.compare(this.c, r9.c) == 0) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a * 31) + b.a(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + b.a(this.d)) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "PkGiftPropAction(type=" + this.a + ", seconds=" + this.b + ", value=" + this.c + ", endTime=" + this.d + ", newProgress=" + this.e + ')';
    }
}
