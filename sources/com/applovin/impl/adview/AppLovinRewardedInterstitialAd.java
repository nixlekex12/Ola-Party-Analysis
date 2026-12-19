package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinRewardedInterstitialAd {
    private final AppLovinIncentivizedInterstitial a;
    private AppLovinAdDisplayListener b;
    private AppLovinAdClickListener c;
    private AppLovinAdVideoPlaybackListener d;

    public AppLovinRewardedInterstitialAd(AppLovinSdk r2) {
        this.a = new AppLovinIncentivizedInterstitial(r2);
    }

    public void setAdClickListener(AppLovinAdClickListener r1) {
        this.c = r1;
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener r1) {
        this.b = r1;
    }

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener r1) {
        this.d = r1;
    }

    public void show(AppLovinAd r8, Context r9, AppLovinAdRewardListener r10) {
        this.a.show(r8, r9, r10, this.d, this.b, this.c);
    }

    public String toString() {
        return "AppLovinRewardedInterstitialAd{}";
    }
}
