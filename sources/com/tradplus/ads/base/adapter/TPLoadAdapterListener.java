package com.tradplus.ads.base.adapter;

import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;

/* JADX INFO: loaded from: classes4.dex */
public interface TPLoadAdapterListener {
    void loadAdapterLoadFailed(TPError r1);

    void loadAdapterLoaded(TPBaseAd r1);
}
