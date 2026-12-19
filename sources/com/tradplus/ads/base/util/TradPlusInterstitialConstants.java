package com.tradplus.ads.base.util;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TradPlusInterstitialConstants {
    public TradPlusInterstitialConstants() {
    }

    public static boolean isBannerType(String r1) {
        return TextUtils.equals(r1, "banner");
    }

    public static boolean isHeaderBiddingType(int r1) {
        if (r1 != 99) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isInterstitialExt(String r1) {
        if (isRewardType(r1) == false) goto L5;
    L10:
        return true;
    L5:
        if (isInterstitialType(r1) == true) goto L10;
        if (isOfferwallType(r1) == true) goto L10;
        return false;
    }

    public static boolean isInterstitialType(String r1) {
        return TextUtils.equals(r1, "interstitial");
    }

    public static boolean isNativeType(String r1) {
        return TextUtils.equals(r1, "native");
    }

    public static boolean isOfferwallType(String r1) {
        return TextUtils.equals(r1, "offerwall");
    }

    public static boolean isRewardType(String r1) {
        return TextUtils.equals(r1, "interstitial-video");
    }

    public static boolean isSameType(String r0, String r1) {
        return TextUtils.equals(r0, r1);
    }

    public static boolean isSplashType(String r1) {
        return TextUtils.equals(r1, "splash");
    }
}
