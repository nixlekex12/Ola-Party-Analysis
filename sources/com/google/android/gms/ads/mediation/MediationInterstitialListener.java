package com.google.android.gms.ads.mediation;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationInterstitialListener {
    void onAdClicked(@NonNull MediationInterstitialAdapter r1);

    void onAdClosed(@NonNull MediationInterstitialAdapter r1);

    @Deprecated
    void onAdFailedToLoad(@NonNull MediationInterstitialAdapter r1, int r2);

    void onAdFailedToLoad(@NonNull MediationInterstitialAdapter r1, @NonNull AdError r2);

    void onAdLeftApplication(@NonNull MediationInterstitialAdapter r1);

    void onAdLoaded(@NonNull MediationInterstitialAdapter r1);

    void onAdOpened(@NonNull MediationInterstitialAdapter r1);
}
