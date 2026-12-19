package com.applovin.mediation.adapters;

import android.os.Bundle;
import com.applovin.impl.lb;
import com.applovin.impl.mb;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxRewardedInterstitialAdapterListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdapterRewardedInterstitialListener implements mb, AppLovinAdRewardListener, AppLovinAdVideoPlaybackListener, AppLovinAdClickListener, lb {
    private boolean hasGrantedReward;
    private final MaxRewardedInterstitialAdapterListener listener;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterRewardedInterstitialListener(AppLovinMediationAdapter r1, MaxRewardedInterstitialAdapterListener r2) {
        this.parentAdapter = r1;
        this.listener = r2;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(AppLovinAd r3) {
        this.parentAdapter.log("Rewarded interstitial ad clicked");
        this.listener.onRewardedInterstitialAdClicked(AppLovinMediationAdapter.getExtraInfo(r3));
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(AppLovinAd r3) {
        this.parentAdapter.log("Rewarded interstitial ad shown");
        Bundle r0 = new Bundle(1);
        if ((r3 instanceof com.applovin.impl.sdk.ad.b) == false) goto L5;
        r0.putBundle("applovin_ad_view_info", ((com.applovin.impl.sdk.ad.b) r3).e());
    L5:
        this.listener.onRewardedInterstitialAdDisplayed(r0);
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd r5) {
        if (this.hasGrantedReward == false) goto L5;
    L6:
        MaxReward r0 = this.parentAdapter.getReward();
        this.parentAdapter.log("Rewarded interstitial rewarded user with reward: " + r0);
        this.listener.onUserRewarded(r0);
    L7:
        this.parentAdapter.log("Rewarded interstitial ad hidden");
        this.listener.onRewardedInterstitialAdHidden(AppLovinMediationAdapter.getExtraInfo(r5));
        return;
    L5:
        if (this.parentAdapter.shouldAlwaysRewardUser() == false) goto L7;
        goto L6
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r3) {
        this.parentAdapter.log("Rewarded interstitial ad loaded");
        this.parentAdapter.loadedRewardedInterstitialAd = r3;
        this.listener.onRewardedInterstitialAdLoaded();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        failedToReceiveAdV2(new AppLovinError(r3, ""));
    }

    @Override // com.applovin.impl.mb
    public void failedToReceiveAdV2(AppLovinError r4) {
        this.parentAdapter.log("Rewarded interstitial ad failed to load with error: " + r4);
        this.listener.onRewardedInterstitialAdLoadFailed(AppLovinMediationAdapter.toMaxError(r4));
    }

    @Override // com.applovin.impl.lb
    public void onAdDisplayFailed(String r4) {
        this.parentAdapter.log("Rewarded interstitial ad failed to display with error: " + r4);
        this.listener.onRewardedInterstitialAdDisplayFailed(new MaxAdapterError(-5200, r4));
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userOverQuota(AppLovinAd r3, Map<String, String> r4) {
        this.parentAdapter.log("User is over quota: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardRejected(AppLovinAd r3, Map<String, String> r4) {
        this.parentAdapter.log("Reward rejected: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardVerified(AppLovinAd r1, Map<String, String> r2) {
        this.parentAdapter.log("Reward verified");
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void validationRequestFailed(AppLovinAd r3, int r4) {
        this.parentAdapter.log("Reward validation request failed with code: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackBegan(AppLovinAd r2) {
        this.parentAdapter.log("Rewarded interstitial ad video started");
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackEnded(AppLovinAd r3, double r4, boolean r6) {
        this.parentAdapter.log("Rewarded interstitial ad video ended at " + r4 + "% and is fully watched: " + r6);
        this.hasGrantedReward = r6;
    }
}
