package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 {

    @NotNull
    private final List<g0> a;

    public f0(@NotNull List<g0> r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerList");
        this.a = r2;
    }

    @NotNull
    public final List<g0> a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof f0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((f0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "TopBannerInfo(bannerList=" + this.a + ')';
    }
}
