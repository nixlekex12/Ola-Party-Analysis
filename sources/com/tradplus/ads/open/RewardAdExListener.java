package com.tradplus.ads.open;

import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface RewardAdExListener {
    void onAdAgainImpression(TPAdInfo r1);

    void onAdAgainVideoClicked(TPAdInfo r1);

    void onAdAgainVideoEnd(TPAdInfo r1);

    void onAdAgainVideoStart(TPAdInfo r1);

    void onAdPlayAgainReward(TPAdInfo r1);
}
