package com.tradplus.ads.core.cache;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.core.track.LoadLifecycleCallback;

/* JADX INFO: loaded from: classes4.dex */
public class AdCache {
    private TPBaseAd adObj;
    private TPBaseAdapter adapter;
    private LoadLifecycleCallback callback;
    private ConfigResponse.WaterfallBean configBean;
    private long effectTime;
    private boolean isBottomWaterfall;
    private LoadMode loadMode;
    private int status;

    public AdCache() {
    }

    public TPBaseAd getAdObj() {
        return this.adObj;
    }

    public TPBaseAdapter getAdapter() {
        return this.adapter;
    }

    public LoadLifecycleCallback getCallback() {
        return this.callback;
    }

    public ConfigResponse.WaterfallBean getConfigBean() {
        return this.configBean;
    }

    public LoadMode getLoadMode() {
        return this.loadMode;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isBottomWaterfall() {
        return this.isBottomWaterfall;
    }

    public boolean isEffect() {
        if (this.effectTime != 0) goto L6;
        return true;
    L6:
        if (System.currentTimeMillis() < this.effectTime) goto L8;
        return true;
    L8:
        return false;
    }

    public int isExclusive() {
        ConfigResponse.WaterfallBean r0 = this.configBean;
        if (r0 != null) goto L5;
        return 0;
    L5:
        BiddingResponse.PayLoadInfo r1 = r0.getPayLoadInfo();
        if (r1 != null) goto L9;
        return 0;
    L9:
        return r1.getIs_exclusive();
    }

    public void setAdObj(TPBaseAd r1) {
        this.adObj = r1;
    }

    public void setAdapter(TPBaseAdapter r1) {
        this.adapter = r1;
    }

    public void setBottomWaterfall(boolean r1) {
        this.isBottomWaterfall = r1;
    }

    public void setCallback(LoadLifecycleCallback r1) {
        this.callback = r1;
    }

    public void setConfigBean(ConfigResponse.WaterfallBean r1) {
        this.configBean = r1;
    }

    public void setEffectTime(long r1) {
        this.effectTime = r1;
    }

    public void setLoadMode(LoadMode r1) {
        this.loadMode = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }
}
