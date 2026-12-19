package com.yy.hiyo.coins.gamecoins.bean;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    private final UserInfoKS a;
    private long b;

    public b(@NotNull UserInfoKS r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        this.a = r2;
        this.b = r3;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final UserInfoKS b() {
        return this.a;
    }

    public final void c(long r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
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
        return "GameCoinUserConfig(userInfoKS=" + this.a + ", coins=" + this.b + ')';
    }
}
