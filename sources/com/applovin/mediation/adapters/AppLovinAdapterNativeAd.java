package com.applovin.mediation.adapters;

import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdapterNativeAd extends MaxNativeAd {
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterNativeAd(AppLovinMediationAdapter r1, MaxNativeAd.Builder r2) {
        super(r2);
        this.parentAdapter = r1;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAd
    public boolean prepareForInteraction(List<View> r5, ViewGroup r6) {
        AppLovinMediationAdapter r0 = this.parentAdapter;
        AppLovinNativeAdImpl r1 = (AppLovinNativeAdImpl) r0.loadedNativeAd;
        if (r1 != null) goto L6;
        r0.e("Failed to register native ad views: native ad is null");
        return false;
    L6:
        r0.d("Preparing views for interaction: " + r5 + " with container: " + r6);
        r1.registerViewsForInteraction(r5, r6);
        return true;
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAd
    public void prepareViewForInteraction(MaxNativeAdView r6) {
        AppLovinMediationAdapter r0 = this.parentAdapter;
        AppLovinNativeAdImpl r1 = (AppLovinNativeAdImpl) r0.loadedNativeAd;
        if (r1 != null) goto L6;
        r0.e("Failed to register native ad view for interaction. Native ad is null");
        return;
    L6:
        r0.d("Preparing view for interaction: " + r6);
        ArrayList r2 = new ArrayList(5);
        if (StringUtils.isValidString(getTitle()) == false) goto L12;
        if (r6.getTitleTextView() == null) goto L12;
        this.parentAdapter.d("Adding title TextView: " + r6.getTitleTextView());
        r2.add(r6.getTitleTextView());
    L12:
        if (StringUtils.isValidString(getAdvertiser()) == false) goto L17;
        if (r6.getAdvertiserTextView() == null) goto L17;
        this.parentAdapter.d("Adding advertiser TextView: " + r6.getAdvertiserTextView());
        r2.add(r6.getAdvertiserTextView());
    L17:
        if (StringUtils.isValidString(getBody()) == false) goto L22;
        if (r6.getBodyTextView() == null) goto L22;
        this.parentAdapter.d("Adding body TextView: " + r6.getBodyTextView());
        r2.add(r6.getBodyTextView());
    L22:
        if (StringUtils.isValidString(getCallToAction()) == false) goto L27;
        if (r6.getCallToActionButton() == null) goto L27;
        this.parentAdapter.d("Adding CTA button: " + r6.getCallToActionButton());
        this.parentAdapter.d("CTA button is clickable: " + r6.getCallToActionButton().isClickable());
        this.parentAdapter.d("CTA button is enabled: " + r6.getCallToActionButton().isEnabled());
        this.parentAdapter.d("CTA button has onClickListeners: " + r6.getCallToActionButton().hasOnClickListeners());
        r2.add(r6.getCallToActionButton());
    L27:
        if (getIcon() != null) goto L29;
    L31:
        r1.registerViewsForInteraction(r2, r6);
        return;
    L29:
        if (r6.getIconImageView() == null) goto L31;
        this.parentAdapter.d("Adding icon image view: " + r6.getIconImageView());
        r2.add(r6.getIconImageView());
        goto L31
    }
}
