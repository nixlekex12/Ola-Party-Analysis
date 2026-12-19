package com.google.android.gms.ads.mediation.rtb;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterscrollerAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public abstract class RtbAdapter extends Adapter {
    public RtbAdapter() {
    }

    public abstract void collectSignals(@NonNull RtbSignalData r1, @NonNull SignalCallbacks r2);

    public void loadRtbAppOpenAd(@NonNull MediationAppOpenAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r2) {
        loadAppOpenAd(r1, r2);
    }

    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2) {
        loadBannerAd(r1, r2);
    }

    public void loadRtbInterscrollerAd(@NonNull MediationBannerAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationInterscrollerAd, MediationBannerAdCallback> r5) {
        r5.onFailure(new AdError(7, getClass().getSimpleName().concat(" does not support interscroller ads."), "com.google.android.gms.ads"));
    }

    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r2) {
        loadInterstitialAd(r1, r2);
    }

    @Deprecated
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r2) {
        loadNativeAd(r1, r2);
    }

    public void loadRtbNativeAdMapper(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> r2) throws RemoteException {
        loadNativeAdMapper(r1, r2);
    }

    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2) {
        loadRewardedAd(r1, r2);
    }

    public void loadRtbRewardedInterstitialAd(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2) {
        loadRewardedInterstitialAd(r1, r2);
    }
}
