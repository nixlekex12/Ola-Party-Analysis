package com.yy.hiyo.channel.component.profile.giftwall;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final boolean e;
    private final long f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;
    private final long i;
    private final long j;

    public b(long r8, long r10, @NotNull String r12, @NotNull String r13, boolean r14, long r15, @NotNull String r17, @NotNull String r18, long r19, long r21) {
        Intrinsics.checkNotNullParameter(r12, "name");
        Intrinsics.checkNotNullParameter(r13, "staticIcon");
        Intrinsics.checkNotNullParameter(r17, "nick");
        Intrinsics.checkNotNullParameter(r18, "avatar");
        this.a = r8;
        this.b = r10;
        this.c = r12;
        this.d = r13;
        this.e = r14;
        this.f = r15;
        this.g = r17;
        this.h = r18;
        this.i = r19;
        this.j = r21;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    public final boolean b() {
        return this.e;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L38;
        return false;
    L38:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((((((((((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j);
    }

    @NotNull
    public String toString() {
        return "GiftWallInfo(type=" + this.a + ", propsId=" + this.b + ", name=" + this.c + ", staticIcon=" + this.d + ", isLitup=" + this.e + ", uid=" + this.f + ", nick=" + this.g + ", avatar=" + this.h + ", send=" + this.i + ", timestamp=" + this.j + ')';
    }
}
