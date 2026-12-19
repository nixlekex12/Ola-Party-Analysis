package com.yy.hiyo.gamelist.home.adapter.item.topchart;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    private final String a;
    private final int b;
    private final long c;

    @NotNull
    private final List<a> d;
    private boolean e;

    @Nullable
    private String f;

    public g(@NotNull String r2, int r3, long r4, @NotNull List<a> r6) {
        Intrinsics.checkNotNullParameter(r2, "rankName");
        Intrinsics.checkNotNullParameter(r6, "topChartList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
    }

    public final long a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.f;
    }

    public final int d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final List<a> f() {
        return this.d;
    }

    public final void g(@Nullable String r1) {
        this.f = r1;
    }

    public final void h(boolean r1) {
        this.e = r1;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "TopChartListData(rankName=" + this.a + ", rankType=" + this.b + ", gRankTs=" + this.c + ", topChartList=" + this.d + ')';
    }
}
