package com.tradplus.ads.open.offerwall;

import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface OfferWallAdListener {
    void onAdClicked(TPAdInfo r1);

    void onAdClosed(TPAdInfo r1);

    void onAdFailed(TPAdError r1);

    void onAdImpression(TPAdInfo r1);

    void onAdLoaded(TPAdInfo r1);

    void onAdReward(TPAdInfo r1);

    void onAdVideoError(TPAdInfo r1, TPAdError r2);
}
