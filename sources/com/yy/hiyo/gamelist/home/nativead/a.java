package com.yy.hiyo.gamelist.home.nativead;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private final com.yy.socialplatformbase.data.a a;
    private final long b;

    public a(@NotNull com.yy.socialplatformbase.data.a r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final com.yy.socialplatformbase.data.a b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b);
    }

    @NotNull
    public String toString() {
        return "CacheAdData(entity=" + this.a + ", createAt=" + this.b + ')';
    }
}
