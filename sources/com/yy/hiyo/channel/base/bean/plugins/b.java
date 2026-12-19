package com.yy.hiyo.channel.base.bean.plugins;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private final long a;

    @NotNull
    private final List<Long> b;

    public b(long r2, @NotNull List<Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "playerList");
        this.a = r2;
        this.b = r4;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final List<Long> b() {
        return this.b;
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
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameInnerData(gameInnerStatus=" + this.a + ", playerList=" + this.b + ')';
    }
}
