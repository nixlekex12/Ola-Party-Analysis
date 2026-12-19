package com.tradplus.ads.fpangolin;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ToutiaoNativeAd extends TPBaseAd {
    private PAGNativeAd mPAGNativeAd;
    private PAGNativeAdData mPAGNativeAdData;
    private TPNativeAdView mTPNativeAdView;
    private int onAdShow;

    public ToutiaoNativeAd(PAGNativeAd r1, PAGNativeAdData r2) {
        this.mPAGNativeAd = r1;
        this.mPAGNativeAdData = r2;
        initViewData(r2);
    }

    static /* synthetic */ TPShowAdapterListener access$000(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$100(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$200(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$300(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$400(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$500(ToutiaoNativeAd r0) {
        return r0.mShowListener;
    }

    private void initViewData(PAGNativeAdData r3) {
        this.mTPNativeAdView = new TPNativeAdView();
        String r0 = r3.getTitle();
        if (r0 == null) goto L5;
        this.mTPNativeAdView.setTitle(r0);
    L5:
        ImageView r1 = (ImageView) r3.getAdLogoView();
        if (r1 == null) goto L8;
        this.mTPNativeAdView.setAdChoiceImage(r1.getDrawable());
    L8:
        String r2 = r3.getDescription();
        if (r2 == null) goto L11;
        this.mTPNativeAdView.setSubTitle(r2);
    L11:
        String r4 = r3.getButtonText();
        if (r4 == null) goto L14;
        this.mTPNativeAdView.setCallToAction(r4);
    L14:
        PAGImageItem r5 = r3.getIcon();
        if (r5 == null) goto L20;
        String r6 = r5.getImageUrl();
        if (r6 == null) goto L19;
        this.mTPNativeAdView.setIconImageUrl(r6);
    L22:
        PAGMediaView r7 = r3.getMediaView();
        if (r7 == null) goto L26;
        this.mTPNativeAdView.setMediaView(r7);
        return;
    L26:
        return;
    L19:
        String r8 = "imageUrl == null";
    L21:
        Log.i("PangleNative", r8);
        goto L22
    L20:
        r8 = "icon == null";
        goto L21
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
        this.downloadImgUrls.clear();
        if (TextUtils.isEmpty(this.mTPNativeAdView.getIconImageUrl()) == true) goto L6;
        this.downloadImgUrls.add(this.mTPNativeAdView.getIconImageUrl());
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
        PAGNativeAd r0 = this.mPAGNativeAd;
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
        return this.mTPNativeAdView;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r7, ArrayList<View> r8) {
        PAGNativeAd r0 = this.mPAGNativeAd;
        if (r0 == null) goto L6;
        r0.registerViewForInteraction(r7, r8, r8, null, new AnonymousClass1(this));
        return;
    }
}
