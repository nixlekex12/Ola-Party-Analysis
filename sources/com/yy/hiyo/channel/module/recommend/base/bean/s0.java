package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 extends n {
    private final long j;

    @NotNull
    private final String k;

    @NotNull
    private final List<String> l;

    public s0(long r2, @NotNull String r4, @NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, "icons");
        this.j = r2;
        this.k = r4;
        this.l = r5;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof s0) == true) goto L8;
        return false;
    L8:
        s0 r9 = (s0) r8;
        if (this.j == r9.j) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.k, r9.k) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.l, r9.l) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.j) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    @NotNull
    public final List<String> q() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "PartyMasterGroup(id=" + this.j + ", title=" + this.k + ", icons=" + this.l + ')';
    }
}
