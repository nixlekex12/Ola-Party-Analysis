package com.applovin.mediation;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface MaxRewardedAdListener extends MaxAdListener {
    @Deprecated
    void onRewardedVideoCompleted(@NonNull MaxAd r1);

    @Deprecated
    void onRewardedVideoStarted(@NonNull MaxAd r1);

    void onUserRewarded(@NonNull MaxAd r1, @NonNull MaxReward r2);
}
