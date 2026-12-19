package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final boolean e;

    public p0() {
        this(0, 0, 0, 0, false, 31, null);
    }

    public p0(long r1, long r3, long r5, long r7, boolean r9) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r9;
    }

    public /* synthetic */ p0(long r10, long r12, long r14, long r16, boolean r18, int r19, DefaultConstructorMarker r20) {
        long r1 = 0;
        if ((r19 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r19 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r19 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r19 & 8) != 0) goto L19;
        r1 = r16;
    L19:
        if ((r19 & 16) == 0) goto L21;
        boolean r0 = false;
    L22:
        this(r3, r5, r7, r1, r0);
        return;
    L21:
        r0 = r18;
        goto L22
    L13:
        r7 = r14;
        goto L15
    L9:
        r5 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    public final long a() {
        return this.c;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof p0) == true) goto L8;
        return false;
    L8:
        p0 r9 = (p0) r8;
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
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "Page(snap=" + this.a + ", offset=" + this.b + ", limit=" + this.c + ", total=" + this.d + ", hasMore=" + this.e + ')';
    }
}
