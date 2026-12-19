package com.applovin.mediation.rtb;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinSdk;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.a;
import com.google.ads.mediation.applovin.d;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class AppLovinRtbInterstitialRenderer extends d {

    @Nullable
    private AppLovinInterstitialAdDialog interstitialAd;
    private final AppLovinSdk sdk;

    public AppLovinRtbInterstitialRenderer(@NonNull MediationInterstitialAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull a r4) {
        super(r1, r2, r3, r4);
        this.sdk = r3.e(r1.getServerParameters(), r1.getContext());
    }

    @Override // com.google.ads.mediation.applovin.d
    public void loadAd() {
        AppLovinInterstitialAdDialog r0 = this.appLovinAdFactory.d(this.sdk, this.interstitialAdConfiguration.getContext());
        this.interstitialAd = r0;
        r0.setAdDisplayListener(this);
        this.interstitialAd.setAdClickListener(this);
        this.interstitialAd.setAdVideoPlaybackListener(this);
        this.interstitialAd.setExtraInfo("google_watermark", this.interstitialAdConfiguration.getWatermark());
        this.sdk.getAdService().loadNextAdForAdToken(this.interstitialAdConfiguration.getBidResponse(), this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(@NonNull Context r2) {
        boolean r3 = AppLovinUtils.shouldMuteAudio(this.interstitialAdConfiguration.getMediationExtras());
        this.sdk.getSettings().setMuted(r3);
        this.interstitialAd.showAndRender(this.appLovinInterstitialAd);
    }
}
