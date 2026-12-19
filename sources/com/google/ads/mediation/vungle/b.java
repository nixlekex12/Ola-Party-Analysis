package com.google.ads.mediation.vungle;

import android.content.Context;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.NativeAd;
import com.vungle.ads.f0;
import com.vungle.ads.g;
import com.vungle.ads.w0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public b() {
    }

    @NotNull
    public final AdConfig a() {
        return new AdConfig();
    }

    @NotNull
    public final g b(@NotNull Context r2, @NotNull String r3, @NotNull BannerAdSize r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adSize");
        return new g(r2, r3, r4);
    }

    @NotNull
    public final f0 c(@NotNull Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        return new f0(r2, r3, r4);
    }

    @NotNull
    public final NativeAd d(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        return new NativeAd(r2, r3);
    }

    @NotNull
    public final w0 e(@NotNull Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        return new w0(r2, r3, r4);
    }
}
