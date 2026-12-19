package com.yy.hiyo.voice.base.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d {
    private final long a;
    private final int b;
    private int c;

    public d(long r1, int r3, int r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r6) {
        if ((r6 instanceof d) == false) goto L12;
        d r7 = (d) r6;
        if (this.a == r7.a) goto L7;
        return false;
    L7:
        if (this.b == r7.b) goto L9;
        return false;
    L9:
        if (this.c != r7.c) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "MicInfo(uid=" + this.a + ", position=" + this.b + ", status=" + this.c + ')';
    }
}
