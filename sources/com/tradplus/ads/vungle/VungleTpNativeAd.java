package com.tradplus.ads.vungle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.common.util.DeviceUtils;
import com.vungle.ads.NativeAd;
import com.vungle.ads.g;
import com.vungle.ads.internal.ui.view.MediaView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VungleTpNativeAd extends TPBaseAd {
    private g mBannerAd;
    private int mIsRender;
    private NativeAd mNaitveAd;
    private RelativeLayout mRelativeLayout;
    private TPNativeAdView mTPNativeAdView;
    private FrameLayout mVungleAdContainer;

    public VungleTpNativeAd(Context r2, NativeAd r3, int r4) {
        this.mIsRender = r4;
        this.mNaitveAd = r3;
        this.mTPNativeAdView = new TPNativeAdView();
        this.mVungleAdContainer = new FrameLayout(r2);
        String r5 = r3.getAdBodyText();
        if (TextUtils.isEmpty(r5) == true) goto L5;
        this.mTPNativeAdView.setSubTitle(r5);
    L5:
        String r6 = r3.getAdCallToActionText();
        if (TextUtils.isEmpty(r6) == true) goto L8;
        this.mTPNativeAdView.setCallToAction(r6);
    L8:
        String r7 = r3.getAdTitle();
        if (TextUtils.isEmpty(r7) == true) goto L11;
        this.mTPNativeAdView.setTitle(r7);
    L11:
        String r8 = r3.getAdSponsoredText();
        if (TextUtils.isEmpty(r8) == true) goto L14;
        this.mTPNativeAdView.setSponsoredLabel(r8);
    L14:
        Double r9 = r3.getAdStarRating();
        this.mTPNativeAdView.setStarRating(r9);
        ImageView r10 = new ImageView(r2);
        this.mTPNativeAdView.setIconView(r10);
        MediaView r11 = new MediaView(r2);
        this.mTPNativeAdView.setMediaView(r11);
    }

    public VungleTpNativeAd(Context r3, g r4, int r5) {
        this.mBannerAd = r4;
        this.mIsRender = r5;
        RelativeLayout r6 = new RelativeLayout(r3);
        this.mRelativeLayout = r6;
        r6.setLayoutParams(new RelativeLayout.LayoutParams(-1, DeviceUtils.dip2px(r3, 250.0f)));
        this.mRelativeLayout.setGravity(17);
        this.mRelativeLayout.addView(r4.getBannerView());
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
        g r0 = this.mBannerAd;
        if (r0 != null) goto L5;
    L7:
        NativeAd r1 = this.mNaitveAd;
        if (r1 == null) goto L11;
        r1.unregisterView();
        this.mNaitveAd = null;
        return;
    L11:
        return;
    L5:
        if (this.mRelativeLayout == null) goto L7;
        r0.finishAd();
        this.mRelativeLayout.removeAllViews();
        goto L7
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        if (this.mIsRender == 0) goto L5;
        return null;
    L5:
        return this.mVungleAdContainer;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        if (this.mIsRender != 0) goto L6;
        return 0;
    L6:
        return 1;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        g r0 = this.mBannerAd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        NativeAd r1 = this.mNaitveAd;
        if (r1 == null) goto L8;
        return r1;
    L8:
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        RelativeLayout r0 = this.mRelativeLayout;
        if (r0 == null) goto L5;
        return r0;
    L5:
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

    public void onAdClosed() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClosed();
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
    public void registerClickAfterRender(ViewGroup r4, ArrayList<View> r5) {
        TPNativeAdView r6 = this.mTPNativeAdView;
        ImageView r0 = null;
        if (r6 == null) goto L7;
        View r7 = r6.getMediaView();
        if (r7 == null) goto L7;
        MediaView r8 = (MediaView) r7;
    L8:
        TPNativeAdView r1 = this.mTPNativeAdView;
        if (r1 == null) goto L14;
        View r2 = r1.getIconView();
        if (r2 == null) goto L14;
        r0 = (ImageView) r2;
    L14:
        if (this.mNaitveAd == null) goto L19;
        if (r8 == null) goto L20;
        if (r0 == null) goto L21;
        Log.i("VungleNative", "registerClickAfterRender: ");
        this.mNaitveAd.registerViewForInteraction(this.mVungleAdContainer, r8, r0, r5);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L7:
        r8 = null;
        goto L8
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void registerClickView(ViewGroup r1, ArrayList<View> r2) {
    }
}
