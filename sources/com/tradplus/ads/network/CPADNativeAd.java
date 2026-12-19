package com.tradplus.ads.network;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.crosspro.network.nativead.CPNativeAd;
import com.tradplus.crosspro.network.nativead.NativeAd;
import com.tradplus.crosspro.ui.PlayerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CPADNativeAd extends TPBaseAd {
    private CPNativeAd mCPNative;
    private NativeAd mNativeAd;
    private TPNativeAdView mTPNativeAdView;

    public CPADNativeAd(Context r1, NativeAd r2, CPNativeAd r3) {
        this.mCPNative = r3;
        this.mNativeAd = r2;
        initNativeAd(r1, r2);
    }

    private void initNativeAd(Context r2, NativeAd r3) {
        this.mTPNativeAdView = new TPNativeAdView();
        String r4 = r3.getButton();
        if (TextUtils.isEmpty(r4) == true) goto L5;
        this.mTPNativeAdView.setCallToAction(r4);
    L5:
        String r5 = r3.getDescription();
        if (TextUtils.isEmpty(r5) == true) goto L8;
        this.mTPNativeAdView.setSubTitle(r5);
    L8:
        String r6 = r3.getIcon();
        if (TextUtils.isEmpty(r6) == true) goto L11;
        this.mTPNativeAdView.setIconImageUrl(r6);
    L11:
        String r7 = r3.getTitle();
        if (TextUtils.isEmpty(r7) == true) goto L14;
        this.mTPNativeAdView.setTitle(r7);
    L14:
        String r8 = r3.getVideo_url();
        if (TextUtils.isEmpty(r8) == true) goto L17;
        this.mTPNativeAdView.setVideoUrl(r8);
    L17:
        PlayerView r9 = r3.getPlayerView();
        if (r9 == null) goto L20;
        this.mTPNativeAdView.setMediaView(r9);
    L20:
        String r10 = r3.getEndCard();
        if (TextUtils.isEmpty(r10) == true) goto L24;
        this.mTPNativeAdView.setMainImageUrl(r10);
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        return 0;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        return this.mNativeAd;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public TPNativeAdView getTPNativeView() {
        return this.mTPNativeAdView;
    }

    public void onAdClicked() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    public void onAdShown() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdShown();
        return;
    }

    public void onAdVideoError(TPError r2) {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdVideoError(r2);
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r2, ArrayList<View> r3) {
        CPNativeAd r0 = this.mCPNative;
        if (r0 == null) goto L6;
        r0.registerView(r2, r3);
        return;
    }
}
