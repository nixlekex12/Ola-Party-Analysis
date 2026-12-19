package com.tradplus.ads.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeBannerAd;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import com.tradplus.ads.base.common.TPImageLoader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookNativeAd extends TPBaseAd {
    private AdOptionsView adOptionsView;
    private int isRender;
    private NativeAdLayout mContainer;
    private NativeAd mFacebookNative;
    private NativeBannerAd mFacebookNativeBanner;
    private View mFacebookView;
    private TPNativeAdView mNativeAdView;
    private boolean mSingleIcon;

    public FacebookNativeAd(Context r1, NativeAd r2, boolean r3) {
        this.mFacebookNative = r2;
        this.mSingleIcon = r3;
        initNativeAd(r1);
    }

    public FacebookNativeAd(Context r1, NativeBannerAd r2, boolean r3) {
        this.mFacebookNativeBanner = r2;
        this.mSingleIcon = r3;
        initNativeBannerAd(r1);
    }

    public FacebookNativeAd(View r1, int r2) {
        this.mFacebookView = r1;
        this.isRender = r2;
    }

    private void initNativeAd(Context r8) {
        this.mNativeAdView = new TPNativeAdView();
        this.mContainer = new NativeAdLayout(r8);
        MediaView r0 = new MediaView(r8);
        AdOptionsView r1 = new AdOptionsView(r8, this.mFacebookNative, this.mContainer);
        this.adOptionsView = r1;
        r1.setSingleIcon(this.mSingleIcon);
        this.mNativeAdView.setAdChoiceView(this.adOptionsView);
        String r9 = this.mFacebookNative.getAdCallToAction();
        if (TextUtils.isEmpty(r9) == true) goto L5;
        this.mNativeAdView.setCallToAction(r9);
    L5:
        String r10 = this.mFacebookNative.getAdHeadline();
        if (TextUtils.isEmpty(r10) == true) goto L8;
        this.mNativeAdView.setTitle(r10);
    L8:
        String r11 = this.mFacebookNative.getAdBodyText();
        if (TextUtils.isEmpty(r11) == true) goto L11;
        this.mNativeAdView.setSubTitle(r11);
    L11:
        NativeAdBase.Image r12 = this.mFacebookNative.getAdIcon();
        if (r12 == null) goto L16;
        String r13 = r12.getUrl();
        if (TextUtils.isEmpty(r13) == true) goto L16;
        this.mNativeAdView.setIconImageUrl(r13);
    L16:
        float r14 = this.mFacebookNative.getAspectRatio();
        Log.i("aspectRatio", "aspectRatio: " + r14);
        this.mNativeAdView.setAspectRatio(r14);
        NativeAdBase.Rating r15 = this.mFacebookNative.getAdStarRating();
        Log.i("StarRating", "Meta adStarRating: " + r15);
        if (r15 == null) goto L21;
        double r3 = r15.getValue();
        if (r3 <= 0.0d) goto L21;
        Log.i("StarRating", "Meta starRating: " + r3);
        this.mNativeAdView.setStarRating(Double.valueOf(r3));
    L21:
        String r16 = this.mFacebookNative.getAdvertiserName();
        if (TextUtils.isEmpty(r16) == true) goto L24;
        this.mNativeAdView.setAdvertiserName(r16);
    L24:
        this.mNativeAdView.setMediaView(r0);
    }

    private void initNativeBannerAd(Context r7) {
        this.mNativeAdView = new TPNativeAdView();
        this.mContainer = new NativeAdLayout(r7);
        AdOptionsView r0 = new AdOptionsView(r7, this.mFacebookNativeBanner, this.mContainer);
        this.adOptionsView = r0;
        r0.setSingleIcon(this.mSingleIcon);
        this.mNativeAdView.setAdChoiceView(this.adOptionsView);
        String r8 = this.mFacebookNativeBanner.getAdCallToAction();
        if (TextUtils.isEmpty(r8) == true) goto L5;
        this.mNativeAdView.setCallToAction(r8);
    L5:
        String r9 = this.mFacebookNativeBanner.getAdHeadline();
        if (TextUtils.isEmpty(r9) == true) goto L8;
        this.mNativeAdView.setTitle(r9);
    L8:
        String r10 = this.mFacebookNativeBanner.getAdBodyText();
        if (TextUtils.isEmpty(r10) == true) goto L11;
        this.mNativeAdView.setSubTitle(r10);
    L11:
        String r11 = this.mFacebookNativeBanner.getAdvertiserName();
        if (TextUtils.isEmpty(r11) == true) goto L14;
        this.mNativeAdView.setAdvertiserName(r11);
        this.mNativeAdView.setAdSource(r11);
    L14:
        float r12 = this.mFacebookNativeBanner.getAspectRatio();
        Log.i("aspectRatio", "aspectRatio: " + r12);
        this.mNativeAdView.setAspectRatio(r12);
        NativeAdBase.Rating r13 = this.mFacebookNativeBanner.getAdStarRating();
        Log.i("StarRating", "Meta adStarRating: " + r13);
        if (r13 == null) goto L19;
        double r2 = r13.getValue();
        if (r2 <= 0.0d) goto L19;
        Log.i("StarRating", "Meta starRating: " + r2);
        this.mNativeAdView.setStarRating(Double.valueOf(r2));
    L19:
        NativeAdBase.Image r14 = this.mFacebookNativeBanner.getAdIcon();
        if (r14 == null) goto L24;
        String r15 = r14.getUrl();
        if (TextUtils.isEmpty(r15) == true) goto L24;
        this.mNativeAdView.setIconImageUrl(r15);
    L24:
        TPImageLoader.getInstance().loadImage(null, this.mFacebookNativeBanner.getAdIcon().getUrl());
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
        NativeAd r0 = this.mFacebookNative;
        if (r0 == null) goto L5;
        r0.unregisterView();
        this.mFacebookNative.destroy();
        this.mFacebookNative = null;
    L5:
        NativeBannerAd r1 = this.mFacebookNativeBanner;
        if (r1 == null) goto L8;
        r1.unregisterView();
        this.mFacebookNativeBanner.destroy();
        this.mFacebookNativeBanner = null;
    L8:
        this.mNativeAdView = null;
        this.mContainer = null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return this.mContainer;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ArrayList<String> getDownloadImgUrls() {
        this.downloadImgUrls.clear();
        if (TextUtils.isEmpty(this.mNativeAdView.getIconImageUrl()) == true) goto L6;
        this.downloadImgUrls.add(this.mNativeAdView.getIconImageUrl());
    L6:
        return super.getDownloadImgUrls();
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        Log.i("FacebookNative", "isRender: " + this.isRender);
        if (this.isRender != 1) goto L5;
        return 1;
    L5:
        return 0;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        View r0 = this.mFacebookView;
        if (r0 == null) goto L5;
        return r0;
    L5:
        NativeAd r1 = this.mFacebookNative;
        if (r1 == null) goto L8;
        return r1;
    L8:
        NativeBannerAd r2 = this.mFacebookNativeBanner;
        if (r2 == null) goto L11;
        return r2;
    L11:
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        View r0 = this.mFacebookView;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public TPNativeAdView getTPNativeView() {
        return this.mNativeAdView;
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
    public void registerClickView(ViewGroup r6, ArrayList<View> r7) {
        if (this.mFacebookNativeBanner == null) goto L17;
        View r0 = r6.findViewWithTag("tp_icon");
        FrameLayout r2 = (FrameLayout) r6.findViewWithTag("tp_adchoices");
        if (r2 == null) goto L13;
        AdOptionsView r3 = this.adOptionsView;
        if (r3 == null) goto L13;
        if (r3.getParent() == null) goto L11;
        ((ViewGroup) this.adOptionsView.getParent()).removeView(this.adOptionsView);
    L11:
        r2.removeAllViews();
        r2.addView(this.adOptionsView, 0);
    L13:
        if ((r0 instanceof ImageView) == false) goto L34;
        this.mFacebookNativeBanner.registerViewForInteraction(r6, (ImageView) r0, r7);
        return;
    L34:
        return;
    L17:
        if (this.mFacebookNative == null) goto L35;
        View r1 = r6.findViewWithTag("tp_icon");
        TPNativeAdView r4 = this.mNativeAdView;
        if (r4 != null) goto L21;
    L25:
        FrameLayout r8 = (FrameLayout) r6.findViewWithTag("tp_adchoices");
        if (r8 == null) goto L36;
        AdOptionsView r9 = this.adOptionsView;
        if (r9 != null) goto L30;
        return;
    L30:
        if (r9.getParent() == null) goto L32;
        ((ViewGroup) this.adOptionsView.getParent()).removeView(this.adOptionsView);
    L32:
        r8.removeAllViews();
        r8.addView(this.adOptionsView, 0);
        return;
    L36:
        return;
    L21:
        if ((r4.getMediaView() instanceof MediaView) == false) goto L25;
        if ((r1 instanceof ImageView) == false) goto L25;
        this.mFacebookNative.registerViewForInteraction(r6, (MediaView) this.mNativeAdView.getMediaView(), (ImageView) r1, r7);
        goto L25
    }
}
