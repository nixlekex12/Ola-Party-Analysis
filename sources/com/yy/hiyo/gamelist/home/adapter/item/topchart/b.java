package com.yy.hiyo.gamelist.home.adapter.item.topchart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends e {
    private final int i;
    private final int j;

    @NotNull
    private final TopChartGameItemData k;

    @NotNull
    private final ShowDate l;

    @NotNull
    private final String m;
    private final long n;
    private final int o;

    public b(int r15, int r16, @NotNull TopChartGameItemData r17, @NotNull ShowDate r18, @NotNull String r19, long r20, int r22) {
        Intrinsics.checkNotNullParameter(r17, "mGameItem");
        Intrinsics.checkNotNullParameter(r18, "mShowDate");
        Intrinsics.checkNotNullParameter(r19, "mUpdateDayStr");
        super(r15, r16, r17, r18, r19, r20, r22, true);
        this.i = r15;
        this.j = r16;
        this.k = r17;
        this.l = r18;
        this.m = r19;
        this.n = r20;
        this.o = r22;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.i == r9.i) goto L12;
        return false;
    L12:
        if (this.j == r9.j) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.k, r9.k) == true) goto L18;
        return false;
    L18:
        if (this.l == r9.l) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.m, r9.m) == true) goto L24;
        return false;
    L24:
        if (this.n == r9.n) goto L27;
        return false;
    L27:
        if (this.o == r9.o) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final TopChartGameItemData f() {
        return this.k;
    }

    @NotNull
    public final ShowDate g() {
        return this.l;
    }

    public int hashCode() {
        return (((((((((((this.i * 31) + this.j) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.n)) * 31) + this.o;
    }

    @NotNull
    public String toString() {
        return "LatestBigItemData(mChangedRank=" + this.i + ", mRankStatus=" + this.j + ", mGameItem=" + this.k + ", mShowDate=" + this.l + ", mUpdateDayStr=" + this.m + ", mItemFlag=" + this.n + ", mPosition=" + this.o + ')';
    }
}
