package com.applovin.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class MaxInterstitialAd implements MaxFullscreenAdImpl.b {
    private static WeakReference b;
    private final MaxFullscreenAdImpl a;

    static {
        b = new WeakReference(null);
    }

    public MaxInterstitialAd(String r2, Context r3) {
        this(r2, AppLovinSdk.getInstance(r3), r3);
    }

    public MaxInterstitialAd(String r10, AppLovinSdk r11, Context r12) {
        a.logApiCall("MaxInterstitialAd", "MaxInterstitialAd(adUnitId=" + r10 + ", sdk=" + r11 + ", context=" + r12 + ")");
        if (r10 == null) goto L20;
        if (TextUtils.isEmpty(r10) == true) goto L18;
        if (r12 == null) goto L16;
        if (r11 == null) goto L14;
        if ((r12 instanceof Activity) == false) goto L11;
        b = new WeakReference((Activity) r12);
    L11:
        this.a = new MaxFullscreenAdImpl(r10.trim(), MaxAdFormat.INTERSTITIAL, this, "MaxInterstitialAd", r11.a(), r12);
        return;
    L14:
        throw new IllegalArgumentException("No sdk specified");
    L16:
        throw new IllegalArgumentException("No context specified");
    L18:
        throw new IllegalArgumentException("Empty ad unit ID specified");
    L20:
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.b
    public Activity getActivity() {
        this.a.logApiCall("getActivity()");
        return (Activity) b.get();
    }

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

    public void setExpirationListener(@Nullable MaxAdExpirationListener r4) {
        this.a.logApiCall("setExpirationListener(listener=" + r4 + ")");
        this.a.setExpirationListener(r4);
    }

    public void setExtraParameter(String r4, String r5) {
        this.a.logApiCall("setExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setExtraParameter(r4, r5);
    }

    public void setListener(MaxAdListener r4) {
        this.a.logApiCall("setListener(listener=" + r4 + ")");
        this.a.setListener(r4);
    }

    public void setLocalExtraParameter(String r4, Object r5) {
        this.a.logApiCall("setLocalExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setLocalExtraParameter(r4, r5);
    }

    public void setRequestListener(MaxAdRequestListener r4) {
        this.a.logApiCall("setRequestListener(listener=" + r4 + ")");
        this.a.setRequestListener(r4);
    }

    public void setRevenueListener(MaxAdRevenueListener r4) {
        this.a.logApiCall("setRevenueListener(listener=" + r4 + ")");
        this.a.setRevenueListener(r4);
    }

    @Deprecated
    public void showAd() {
        showAd(null);
    }

    public void showAd(Activity r2) {
        showAd(null, r2);
    }

    @Deprecated
    public void showAd(ViewGroup r2, Lifecycle r3) {
        showAd(null, r2, r3);
    }

    public void showAd(ViewGroup r2, Lifecycle r3, Activity r4) {
        showAd(null, r2, r3, r4);
    }

    @Deprecated
    public void showAd(String r2) {
        showAd(r2, null);
    }

    public void showAd(String r2, Activity r3) {
        showAd(r2, null, r3);
    }

    @Deprecated
    public void showAd(String r2, ViewGroup r3, Lifecycle r4) {
        showAd(r2, null, r3, r4);
    }

    public void showAd(String r7, ViewGroup r8, Lifecycle r9, Activity r10) {
        showAd(r7, null, r8, r9, r10);
    }

    @Deprecated
    public void showAd(String r4, String r5) {
        this.a.logApiCall("showAd(placement=" + r4 + ", customData=" + r5 + ")");
        zp.b(r5, "MaxInterstitialAd");
        this.a.showAd(r4, r5, getActivity());
    }

    public void showAd(String r4, String r5, Activity r6) {
        this.a.logApiCall("showAd(placement=" + r4 + ", customData=" + r5 + ", activity=" + r6 + ")");
        zp.b(r5, "MaxInterstitialAd");
        this.a.showAd(r4, r5, r6);
    }

    @Deprecated
    public void showAd(String r9, String r10, ViewGroup r11, Lifecycle r12) {
        this.a.logApiCall("showAd(placement=" + r9 + ", customData=" + r10 + ", containerView=" + r11 + ", lifecycle=" + r12 + ")");
        this.a.showAd(r9, r10, r11, r12, getActivity());
    }

    public void showAd(String r9, String r10, ViewGroup r11, Lifecycle r12, Activity r13) {
        this.a.logApiCall("showAd(placement=" + r9 + ", customData=" + r10 + ", containerView=" + r11 + ", lifecycle=" + r12 + ", activity=" + r13 + ")");
        this.a.showAd(r9, r10, r11, r12, r13);
    }

    public String toString() {
        return "" + this.a;
    }
}
