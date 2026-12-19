package com.tradplus.ads.google;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerNativeAd extends TPBaseAd {
    private int isRender;
    private AdManagerAdView mAdManagerAdView;
    private Context mContext;
    private MediaView mMediaView;
    private NativeAd mNativeAd;
    private NativeAdView mNativeAdView;
    private TPNativeAdView mTpNativeAdView;
    private VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;

    public AdManagerNativeAd(Context r3, NativeAd r4, int r5) {
        this.videoLifecycleCallbacks = new AnonymousClass1(this);
        this.mContext = r3;
        this.mNativeAd = r4;
        this.isRender = r5;
        this.mNativeAdView = new NativeAdView(r3);
        this.mTpNativeAdView = new TPNativeAdView();
        List<NativeAd.Image> r6 = this.mNativeAd.getImages();
        MediaContent r7 = this.mNativeAd.getMediaContent();
        if (r7 == null) goto L8;
        float r8 = r7.getAspectRatio();
        Log.i("aspectRatio", "aspectRatio: " + r8);
        this.mTpNativeAdView.setAspectRatio(r8);
        MediaView r9 = new MediaView(r3);
        this.mMediaView = r9;
        r9.setMediaContent(r7);
        if (r7.hasVideoContent() == false) goto L7;
        r7.getVideoController().setVideoLifecycleCallbacks(this.videoLifecycleCallbacks);
    L7:
        this.mTpNativeAdView.setMediaView(this.mMediaView);
    L16:
        NativeAd.Image r10 = this.mNativeAd.getIcon();
        if (r10 == null) goto L24;
        Drawable r11 = r10.getDrawable();
        Uri r12 = r10.getUri();
        if (r11 == null) goto L21;
        this.mTpNativeAdView.setIconImage(r11);
    L26:
        String r13 = this.mNativeAd.getHeadline();
        if (TextUtils.isEmpty(r13) == true) goto L29;
        this.mTpNativeAdView.setTitle(r13);
    L29:
        String r14 = this.mNativeAd.getBody();
        if (TextUtils.isEmpty(r14) == true) goto L32;
        this.mTpNativeAdView.setSubTitle(r14);
    L32:
        String r15 = this.mNativeAd.getCallToAction();
        if (TextUtils.isEmpty(r15) == true) goto L35;
        this.mTpNativeAdView.setCallToAction(r15);
    L35:
        String r16 = this.mNativeAd.getAdvertiser();
        if (TextUtils.isEmpty(r16) == true) goto L38;
        this.mTpNativeAdView.setAdvertiserName(r16);
    L38:
        Double r17 = this.mNativeAd.getStarRating();
        Log.i("StarRating", "GAM StarRating: " + r17);
        if (r17 == null) goto L42;
        this.mTpNativeAdView.setStarRating(r17);
        return;
    L42:
        return;
    L21:
        if (r12 == null) goto L23;
        this.mTpNativeAdView.setIconImageUrl(r12.toString());
        goto L26
    L23:
        String r18 = "icon == null";
    L25:
        Log.i("GAMNative", r18);
        goto L26
    L24:
        r18 = "icon: " + r10;
        goto L25
    L8:
        if (r6 == null) goto L16;
        if (r6.size() <= 0) goto L16;
        NativeAd.Image r19 = r6.get(0);
        if (r19 == null) goto L16;
        Drawable r20 = r19.getDrawable();
        if (r20 == null) goto L16;
        this.mTpNativeAdView.setMainImage(r20);
        goto L16
    }

    public AdManagerNativeAd(AdManagerAdView r2, int r3) {
        this.videoLifecycleCallbacks = new AnonymousClass1(this);
        this.mAdManagerAdView = r2;
        this.isRender = r3;
    }

    static /* synthetic */ TPShowAdapterListener access$000(AdManagerNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$100(AdManagerNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$200(AdManagerNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$300(AdManagerNativeAd r0) {
        return r0.mShowListener;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public void clean() {
        NativeAdView r0 = this.mNativeAdView;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public ViewGroup getCustomAdContainer() {
        return this.mNativeAdView;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public List<View> getMediaViews() {
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public int getNativeAdType() {
        if (this.isRender != 0) goto L6;
        return 0;
    L6:
        return 1;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        NativeAd r0 = this.mNativeAd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        AdManagerAdView r1 = this.mAdManagerAdView;
        if (r1 == null) goto L8;
        return r1;
    L8:
        return null;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public View getRenderView() {
        return this.mAdManagerAdView;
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

    public void onAdViewClosed() {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdClosed();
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
        View r4 = r2.findViewWithTag("tp_image");
        if (this.mTpNativeAdView.getMediaView() == null) goto L5;
        this.mNativeAdView.setMediaView((MediaView) this.mTpNativeAdView.getMediaView());
    L7:
        View r5 = r2.findViewWithTag("tp_icon");
        if (r5 == null) goto L10;
        this.mNativeAdView.setIconView(r5);
    L10:
        View r6 = r2.findViewWithTag("tp_title");
        if (r6 == null) goto L13;
        this.mNativeAdView.setHeadlineView(r6);
    L13:
        View r7 = r2.findViewWithTag("tp_subtitle");
        if (r7 == null) goto L16;
        this.mNativeAdView.setBodyView(r7);
    L16:
        View r8 = r2.findViewWithTag("tp_action");
        if (r8 == null) goto L19;
        this.mNativeAdView.setCallToActionView(r8);
    L19:
        this.mNativeAdView.setNativeAd(this.mNativeAd);
        return;
    L5:
        if (r4 == null) goto L7;
        this.mNativeAdView.setImageView(r4);
        goto L7
    }
}
