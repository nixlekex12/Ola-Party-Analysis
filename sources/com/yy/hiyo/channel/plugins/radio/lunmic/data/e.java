package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final long a;
    private final long b;

    public e(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(e.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.lunmic.data.TimeSection");
        e r9 = (e) r8;
        if (this.a == r9.a) goto L16;
        return false;
    L16:
        if (this.b == r9.b) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "(beginTS=" + this.a + ", endTS=" + this.b + ')';
    }
}
