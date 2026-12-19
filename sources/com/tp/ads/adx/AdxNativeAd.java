package com.tp.ads.adx;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.open.TPInnerNative;
import com.tp.adx.open.TPInnerNativeAd;
import com.tp.adx.sdk.util.InnerLog;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdxNativeAd extends TPBaseAd {
    private boolean mClickFullScreen;
    private TPNativeAdView mNativeAdView;
    private boolean mProvicyIcon;
    private TPInnerNative tpInnerNative;
    private TPInnerNativeAd tpInnerNativeAd;

    public AdxNativeAd(Context r1, TPInnerNative r2, TPInnerNativeAd r3, boolean r4, boolean r5) {
        this.tpInnerNative = r2;
        this.tpInnerNativeAd = r3;
        this.mClickFullScreen = r4;
        this.mProvicyIcon = r5;
        initView(r1);
    }

    private void initView(Context r3) {
        TPNativeAdView r0 = new TPNativeAdView();
        this.mNativeAdView = r0;
        TPInnerNativeAd r1 = this.tpInnerNativeAd;
        if (r1 == null) goto L5;
        r0.setAdChoiceUrl(r1.getAdChoiceUrl());
        this.mNativeAdView.setTitle(this.tpInnerNativeAd.getTitle());
        this.mNativeAdView.setSubTitle(this.tpInnerNativeAd.getSubTitle());
        this.mNativeAdView.setMainImageUrl(this.tpInnerNativeAd.getImageUrl());
        this.mNativeAdView.setIconImageUrl(this.tpInnerNativeAd.getIconUrl());
        this.mNativeAdView.setCallToAction(this.tpInnerNativeAd.getCallToAction());
        this.mNativeAdView.setMediaView(new TPInnerMediaView(r3));
        return;
    L5:
        Log.i("AdxNative", "loaded but tpInnerNativeAd == null,only return TPInnerNative");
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

    public void adVideoEnd() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdVideoEnd();
        return;
    }

    public void adVideoStart() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdVideoStart();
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
    public ArrayList<String> getDownloadImgUrls() {
        if (this.tpInnerNativeAd == null) goto L14;
        this.downloadImgUrls.clear();
        if (TextUtils.isEmpty(this.tpInnerNativeAd.getAdChoiceUrl()) == true) goto L8;
        this.downloadImgUrls.add(this.mNativeAdView.getAdChoiceUrl());
    L8:
        if (TextUtils.isEmpty(this.tpInnerNativeAd.getImageUrl()) == true) goto L11;
        this.downloadImgUrls.add(this.mNativeAdView.getMainImageUrl());
    L11:
        if (TextUtils.isEmpty(this.tpInnerNativeAd.getIconUrl()) == true) goto L14;
        this.downloadImgUrls.add(this.mNativeAdView.getIconImageUrl());
    L14:
        return super.getDownloadImgUrls();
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
        TPInnerNative r0 = this.tpInnerNative;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public TPNativeAdView getTPNativeView() {
        return this.mNativeAdView;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void onPause() {
        InnerLog.d("InnerVastNotification pause");
        this.tpInnerNative.onPause();
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void onResume() {
        InnerLog.d("InnerVastNotification resume");
        this.tpInnerNative.onResume();
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r4, ArrayList<View> r5) {
        TPInnerNative r0 = this.tpInnerNative;
        if (this.mClickFullScreen == false) goto L5;
        r5 = null;
    L5:
        r0.registerView(r4, r5, this.tpInnerNativeAd, this.mProvicyIcon);
    }
}
