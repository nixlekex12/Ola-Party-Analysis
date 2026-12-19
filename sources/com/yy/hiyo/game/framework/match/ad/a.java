package com.yy.hiyo.game.framework.match.ad;

import com.yy.appbase.unifyconfig.config.GameLoadingNativeAdData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class a {
    private final int a;

    @NotNull
    private final GameLoadingNativeAdData b;
    private long c;

    public a(int r2, @NotNull GameLoadingNativeAdData r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final GameLoadingNativeAdData b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchBannerAd(adId=" + this.a + ", config=" + this.b + ')';
    }
}
