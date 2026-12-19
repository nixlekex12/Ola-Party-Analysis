package com.google.ads.mediation.pangle;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public a() {
    }

    PAGConfig.Builder a() {
        return new PAGConfig.Builder();
    }

    public PAGAppOpenRequest b() {
        return new PAGAppOpenRequest();
    }

    public PAGBannerRequest c(PAGBannerSize r2) {
        return new PAGBannerRequest(r2);
    }

    public PAGInterstitialRequest d() {
        return new PAGInterstitialRequest();
    }

    public PAGNativeRequest e() {
        return new PAGNativeRequest();
    }

    public PAGRewardedRequest f() {
        return new PAGRewardedRequest();
    }

    com.google.ads.mediation.pangle.renderer.a g(@NonNull MediationAppOpenAdConfiguration r9, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r10, @NonNull b r11, @NonNull e r12, @NonNull c r13) {
        return new com.google.ads.mediation.pangle.renderer.a(r9, r10, r11, r12, this, r13);
    }

    com.google.ads.mediation.pangle.renderer.b h(@NonNull MediationBannerAdConfiguration r9, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r10, @NonNull b r11, @NonNull e r12, @NonNull c r13) {
        return new com.google.ads.mediation.pangle.renderer.b(r9, r10, r11, r12, this, r13);
    }

    com.google.ads.mediation.pangle.renderer.c i(@NonNull MediationInterstitialAdConfiguration r9, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r10, @NonNull b r11, e r12, @NonNull c r13) {
        return new com.google.ads.mediation.pangle.renderer.c(r9, r10, r11, r12, this, r13);
    }

    com.google.ads.mediation.pangle.renderer.d j(@NonNull MediationNativeAdConfiguration r9, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r10, @NonNull b r11, e r12, @NonNull c r13) {
        return new com.google.ads.mediation.pangle.renderer.d(r9, r10, r11, r12, this, r13);
    }

    com.google.ads.mediation.pangle.renderer.e k(@NonNull MediationRewardedAdConfiguration r9, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r10, @NonNull b r11, e r12, @NonNull c r13) {
        return new com.google.ads.mediation.pangle.renderer.e(r9, r10, r11, r12, this, r13);
    }
}
