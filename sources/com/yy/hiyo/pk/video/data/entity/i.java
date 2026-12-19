package com.yy.hiyo.pk.video.data.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements a {
    private final long a;
    private final float b;
    private final long c;
    private final float d;

    public i(long r1, float r3, long r4, float r6) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r6;
    }

    public final long a() {
        return this.c;
    }

    public final float b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof i) == true) goto L8;
        return false;
    L8:
        i r9 = (i) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Float.compare(this.b, r9.b) == 0) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Float.compare(this.d, r9.d) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + Float.floatToIntBits(this.d);
    }

    @NotNull
    public String toString() {
        return "PkRecordDesc(historyPk=" + this.a + ", historyRate=" + this.b + ", curPk=" + this.c + ", curRate=" + this.d + ')';
    }
}
