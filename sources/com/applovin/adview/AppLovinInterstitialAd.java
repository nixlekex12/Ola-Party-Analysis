package com.applovin.adview;

import android.content.Context;
import com.applovin.impl.ob;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinInterstitialAd {
    public AppLovinInterstitialAd() {
    }

    public static AppLovinInterstitialAdDialog create(AppLovinSdk r1, Context r2) {
        if (r1 == null) goto L9;
        if (r2 == null) goto L7;
        return new ob(r1, r2);
    L7:
        throw new IllegalArgumentException("No context specified");
    L9:
        throw new IllegalArgumentException("No sdk specified");
    }

    public String toString() {
        return "AppLovinInterstitialAd{}";
    }
}
