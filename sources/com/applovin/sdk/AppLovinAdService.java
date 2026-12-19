package com.applovin.sdk;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinAdService {
    void collectBidToken(AppLovinBidTokenCollectionListener r1);

    String getBidToken();

    void loadNextAd(AppLovinAdSize r1, AppLovinAdLoadListener r2);

    void loadNextAdForAdToken(String r1, AppLovinAdLoadListener r2);

    void loadNextAdForZoneId(String r1, AppLovinAdLoadListener r2);
}
