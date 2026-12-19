package com.yy.hiyo.cp.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final boolean k;

    @NotNull
    private final String l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;

    public a(long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, boolean r27, @NotNull String r28, @NotNull String r29, @NotNull String r30) {
        Intrinsics.checkNotNullParameter(r28, "levelName");
        Intrinsics.checkNotNullParameter(r29, "levelBgUrl");
        Intrinsics.checkNotNullParameter(r30, "jumpUrl");
        this.a = r7;
        this.b = r9;
        this.c = r11;
        this.d = r13;
        this.e = r15;
        this.f = r17;
        this.g = r19;
        this.h = r21;
        this.i = r23;
        this.j = r25;
        this.k = r27;
        this.l = r28;
        this.m = r29;
        this.n = r30;
    }

    public final long a() {
        return this.i;
    }

    public final long b() {
        return this.h;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }

    public final long e() {
        return this.b;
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
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r9.l) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.m, r9.m) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r9.n) == true) goto L50;
        return false;
    L50:
        return true;
    }

    @NotNull
    public final String f() {
        return this.n;
    }

    @NotNull
    public final String g() {
        return this.m;
    }

    public final long h() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    public int hashCode() {
        int r0 = ((((((((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j)) * 31;
        boolean r1 = this.k;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((((((r0 + r2) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode();
    }

    @NotNull
    public final String i() {
        return this.l;
    }

    public final long j() {
        return this.j;
    }

    public final long k() {
        return this.a;
    }

    public final boolean l() {
        return this.k;
    }

    @NotNull
    public String toString() {
        return "uid:" + this.a + ", cpUid " + this.b + ", cpNum " + this.c + ", addCpNum " + this.d + ", cpLevel" + this.e + ", levelStart " + this.f + ", levelEnd " + this.g + ", accompanyInterval " + this.h + ", accompanyAgainInterval " + this.i + ", nextAddCpNum " + this.j + ", isTodayLimit " + this.k + ", levelName " + this.l + ", levelBgUrl " + this.m + " jumpUrl " + this.n;
    }
}
