package com.yy.hiyo.pk.base.audio.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    private final int a;
    private final long b;

    public f(int r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    public final int a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "PkHeartBean(state=" + this.a + ", stateSeconds=" + this.b + ')';
    }
}
