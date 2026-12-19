package com.applovin.adview;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinAdViewEventListener {
    void adClosedFullscreen(AppLovinAd r1, AppLovinAdView r2);

    void adFailedToDisplay(AppLovinAd r1, AppLovinAdView r2, AppLovinAdViewDisplayErrorCode r3);

    void adLeftApplication(AppLovinAd r1, AppLovinAdView r2);

    void adOpenedFullscreen(AppLovinAd r1, AppLovinAdView r2);
}
