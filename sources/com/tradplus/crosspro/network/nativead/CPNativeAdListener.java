package com.tradplus.crosspro.network.nativead;

import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public interface CPNativeAdListener {
    void onAdClicked();

    void onAdImpression();

    void onAdLoadFailed(TPError r1);

    void onAdLoaded(NativeAd r1);

    void onShowFailed(TPError r1);
}
