package com.applovin.adview;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.fb;
import com.applovin.impl.sdk.t;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinIncentivizedInterstitial {
    private final fb a;

    public AppLovinIncentivizedInterstitial(Context r1) {
        this(AppLovinSdk.getInstance(r1));
    }

    public AppLovinIncentivizedInterstitial(AppLovinSdk r2) {
        this(null, r2);
    }

    public AppLovinIncentivizedInterstitial(String r1, AppLovinSdk r2) {
        if (r2 == null) goto L7;
        this.a = createIncentivizedAdController(r1, r2);
        return;
    L7:
        throw new IllegalArgumentException("No sdk specified");
    }

    public static AppLovinIncentivizedInterstitial create(Context r0) {
        return create(AppLovinSdk.getInstance(r0));
    }

    public static AppLovinIncentivizedInterstitial create(AppLovinSdk r1) {
        return create(null, r1);
    }

    public static AppLovinIncentivizedInterstitial create(String r1, AppLovinSdk r2) {
        return new AppLovinIncentivizedInterstitial(r1, r2);
    }

    protected fb createIncentivizedAdController(String r2, AppLovinSdk r3) {
        return new fb(r2, r3);
    }

    public String getZoneId() {
        return this.a.c();
    }

    public boolean isAdReadyToDisplay() {
        return this.a.d();
    }

    public void preload(AppLovinAdLoadListener r3) {
        if (r3 != null) goto L4;
        t.i("AppLovinIncentivizedInterstitial", "AppLovinAdLoadListener was null when preloading incentivized interstitials; using a listener is highly recommended.");
    L4:
        this.a.b(r3);
    }

    public void setExtraInfo(@NonNull String r2, @Nullable Object r3) {
        if (r2 == null) goto L6;
        this.a.a(r2, r3);
        return;
    L6:
        throw new IllegalArgumentException("No key specified");
    }

    public void show(Context r2) {
        show(r2, null, null);
    }

    public void show(Context r2, AppLovinAdRewardListener r3) {
        show(r2, r3, null);
    }

    public void show(Context r2, AppLovinAdRewardListener r3, AppLovinAdVideoPlaybackListener r4) {
        show(r2, r3, r4, null);
    }

    public void show(Context r7, AppLovinAdRewardListener r8, AppLovinAdVideoPlaybackListener r9, AppLovinAdDisplayListener r10) {
        show(r7, r8, r9, r10, null);
    }

    public void show(Context r8, AppLovinAdRewardListener r9, AppLovinAdVideoPlaybackListener r10, AppLovinAdDisplayListener r11, AppLovinAdClickListener r12) {
        show(null, r8, r9, r10, r11, r12);
    }

    public void show(AppLovinAd r9, Context r10, AppLovinAdRewardListener r11, AppLovinAdVideoPlaybackListener r12, AppLovinAdDisplayListener r13, AppLovinAdClickListener r14) {
        this.a.a(r9, r10, null, r11, r12, r13, r14);
    }

    public void show(AppLovinAd r11, ViewGroup r12, Lifecycle r13, Context r14, AppLovinAdRewardListener r15, AppLovinAdVideoPlaybackListener r16, AppLovinAdDisplayListener r17, AppLovinAdClickListener r18) {
        this.a.b(r11, r12, r13, r14, r15, r16, r17, r18);
    }

    public String toString() {
        return "AppLovinIncentivizedInterstitial{zoneId='" + getZoneId() + "', isAdReadyToDisplay=" + isAdReadyToDisplay() + '}';
    }
}
