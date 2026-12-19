package com.yy.socialplatform.platform.tiktok.ad;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b {

    @NotNull
    private final String a;

    @NotNull
    private final PAGAppOpenAd b;
    private long c;

    public b(@NotNull String r2, @NotNull PAGAppOpenAd r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "placementId");
        Intrinsics.checkNotNullParameter(r3, "ad");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final PAGAppOpenAd a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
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
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "CacheAd(placementId=" + this.a + ", ad=" + this.b + ", adRequestAt=" + this.c + ')';
    }
}
