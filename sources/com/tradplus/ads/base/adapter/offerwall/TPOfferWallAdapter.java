package com.tradplus.ads.base.adapter.offerwall;

import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.adapter.TPBalanceAdapterListener;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.common.AdapterCheckTimeOut;
import com.tradplus.ads.base.network.response.ConfigResponse;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPOfferWallAdapter extends TPBaseAdapter {
    public TPBalanceAdapterListener mBalanceListener;
    private AdapterCheckTimeOut mCheckTimeOut;
    public TPShowAdapterListener mShowListener;

    public TPOfferWallAdapter() {
    }

    public abstract void awardCurrency(int r1);

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void clean() {
        this.mShowListener = null;
    }

    public TPBalanceAdapterListener getBalanceListener() {
        return this.mBalanceListener;
    }

    public abstract void getCurrencyBalance();

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void init() {
        ConfigResponse.WaterfallBean r0 = getWaterfallBean();
        if (r0 != null) goto L5;
        return;
    L5:
        long r1 = r0.getAdValidTime();
        if (r1 > 0) goto L8;
        return;
    L8:
        AdapterCheckTimeOut r2 = new AdapterCheckTimeOut(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        this.mCheckTimeOut = r2;
        r2.setValidTime(r1 * 1000);
    }

    public boolean isAdsTimeOut() {
        AdapterCheckTimeOut r0 = this.mCheckTimeOut;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.checkIsTimeOut();
    }

    public void setBalanceListener(TPBalanceAdapterListener r1) {
        this.mBalanceListener = r1;
    }

    public void setFirstLoadedTime() {
        AdapterCheckTimeOut r0 = this.mCheckTimeOut;
        if (r0 == null) goto L6;
        r0.setFirstLoadTime();
        return;
    }

    public void setShowListener(TPShowAdapterListener r1) {
        this.mShowListener = r1;
    }

    public abstract void setUserId(String r1);

    public abstract void showAd();

    public abstract void spendCurrency(int r1);
}
