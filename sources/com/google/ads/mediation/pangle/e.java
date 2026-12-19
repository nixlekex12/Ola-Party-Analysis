package com.google.ads.mediation.pangle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    public e() {
    }

    void a(BiddingTokenCallback r1) {
        PAGSdk.getBiddingToken(r1);
    }

    String b() {
        return PAGSdk.getSDKVersion();
    }

    public void c(Context r1, PAGConfig r2, PAGSdk.PAGInitCallback r3) {
        PAGSdk.init(r1, r2, r3);
    }

    boolean d() {
        return PAGSdk.isInitSuccess();
    }

    public void e(@NonNull String r1, @NonNull PAGAppOpenRequest r2, @NonNull PAGAppOpenAdLoadListener r3) {
        PAGAppOpenAd.loadAd(r1, r2, r3);
    }

    public void f(String r1, PAGBannerRequest r2, PAGBannerAdLoadListener r3) {
        PAGBannerAd.loadAd(r1, r2, r3);
    }

    public void g(String r1, PAGInterstitialRequest r2, PAGInterstitialAdLoadListener r3) {
        PAGInterstitialAd.loadAd(r1, r2, r3);
    }

    public void h(String r1, PAGNativeRequest r2, PAGNativeAdLoadListener r3) {
        PAGNativeAd.loadAd(r1, r2, r3);
    }

    public void i(String r1, PAGRewardedRequest r2, PAGRewardedAdLoadListener r3) {
        PAGRewardedAd.loadAd(r1, r2, r3);
    }

    void j(@PAGConstant.PAGChildDirectedType int r1) {
        PAGConfig.setChildDirected(r1);
    }

    void k(@PAGConstant.PAGDoNotSellType int r1) {
        PAGConfig.setDoNotSell(r1);
    }

    void l(@PAGConstant.PAGGDPRConsentType int r1) {
        PAGConfig.setGDPRConsent(r1);
    }

    void m(String r1) {
        PAGConfig.setUserData(r1);
    }
}
