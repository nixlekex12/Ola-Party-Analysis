package com.tradplus.ads.open;

import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface LoadAdEveryLayerListener {
    void onAdAllLoaded(boolean r1);

    void onAdIsLoading(String r1);

    void onAdStartLoad(String r1);

    void onBiddingEnd(TPAdInfo r1, TPAdError r2);

    void onBiddingStart(TPAdInfo r1);

    void oneLayerLoadFailed(TPAdError r1, TPAdInfo r2);

    void oneLayerLoadStart(TPAdInfo r1);

    void oneLayerLoaded(TPAdInfo r1);
}
