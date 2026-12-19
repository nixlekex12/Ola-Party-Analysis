package com.applovin.mediation;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface MaxAdListener {
    void onAdClicked(@NonNull MaxAd r1);

    void onAdDisplayFailed(@NonNull MaxAd r1, @NonNull MaxError r2);

    void onAdDisplayed(@NonNull MaxAd r1);

    void onAdHidden(@NonNull MaxAd r1);

    void onAdLoadFailed(@NonNull String r1, @NonNull MaxError r2);

    void onAdLoaded(@NonNull MaxAd r1);
}
