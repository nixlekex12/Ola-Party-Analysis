package com.vungle.ads;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface y0 extends d0 {
    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdClicked(@NotNull BaseAd r1);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdEnd(@NotNull BaseAd r1);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdFailedToLoad(@NotNull BaseAd r1, @NotNull VungleError r2);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdFailedToPlay(@NotNull BaseAd r1, @NotNull VungleError r2);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdImpression(@NotNull BaseAd r1);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdLeftApplication(@NotNull BaseAd r1);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdLoaded(@NotNull BaseAd r1);

    void onAdRewarded(@NotNull BaseAd r1);

    @Override // com.vungle.ads.d0, com.vungle.ads.r
    /* synthetic */ void onAdStart(@NotNull BaseAd r1);
}
