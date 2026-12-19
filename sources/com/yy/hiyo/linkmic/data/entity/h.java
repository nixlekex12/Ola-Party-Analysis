package com.yy.hiyo.linkmic.data.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h {
    private final long a;
    private final long b;
    private final int c;
    private final long d;

    public h(long r1, long r3, int r5, long r6) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r6;
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    public final long d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "StartJoinMic(anchorUid=" + this.a + ", joinUid=" + this.b + ", joinMicType=" + this.c + ", joinMicId=" + this.d + ')';
    }
}
