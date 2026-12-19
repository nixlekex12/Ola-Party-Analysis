package com.google.android.gms.ads.mediation;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: classes2.dex */
public interface MediationRewardedAdCallback extends MediationAdCallback {
    void onAdFailedToShow(@NonNull AdError r1);

    @Deprecated
    void onAdFailedToShow(@NonNull String r1);

    void onUserEarnedReward(@NonNull RewardItem r1);

    void onVideoComplete();

    void onVideoStart();
}
