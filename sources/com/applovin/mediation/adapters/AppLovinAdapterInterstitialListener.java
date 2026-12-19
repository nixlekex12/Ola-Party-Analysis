package com.applovin.mediation.adapters;

import android.os.Bundle;
import com.applovin.impl.lb;
import com.applovin.impl.mb;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdapterInterstitialListener implements mb, AppLovinAdClickListener, lb {
    private final MaxInterstitialAdapterListener listener;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterInterstitialListener(AppLovinMediationAdapter r1, MaxInterstitialAdapterListener r2) {
        this.parentAdapter = r1;
        this.listener = r2;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd r3) {
        this.parentAdapter.log("Interstitial ad clicked");
        this.listener.onInterstitialAdClicked(AppLovinMediationAdapter.getExtraInfo(r3));
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd r3) {
        this.parentAdapter.log("Interstitial ad shown");
        Bundle r0 = new Bundle(1);
        if ((r3 instanceof com.applovin.impl.sdk.ad.b) == false) goto L5;
        r0.putBundle("applovin_ad_view_info", ((com.applovin.impl.sdk.ad.b) r3).e());
    L5:
        this.listener.onInterstitialAdDisplayed(r0);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd r3) {
        this.parentAdapter.log("Interstitial ad hidden");
        this.listener.onInterstitialAdHidden(AppLovinMediationAdapter.getExtraInfo(r3));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r3) {
        this.parentAdapter.log("Interstitial ad loaded");
        this.parentAdapter.loadedInterstitialAd = r3;
        this.listener.onInterstitialAdLoaded();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        failedToReceiveAdV2(new AppLovinError(r3, ""));
    }

    @Override // com.applovin.impl.mb
    public void failedToReceiveAdV2(AppLovinError r4) {
        this.parentAdapter.log("Interstitial ad failed to load with error: " + r4);
        this.listener.onInterstitialAdLoadFailed(AppLovinMediationAdapter.toMaxError(r4));
    }

    @Override // com.applovin.impl.lb
    public void onAdDisplayFailed(String r4) {
        this.parentAdapter.log("Interstitial ad failed to display with error: " + r4);
        this.listener.onInterstitialAdDisplayFailed(new MaxAdapterError(-5200, r4));
    }
}
