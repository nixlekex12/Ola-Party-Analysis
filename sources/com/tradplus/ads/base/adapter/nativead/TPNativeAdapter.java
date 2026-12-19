package com.tradplus.ads.base.adapter.nativead;

import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.TPLoadAdapterListener;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.AdapterCheckTimeOut;
import com.tradplus.ads.base.common.TPAllImageLoader;
import com.tradplus.ads.base.network.response.ConfigResponse;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPNativeAdapter extends TPBaseAdapter {
    private AdapterCheckTimeOut mCheckTimeOut;
    protected onDislikeListener mDislikeListener;

    public interface onDislikeListener {
        void onAdCloseButtonClick(String r1);
    }

    public TPNativeAdapter() {
    }

    public void downloadAndCallback(final TPBaseAd r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        TPLoadAdapterListener r0 = this.mLoadAdapterListener;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r4 == true) goto L10;
        r0.loadAdapterLoaded(r3);
        return;
    L10:
        ArrayList<String> r5 = r3.getDownloadImgUrls();
        if (r5 != null) goto L13;
    L15:
        this.mLoadAdapterListener.loadAdapterLoaded(r3);
        return;
    L13:
        if (r5.size() <= 0) goto L15;
        new TPAllImageLoader(r5, new AnonymousClass1(this, r3)).loadAllImage();
    }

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

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return false;
    }

    public void setDislikeListener(onDislikeListener r1) {
        this.mDislikeListener = r1;
    }

    public void setFirstLoadedTime() {
        AdapterCheckTimeOut r0 = this.mCheckTimeOut;
        if (r0 == null) goto L6;
        r0.setFirstLoadTime();
        return;
    }
}
