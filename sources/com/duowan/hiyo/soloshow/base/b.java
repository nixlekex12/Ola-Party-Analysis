package com.duowan.hiyo.soloshow.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final int a;
    private final long b;

    @NotNull
    private final String c;

    public b(int r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "token");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "EnterShowStatus(type=" + this.a + ", uid=" + this.b + ", token=" + this.c + ')';
    }
}
