package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;

/* JADX INFO: loaded from: classes.dex */
public interface MaxRewardedInterstitialAdapterListener extends MaxAdapterListener {
    void onRewardedInterstitialAdClicked();

    void onRewardedInterstitialAdClicked(@Nullable Bundle r1);

    void onRewardedInterstitialAdDisplayFailed(MaxAdapterError r1);

    void onRewardedInterstitialAdDisplayFailed(MaxAdapterError r1, @Nullable Bundle r2);

    void onRewardedInterstitialAdDisplayed();

    void onRewardedInterstitialAdDisplayed(@Nullable Bundle r1);

    void onRewardedInterstitialAdHidden();

    void onRewardedInterstitialAdHidden(@Nullable Bundle r1);

    void onRewardedInterstitialAdLoadFailed(MaxAdapterError r1);

    void onRewardedInterstitialAdLoaded();

    void onRewardedInterstitialAdLoaded(@Nullable Bundle r1);

    @Deprecated
    void onRewardedInterstitialAdVideoCompleted();

    @Deprecated
    void onRewardedInterstitialAdVideoStarted();

    void onUserRewarded(MaxReward r1);

    void onUserRewarded(MaxReward r1, @Nullable Bundle r2);
}
