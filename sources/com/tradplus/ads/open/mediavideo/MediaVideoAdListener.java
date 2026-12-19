package com.tradplus.ads.open.mediavideo;

import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface MediaVideoAdListener {
    void onAdClicked(TPAdInfo r1);

    void onAdFailed(TPAdError r1);

    void onAdLoaded(TPAdInfo r1);

    void onAdPause(TPAdInfo r1);

    void onAdProgress(TPAdInfo r1, float r2, double r3);

    void onAdResume(TPAdInfo r1);

    void onAdSkiped(TPAdInfo r1);

    void onAdTapped(TPAdInfo r1);

    void onAdVideoEnd(TPAdInfo r1);

    void onAdVideoError(TPAdInfo r1, TPAdError r2);

    void onAdVideoStart(TPAdInfo r1);
}
