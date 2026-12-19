package com.applovin.mediation.nativeAds;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdLoader {
    private final MaxNativeAdLoaderImpl a;

    public MaxNativeAdLoader(String r2, Context r3) {
        this(r2, AppLovinSdk.getInstance(r3), r3);
    }

    public MaxNativeAdLoader(String r3, AppLovinSdk r4, Context r5) {
        com.applovin.impl.mediation.ads.a.logApiCall("MaxNativeAdLoader", "MaxNativeAdLoader(adUnitId=" + r3 + ", sdk=" + r4 + ")");
        if (r3 == null) goto L17;
        if (TextUtils.isEmpty(r3) == true) goto L15;
        if (r4 == null) goto L13;
        if (r5 == null) goto L11;
        this.a = new MaxNativeAdLoaderImpl(r3, r4.a());
        return;
    L11:
        throw new IllegalArgumentException("No context specified");
    L13:
        throw new IllegalArgumentException("No sdk specified");
    L15:
        throw new IllegalArgumentException("Empty ad unit ID specified");
    L17:
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void a(List<View> r3, ViewGroup r4, MaxAd r5) {
        this.a.logApiCall("a()");
        this.a.registerClickableViews(r3, r4, r5);
    }

    public void b(MaxAd r3) {
        this.a.logApiCall("b()");
        this.a.handleNativeAdViewRendered(r3);
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    public void destroy(MaxAd r4) {
        this.a.logApiCall("destroy(nativeAd=" + r4 + ")");
        this.a.destroy(r4);
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public String getPlacement() {
        this.a.logApiCall("getPlacement()");
        return this.a.getPlacement();
    }

    public void loadAd() {
        loadAd(null);
    }

    public void loadAd(MaxNativeAdView r4) {
        this.a.logApiCall("loadAd(adView=" + r4 + ")");
        this.a.loadAd(r4);
    }

    public boolean render(MaxNativeAdView r4, MaxAd r5) {
        this.a.logApiCall("render(adView=" + r4 + ", ad=" + r5 + ")");
        return this.a.render(r4, r5);
    }

    public void setAdReviewListener(MaxAdReviewListener r4) {
        this.a.logApiCall("setAdReviewListener(listener=" + r4 + ")");
        this.a.setAdReviewListener(r4);
    }

    public void setCustomData(String r4) {
        this.a.logApiCall("setCustomData(value=" + r4 + ")");
        this.a.setCustomData(r4);
    }

    public void setExtraParameter(String r4, String r5) {
        this.a.logApiCall("setExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setExtraParameter(r4, r5);
    }

    public void setLocalExtraParameter(String r4, Object r5) {
        this.a.logApiCall("setLocalExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setLocalExtraParameter(r4, r5);
    }

    public void setNativeAdListener(MaxNativeAdListener r4) {
        this.a.logApiCall("setNativeAdListener(listener=" + r4 + ")");
        this.a.setNativeAdListener(r4);
    }

    public void setPlacement(String r4) {
        this.a.logApiCall("setPlacement(placement=" + r4 + ")");
        this.a.setPlacement(r4);
    }

    public void setRevenueListener(MaxAdRevenueListener r4) {
        this.a.logApiCall("setRevenueListener(listener=" + r4 + ")");
        this.a.setRevenueListener(r4);
    }
}
