package com.applovin.mediation.adapter.listeners;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapterError;

/* JADX INFO: loaded from: classes.dex */
public interface MaxRewardedAdapterListener extends MaxAdapterListener {
    void onRewardedAdClicked();

    void onRewardedAdClicked(@Nullable Bundle r1);

    void onRewardedAdDisplayFailed(MaxAdapterError r1);

    void onRewardedAdDisplayFailed(MaxAdapterError r1, @Nullable Bundle r2);

    void onRewardedAdDisplayed();

    void onRewardedAdDisplayed(@Nullable Bundle r1);

    void onRewardedAdHidden();

    void onRewardedAdHidden(@Nullable Bundle r1);

    void onRewardedAdLoadFailed(MaxAdapterError r1);

    void onRewardedAdLoaded();

    void onRewardedAdLoaded(@Nullable Bundle r1);

    @Deprecated
    void onRewardedAdVideoCompleted();

    @Deprecated
    void onRewardedAdVideoStarted();

    void onUserRewarded(MaxReward r1);

    void onUserRewarded(MaxReward r1, @Nullable Bundle r2);
}
