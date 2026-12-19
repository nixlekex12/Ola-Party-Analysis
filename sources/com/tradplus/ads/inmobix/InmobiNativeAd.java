package com.tradplus.ads.inmobix;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.inmobi.ads.InMobiNative;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class InmobiNativeAd extends TPBaseAd {
    private Context context;
    private InMobiNative mInMobiNative;
    private TPNativeAdView mTpNativeAdView;

    public InmobiNativeAd(Context r1, InMobiNative r2) {
        this.mInMobiNative = r2;
        this.context = r1;
        initNativeAd();
    }

    static /* synthetic */ InMobiNative access$000(InmobiNativeAd r0) {
        return r0.mInMobiNative;
    }

    private void initNativeAd() {
        if (this.mInMobiNative != null) goto L5;
        return;
    L5:
        this.mTpNativeAdView = new TPNativeAdView();
        String r0 = this.mInMobiNative.getAdTitle();
        if (TextUtils.isEmpty(r0) == true) goto L8;
        this.mTpNativeAdView.setTitle(r0);
    L8:
        String r1 = this.mInMobiNative.getAdDescription();
        if (TextUtils.isEmpty(r1) == true) goto L11;
        this.mTpNativeAdView.setSubTitle(r1);
    L11:
        String r2 = this.mInMobiNative.getAdCtaText();
        if (TextUtils.isEmpty(r2) == true) goto L14;
        this.mTpNativeAdView.setCallToAction(r2);
    L14:
        float r3 = this.mInMobiNative.getAdRating();
        Log.i("StarRating", "InMoBi StarRating: " + r3);
        Double r4 = Double.valueOf((double) r3);
        if (r4 == null) goto L17;
        this.mTpNativeAdView.setStarRating(r4);
    L17:
        String r5 = this.mInMobiNative.getAdIconUrl();
        if (TextUtils.isEmpty(r5) == true) goto L21;
        this.mTpNativeAdView.setIconImageUrl(r5.replace("http://", "https://"));
        return;
    }

    private void registerView(View r3, View.OnClickListener r4) {
        if ((r3 instanceof ViewGroup) == false) goto L8;
        ViewGroup r5 = (ViewGroup) r3;
        int r0 = 0;
    L6:
        if (r0 >= r5.getChildCount()) goto L11;
        registerView(r5.getChildAt(r0), r4);
        r0 = r0 + 1;
        goto L6
    L11:
        return;
    L8:
        r3.setOnClickListener(r4);
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void beforeRender(ViewGroup r5) {
        if (r5 == null) goto L11;
        FrameLayout r0 = new FrameLayout(this.context);
        View r6 = this.mInMobiNative.getPrimaryViewOfWidth(this.context, r0, r5, r5.getMeasuredWidth());
        if (r6 != null) goto L7;
        TPError r7 = new TPError("Didn't find valid adv.Show Failed");
        r7.setErrorMessage("getPrimaryViewOfWidth == null");
        this.mShowListener.onAdVideoError(r7);
        return;
    L7:
        r0.addView(r6, new FrameLayout.LayoutParams(-1, -1));
        TPNativeAdView r8 = this.mTpNativeAdView;
        if (r8 == null) goto L12;
        r8.setMediaView(r0);
        return;
    L12:
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
        InMobiNative r0 = this.mInMobiNative;
        if (r0 == null) goto L6;
        r0.setListener(null);
        this.mInMobiNative.setVideoEventListener(null);
        this.mInMobiNative.destroy();
        this.mInMobiNative = null;
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ArrayList<String> getDownloadImgUrls() {
        this.downloadImgUrls.clear();
        if (TextUtils.isEmpty(this.mTpNativeAdView.getIconImageUrl()) == true) goto L6;
        this.downloadImgUrls.add(this.mTpNativeAdView.getIconImageUrl());
    L6:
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
        InMobiNative r0 = this.mInMobiNative;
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
        return this.mTpNativeAdView;
    }

    public void onAdViewClicked() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    public void onAdViewExpanded() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdShown();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r2, ArrayList<View> r3) {
        View.OnClickListener r4 = new AnonymousClass1(this);
        Iterator<View> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().setOnClickListener(r4);
        goto L4
    }
}
