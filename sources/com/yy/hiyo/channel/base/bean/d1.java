package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 {
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    public d1(long r1, long r3, long r5, long r7) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
    }

    public /* synthetic */ d1(long r12, long r14, long r16, long r18, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 8) == 0) goto L5;
        long r9 = 0;
    L6:
        this(r12, r14, r16, r9);
        return;
    L5:
        r9 = r18;
        goto L6
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d1) == true) goto L8;
        return false;
    L8:
        d1 r9 = (d1) r8;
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
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "PaidLiveStatus(remainStreamTime=" + this.a + ", freeStreamTime=" + this.b + ", price=" + this.c + ", streamedTime=" + this.d + ')';
    }
}
