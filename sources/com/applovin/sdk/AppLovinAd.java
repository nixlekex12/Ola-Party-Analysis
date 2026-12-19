package com.applovin.sdk;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinAd {
    @Deprecated
    long getAdIdNumber();

    @Deprecated
    String getAdValue(String r1);

    @Deprecated
    String getAdValue(String r1, String r2);

    AppLovinAdSize getSize();

    AppLovinAdType getType();

    String getZoneId();

    @Deprecated
    boolean isVideoAd();
}
