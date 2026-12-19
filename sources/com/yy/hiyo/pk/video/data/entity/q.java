package com.yy.hiyo.pk.video.data.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class q {

    @NotNull
    private final List<PkUserData> a;

    @NotNull
    private final List<PkUserData> b;

    public q(@NotNull List<PkUserData> r2, @NotNull List<PkUserData> r3) {
        Intrinsics.checkNotNullParameter(r2, "ownerRankingData");
        Intrinsics.checkNotNullParameter(r3, "otherRankingData");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<PkUserData> a() {
        return this.b;
    }

    @NotNull
    public final List<PkUserData> b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q) == true) goto L8;
        return false;
    L8:
        q r6 = (q) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoPkRankingData(ownerRankingData=" + this.a + ", otherRankingData=" + this.b + ')';
    }
}
