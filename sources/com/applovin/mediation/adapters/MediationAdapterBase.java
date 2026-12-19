package com.applovin.mediation.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.mediation.MaxRewardImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.zp;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxNativeAdAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinSdk;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediationAdapterBase implements MaxAdapter, MaxNativeAdAdapter, MaxInterstitialAdViewAdapter, MaxRewardedAdViewAdapter, MaxAppOpenAdapter {
    private boolean alwaysRewardUser;
    private final t mLogger;
    private final k mSdk;
    private final String mTag;
    private final AppLovinSdk mWrappingSdk;
    private MaxReward reward;

    public MediationAdapterBase(AppLovinSdk r1) {
        this.mWrappingSdk = r1;
        k r2 = r1.a();
        this.mSdk = r2;
        this.mLogger = r2.L();
        this.mTag = getClass().getSimpleName();
    }

    protected static String mediationTag() {
        return "AppLovinSdk_" + AppLovinSdk.VERSION;
    }

    protected void checkActivities(Context r1, Class<?>... r2) {
    }

    protected void checkExistence(Class<?>... r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.length <= 0) goto L10;
        int r0 = r6.length;
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L11;
        log("Found: " + r6[r1].getName());
        r1 = r1 + 1;
        goto L6
    L11:
        return;
    }

    protected void configureReward(MaxAdapterResponseParameters r4) {
        Bundle r0 = r4.getServerParameters();
        this.alwaysRewardUser = BundleUtils.getBoolean("always_reward_user", r4.isTesting(), r0);
        int r5 = BundleUtils.getInt("amount", 0, r0);
        String r1 = BundleUtils.getString("currency", "", r0);
        log("Creating reward: " + r5 + " " + r1);
        this.reward = MaxRewardImpl.create(r5, r1);
    }

    protected Future<Drawable> createDrawableFuture(final String r3, final Resources r4) {
        return getCachingExecutorService().submit(new AnonymousClass1(this, r3, r4));
    }

    protected void d(String r3) {
        if (t.a() == false) goto L6;
        this.mLogger.a(this.mTag, r3);
        return;
    }

    protected void e(String r3) {
        if (t.a() == false) goto L6;
        this.mLogger.b(this.mTag, r3);
        return;
    }

    protected void e(String r3, Throwable r4) {
        if (t.a() == false) goto L6;
        this.mLogger.a(this.mTag, r3, r4);
        return;
    }

    protected Context getApplicationContext() {
        return k.k();
    }

    protected ExecutorService getCachingExecutorService() {
        return this.mSdk.l0().b();
    }

    protected MaxReward getReward() {
        MaxReward r0 = this.reward;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return MaxRewardImpl.createDefault();
    }

    String getVersionString(Class r1, String r2) {
        String r3 = zp.b(r1, r2);
        if (r3 != null) goto L5;
        log("Failed to retrieve version string.");
    L5:
        return r3;
    }

    protected AppLovinSdk getWrappingSdk() {
        return this.mWrappingSdk;
    }

    protected void i(String r3) {
        if (t.a() == false) goto L6;
        this.mLogger.d(this.mTag, r3);
        return;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public boolean isBeta() {
        return false;
    }

    public void loadAppOpenAd(@NonNull MaxAdapterResponseParameters r1, @Nullable Activity r2, @NonNull MaxAppOpenAdapterListener r3) {
        d("This adapter (" + getAdapterVersion() + ") does not support app open ads.");
        r3.onAppOpenAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void loadNativeAd(MaxAdapterResponseParameters r1, Activity r2, MaxNativeAdAdapterListener r3) {
        d("This adapter (" + getAdapterVersion() + ") does not support native ads.");
        r3.onNativeAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    protected void log(String r3) {
        if (t.a() == false) goto L6;
        this.mLogger.d(this.mTag, r3);
        return;
    }

    protected void log(String r3, Throwable r4) {
        if (t.a() == false) goto L6;
        this.mLogger.a(this.mTag, r3, r4);
        return;
    }

    protected boolean shouldAlwaysRewardUser() {
        return this.alwaysRewardUser;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldCollectSignalsOnUiThread() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldInitializeOnUiThread() {
        return null;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldLoadAdsOnUiThread(MaxAdFormat r1) {
        return null;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    @Nullable
    public Boolean shouldShowAdsOnUiThread(MaxAdFormat r1) {
        return null;
    }

    public void showAppOpenAd(@NonNull MaxAdapterResponseParameters r1, @Nullable Activity r2, @NonNull MaxAppOpenAdapterListener r3) {
        d("This adapter (" + getAdapterVersion() + ") does not support app open ads.");
        r3.onAppOpenAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void showInterstitialAd(MaxAdapterResponseParameters r1, ViewGroup r2, Lifecycle r3, Activity r4, MaxInterstitialAdapterListener r5) {
        d("This adapter (" + getAdapterVersion() + ") does not support interstitial ad view ads.");
        r5.onInterstitialAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    public void showRewardedAd(MaxAdapterResponseParameters r1, ViewGroup r2, Lifecycle r3, Activity r4, MaxRewardedAdapterListener r5) {
        d("This adapter (" + getAdapterVersion() + ") does not support rewarded ad view ads.");
        r5.onRewardedAdDisplayFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    protected void userError(String r2) {
        userError(r2, null);
    }

    protected void userError(String r2, Throwable r3) {
        t.c(this.mTag, r2, r3);
    }

    protected void w(String r3) {
        if (t.a() == false) goto L6;
        this.mLogger.k(this.mTag, r3);
        return;
    }
}
