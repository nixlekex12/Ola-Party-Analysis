package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Adapter implements MediationExtrasReceiver {
    public Adapter() {
    }

    @NonNull
    public abstract com.google.android.gms.ads.VersionInfo getSDKVersionInfo();

    @NonNull
    public abstract com.google.android.gms.ads.VersionInfo getVersionInfo();

    public abstract void initialize(@NonNull Context r1, @NonNull InitializationCompleteCallback r2, @NonNull List<MediationConfiguration> r3);

    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support app open ads."), "com.google.android.gms.ads"));
    }

    public void loadBannerAd(@NonNull MediationBannerAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support banner ads."), "com.google.android.gms.ads"));
    }

    public void loadInterscrollerAd(@NonNull MediationBannerAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationInterscrollerAd, MediationBannerAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
    }

    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support interstitial ads."), "com.google.android.gms.ads"));
    }

    @Deprecated
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration r4, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support native ads."), "com.google.android.gms.ads"));
    }

    public void loadNativeAdMapper(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> r2) throws RemoteException {
        throw new RemoteException("Method is not found");
    }

    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support rewarded ads."), "com.google.android.gms.ads"));
    }

    public void loadRewardedInterstitialAd(@NonNull MediationRewardedAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support rewarded interstitial ads."), "com.google.android.gms.ads"));
    }
}
