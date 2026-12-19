package com.applovin.mediation.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.k;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class MaxAppOpenAd {
    private final MaxFullscreenAdImpl a;

    public MaxAppOpenAd(@NonNull String r2, @NonNull Context r3) {
        this(r2, AppLovinSdk.getInstance(r3), r3);
    }

    public MaxAppOpenAd(@NonNull String r2, @NonNull AppLovinSdk r3) {
        this(r2, r3, k.k());
    }

    private MaxAppOpenAd(String r10, AppLovinSdk r11, Context r12) {
        a.logApiCall("MaxAppOpenAd", "MaxAppOpenAd(adUnitId=" + r10 + ", sdk=" + r11 + ", context=" + r12 + ")");
        this.a = new MaxFullscreenAdImpl(r10.trim(), MaxAdFormat.APP_OPEN, null, "MaxAppOpenAd", r11.a(), r12);
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    @NonNull
    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public boolean isReady() {
        boolean r0 = this.a.isReady();
        this.a.logApiCall("isReady() " + r0 + " for ad unit id " + this.a.getAdUnitId());
        return r0;
    }

    public void loadAd() {
        this.a.logApiCall("loadAd()");
        this.a.loadAd();
    }

    public void setAdReviewListener(MaxAdReviewListener r4) {
        this.a.logApiCall("setAdReviewListener(listener=" + r4 + ")");
        this.a.setAdReviewListener(r4);
    }

    public void setExpirationListener(MaxAdExpirationListener r4) {
        this.a.logApiCall("setExpirationListener(listener=" + r4 + ")");
        this.a.setExpirationListener(r4);
    }

    public void setExtraParameter(@NonNull String r4, @Nullable String r5) {
        this.a.logApiCall("setExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setExtraParameter(r4, r5);
    }

    public void setListener(@Nullable MaxAdListener r4) {
        this.a.logApiCall("setListener(listener=" + r4 + ")");
        this.a.setListener(r4);
    }

    public void setLocalExtraParameter(@NonNull String r4, @Nullable Object r5) {
        this.a.logApiCall("setLocalExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setLocalExtraParameter(r4, r5);
    }

    public void setRequestListener(MaxAdRequestListener r4) {
        this.a.logApiCall("setRequestListener(listener=" + r4 + ")");
        this.a.setRequestListener(r4);
    }

    public void setRevenueListener(@Nullable MaxAdRevenueListener r4) {
        this.a.logApiCall("setRevenueListener(listener=" + r4 + ")");
        this.a.setRevenueListener(r4);
    }

    public void showAd() {
        showAd(null);
    }

    public void showAd(@Nullable String r2) {
        showAd(r2, null);
    }

    public void showAd(@Nullable String r4, @Nullable String r5) {
        this.a.logApiCall("showAd(placement=" + r4 + ", customData=" + r5 + ")");
        zp.b(r5, "MaxAppOpenAd");
        this.a.showAd(r4, r5, null);
    }

    @NonNull
    public String toString() {
        return "" + this.a;
    }
}
