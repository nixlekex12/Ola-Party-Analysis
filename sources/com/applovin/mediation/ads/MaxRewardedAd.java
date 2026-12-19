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
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.sdk.AppLovinSdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MaxRewardedAd implements MaxFullscreenAdImpl.b {
    private static final Map b = null;
    private static final Object c = null;
    private static WeakReference d;
    private final MaxFullscreenAdImpl a;

    static {
        b = new HashMap();
        c = new Object();
        d = new WeakReference(null);
    }

    private MaxRewardedAd(String r9, AppLovinSdk r10, Context r11) {
        this.a = new MaxFullscreenAdImpl(r9.trim(), MaxAdFormat.REWARDED, this, "MaxRewardedAd", r10.a(), r11);
    }

    public static MaxRewardedAd getInstance(String r1, Activity r2) {
        return getInstance(r1, AppLovinSdk.getInstance(r2), r2);
    }

    public static MaxRewardedAd getInstance(String r3, AppLovinSdk r4, Context r5) {
        a.logApiCall("MaxRewardedAd", "getInstance(adUnitId=" + r3 + ", sdk=" + r4 + ", context=" + r5 + ")");
        if (r3 == null) goto L30;
        if (TextUtils.isEmpty(r3) == true) goto L28;
        if (r5 == null) goto L26;
        if (r4 == null) goto L24;
        if ((r5 instanceof Activity) == false) goto L11;
        d = new WeakReference((Activity) r5);
    L11:
        Object r0 = c;
        monitor-enter(r0);
        Map r1 = b;     // Catch: Throwable -> L20
        MaxRewardedAd r2 = (MaxRewardedAd) r1.get(r3);     // Catch: Throwable -> L20
        if (r2 == null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r2;
    L17:
        MaxRewardedAd r6 = new MaxRewardedAd(r3, r4, r5);     // Catch: Throwable -> L20
        r1.put(r3, r6);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r6;
    L20:
        th = move-exception;
        throw th;
    L24:
        throw new IllegalArgumentException("No sdk specified");
    L26:
        throw new IllegalArgumentException("No context specified");
    L28:
        throw new IllegalArgumentException("Empty ad unit ID specified");
    L30:
        throw new IllegalArgumentException("No ad unit ID specified");
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        Object r0 = c;
        monitor-enter(r0);
        b.remove(this.a.getAdUnitId());     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.a.destroy();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.b
    public Activity getActivity() {
        this.a.logApiCall("getActivity()");
        return (Activity) d.get();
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

    public void setListener(MaxRewardedAdListener r4) {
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
        zp.b(r5, "MaxRewardedAd");
        this.a.showAd(r4, r5, getActivity());
    }

    public void showAd(String r4, String r5, Activity r6) {
        this.a.logApiCall("showAd(placement=" + r4 + ", customData=" + r5 + ", activity=" + r6 + ")");
        zp.b(r5, "MaxRewardedAd");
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
