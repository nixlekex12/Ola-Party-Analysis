package com.vungle.ads;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface r {
    void onAdClicked(@NotNull BaseAd r1);

    void onAdEnd(@NotNull BaseAd r1);

    void onAdFailedToLoad(@NotNull BaseAd r1, @NotNull VungleError r2);

    void onAdFailedToPlay(@NotNull BaseAd r1, @NotNull VungleError r2);

    void onAdImpression(@NotNull BaseAd r1);

    void onAdLeftApplication(@NotNull BaseAd r1);

    void onAdLoaded(@NotNull BaseAd r1);

    void onAdStart(@NotNull BaseAd r1);
}
