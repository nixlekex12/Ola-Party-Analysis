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
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.tradplus.ads.base.adapter.TPShowAdapterListener;
import com.tradplus.ads.base.adapter.nativead.TPNativeAdView;
import com.tradplus.ads.base.bean.TPBaseAd;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleNativeAd extends TPBaseAd {
    private Context mContext;
    private MediaView mMediaView;
    private NativeAd mNativeAd;
    private NativeAdView mNativeAdView;
    private TPNativeAdView mTpNativeAdView;
    private VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;

    public GoogleNativeAd(Context r4, NativeAd r5) {
        this.videoLifecycleCallbacks = new AnonymousClass1(this);
        this.mContext = r4;
        this.mNativeAd = r5;
        this.mNativeAdView = new NativeAdView(r4);
        this.mTpNativeAdView = new TPNativeAdView();
        List<NativeAd.Image> r6 = this.mNativeAd.getImages();
        MediaContent r0 = this.mNativeAd.getMediaContent();
        if (r0 == null) goto L8;
        float r7 = r0.getAspectRatio();
        Log.i("aspectRatio", "aspectRatio: " + r7);
        this.mTpNativeAdView.setAspectRatio(r7);
        this.mMediaView = new MediaView(r4);
        if (r0.hasVideoContent() == false) goto L7;
        r0.getVideoController().setVideoLifecycleCallbacks(this.videoLifecycleCallbacks);
    L7:
        this.mTpNativeAdView.setMediaView(this.mMediaView);
    L16:
        NativeAd.Image r8 = this.mNativeAd.getIcon();
        if (r8 == null) goto L24;
        Drawable r1 = r8.getDrawable();
        Uri r9 = r8.getUri();
        if (r1 == null) goto L21;
        this.mTpNativeAdView.setIconImage(r1);
    L26:
        String r10 = this.mNativeAd.getHeadline();
        if (TextUtils.isEmpty(r10) == true) goto L29;
        this.mTpNativeAdView.setTitle(r10);
    L29:
        String r11 = this.mNativeAd.getBody();
        if (TextUtils.isEmpty(r11) == true) goto L32;
        this.mTpNativeAdView.setSubTitle(r11);
    L32:
        String r12 = this.mNativeAd.getCallToAction();
        if (TextUtils.isEmpty(r12) == true) goto L35;
        this.mTpNativeAdView.setCallToAction(r12);
    L35:
        String r13 = this.mNativeAd.getAdvertiser();
        if (TextUtils.isEmpty(r13) == true) goto L38;
        this.mTpNativeAdView.setAdvertiserName(r13);
    L38:
        Double r14 = this.mNativeAd.getStarRating();
        Log.i("StarRating", "Admob StarRating: " + r14);
        if (r14 == null) goto L42;
        this.mTpNativeAdView.setStarRating(r14);
        return;
    L42:
        return;
    L21:
        if (r9 == null) goto L23;
        this.mTpNativeAdView.setIconImageUrl(r9.toString());
        goto L26
    L23:
        String r15 = "icon == null";
    L25:
        Log.i("AdmobNative", r15);
        goto L26
    L24:
        r15 = "icon: " + r8;
        goto L25
    L8:
        if (r6 == null) goto L16;
        if (r6.size() <= 0) goto L16;
        NativeAd.Image r16 = r6.get(0);
        if (r16 == null) goto L16;
        Drawable r17 = r16.getDrawable();
        if (r17 == null) goto L16;
        this.mTpNativeAdView.setMainImage(r17);
        goto L16
    }

    static /* synthetic */ TPShowAdapterListener access$000(GoogleNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$100(GoogleNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$200(GoogleNativeAd r0) {
        return r0.mShowListener;
    }

    static /* synthetic */ TPShowAdapterListener access$300(GoogleNativeAd r0) {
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
        return 0;
    }

    @Override // com.tradplus.ads.base.bean.TPBaseAd
    public Object getNetworkObj() {
        NativeAd r0 = this.mNativeAd;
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

    public void onAdImpPaid(Map<String, Object> r2) {
        TPShowAdapterListener r0 = this.mShowListener;
        if (r0 == null) goto L6;
        r0.onAdImpPaid(r2);
        return;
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
