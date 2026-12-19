package com.tradplus.ads.base.adapter;

import com.tradplus.ads.base.common.TPError;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface TPShowAdapterListener {
    void onAdAgainShown();

    void onAdAgainVideoClicked();

    void onAdAgainVideoEnd();

    void onAdAgainVideoStart();

    void onAdClicked();

    void onAdClosed();

    void onAdDislikeButtonClick();

    void onAdImpPaid(Map<String, Object> r1);

    void onAdPause();

    void onAdProgress(float r1, double r2);

    void onAdResume();

    void onAdShown();

    void onAdSkiped();

    void onAdTapped();

    void onAdVideoClicked();

    void onAdVideoEnd();

    void onAdVideoError(TPError r1);

    void onAdVideoProgress(int r1);

    void onAdVideoStart();

    void onPlayAgainReward();

    void onPlayAgainReward(String r1, int r2);

    void onPlayAgainReward(Map<String, Object> r1);

    void onReward();

    void onReward(String r1, int r2);

    void onReward(Map<String, Object> r1);

    void onRewardSkip();

    void onTick(long r1);

    void onZoomOutEnd();

    void onZoomOutStart();
}
