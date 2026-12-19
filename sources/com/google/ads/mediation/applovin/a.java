package com.google.ads.mediation.applovin;

import android.content.Context;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public a() {
    }

    b a(AppLovinSdk r1, AppLovinAdSize r2, Context r3) {
        return b.b(r1, r2, r3);
    }

    public AppLovinIncentivizedInterstitial b(AppLovinSdk r1) {
        return AppLovinIncentivizedInterstitial.create(r1);
    }

    public AppLovinIncentivizedInterstitial c(String r1, AppLovinSdk r2) {
        return AppLovinIncentivizedInterstitial.create(r1, r2);
    }

    public AppLovinInterstitialAdDialog d(AppLovinSdk r1, Context r2) {
        return AppLovinInterstitialAd.create(r1, r2);
    }
}
