package com.tradplus.crosspro.network.banner;

import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public interface CPBannerAdListener {
    void onAdClicked();

    void onAdClosed();

    void onAdImpression();

    void onAdLoadFailed(TPError r1);

    void onAdLoaded();

    void onShowFailed(TPError r1);
}
