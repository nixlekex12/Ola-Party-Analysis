package com.tradplus.ads.base.adapter.banner;

import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPBannerAdImpl extends TPBaseAd {
    private ViewGroup adContainer;
    private View renderView;
    private Object thirdObj;

    public TPBannerAdImpl(Object r1, View r2) {
        this.thirdObj = r1;
        this.renderView = r2;
    }

    public TPBannerAdImpl(Object r1, View r2, ViewGroup r3) {
        this.thirdObj = r1;
        this.renderView = r2;
        this.adContainer = r3;
    }

    public void adClicked() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    public void adClosed() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClosed();
        return;
    }

    public void adShown() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdShown();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return this.adContainer;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        return 1;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        return this.thirdObj;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        return this.renderView;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public TPNativeAdView getTPNativeView() {
        return null;
    }

    public void onAdImPaid(Map<String, Object> r2) {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdImpPaid(r2);
        return;
    }

    public void onAdShowFailed(TPError r2) {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdVideoError(r2);
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r1, ArrayList<View> r2) {
    }
}
