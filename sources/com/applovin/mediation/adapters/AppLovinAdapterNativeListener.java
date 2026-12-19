package com.applovin.mediation.adapters;

import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.nativeAds.MaxNativeAd;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdapterNativeListener implements AppLovinNativeAdLoadListener, AppLovinNativeAdEventListener {
    private final MaxNativeAdAdapterListener listener;
    private final MaxAdapterResponseParameters parameters;
    private final AppLovinMediationAdapter parentAdapter;

    public AppLovinAdapterNativeListener(MaxAdapterResponseParameters r1, AppLovinMediationAdapter r2, MaxNativeAdAdapterListener r3) {
        this.parameters = r1;
        this.parentAdapter = r2;
        this.listener = r3;
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener
    public void onNativeAdClicked(AppLovinNativeAd r2) {
        this.parentAdapter.d("Native ad clicked");
        this.listener.onNativeAdClicked();
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
    public void onNativeAdLoadFailed(AppLovinError r4) {
        this.parentAdapter.d("Native ad failed to load with error: " + r4);
        this.listener.onNativeAdLoadFailed(AppLovinMediationAdapter.toMaxError(r4));
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
    public void onNativeAdLoaded(AppLovinNativeAd r6) {
        this.parentAdapter.d("Native ad loaded: " + r6);
        if (StringUtils.isValidString(BundleUtils.getString("template", "", this.parameters.getServerParameters())) == true) goto L5;
    L8:
        ((AppLovinNativeAdImpl) r6).setEventListener(this);
        AppLovinMediationAdapter r0 = this.parentAdapter;
        r0.loadedNativeAd = r6;
        this.listener.onNativeAdLoaded(new AppLovinAdapterNativeAd(r0, new MaxNativeAd.Builder().setAdFormat(MaxAdFormat.NATIVE).setTitle(r6.getTitle()).setAdvertiser(r6.getAdvertiser()).setBody(r6.getBody()).setCallToAction(r6.getCallToAction()).setIcon(new MaxNativeAd.MaxNativeAdImage(r6.getIconUri())).setOptionsView(r6.getOptionsView()).setMediaView(r6.getMediaView()).setMainImage(new MaxNativeAd.MaxNativeAdImage(((AppLovinNativeAdImpl) r6).getMainImageUri())).setMediaContentAspectRatio(r6.getMediaView().getAspectRatio()).setStarRating(r6.getStarRating())), null);
        return;
    L5:
        if (TextUtils.isEmpty(r6.getTitle()) == false) goto L8;
        this.parentAdapter.e("Native ad does not have required assets: " + r6);
        this.listener.onNativeAdLoadFailed(MaxAdapterError.MISSING_REQUIRED_NATIVE_AD_ASSETS);
    }
}
