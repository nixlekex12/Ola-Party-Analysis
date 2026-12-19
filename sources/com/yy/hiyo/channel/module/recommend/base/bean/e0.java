package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends n {
    private final long j;

    @NotNull
    private final String k;

    public e0(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cover");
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
        if ((r8 instanceof e0) == true) goto L8;
        return false;
    L8:
        e0 r9 = (e0) r8;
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
    public final String q() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "LudoGroup(size = " + a().size() + ')';
    }
}
