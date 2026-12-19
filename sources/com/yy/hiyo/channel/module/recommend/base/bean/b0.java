package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends n {
    private final long j;

    @NotNull
    private final List<String> k;

    public b0(long r2, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "icons");
        this.j = r2;
        this.k = r4;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b0) == true) goto L8;
        return false;
    L8:
        b0 r9 = (b0) r8;
        if (this.j == r9.j) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.k, r9.k) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.j) * 31) + this.k.hashCode();
    }

    @NotNull
    public final List<String> q() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "ListenTogetherGroup(id=" + this.j + ", icons=" + this.k + ')';
    }
}
