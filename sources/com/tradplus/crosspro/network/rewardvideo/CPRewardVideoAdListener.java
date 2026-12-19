package com.tradplus.crosspro.network.rewardvideo;

import com.tradplus.crosspro.network.base.CPCustomEventInterstitial;
import com.tradplus.crosspro.network.base.CPError;

/* JADX INFO: loaded from: classes4.dex */
public interface CPRewardVideoAdListener extends CPCustomEventInterstitial.CustomEventInterstitialListener {
    void onRewarded();

    void onVideoAdPlayEnd();

    void onVideoAdPlayStart();

    void onVideoShowFailed(CPError r1);
}
