package com.applovin.mediation.nativeAds;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;

/* JADX INFO: loaded from: classes.dex */
public abstract class MaxNativeAdListener {
    public MaxNativeAdListener() {
    }

    public void onNativeAdClicked(@NonNull MaxAd r1) {
    }

    public void onNativeAdExpired(@NonNull MaxAd r1) {
    }

    public void onNativeAdLoadFailed(@NonNull String r1, @NonNull MaxError r2) {
    }

    public void onNativeAdLoaded(@Nullable MaxNativeAdView r1, @NonNull MaxAd r2) {
    }
}
