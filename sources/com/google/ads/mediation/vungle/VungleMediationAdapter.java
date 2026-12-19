package com.google.ads.mediation.vungle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.vungle.rtb.e;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.w0;
import com.vungle.ads.y0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class VungleMediationAdapter extends RtbAdapter implements MediationRewardedAd, y0 {
    public static final String TAG = "VungleMediationAdapter";
    private AdConfig adConfig;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback;
    private MediationRewardedAdCallback mediationRewardedAdCallback;
    private w0 rewardedAd;
    private com.google.ads.mediation.vungle.rtb.a rtbAppOpenAd;
    private com.google.ads.mediation.vungle.rtb.b rtbBannerAd;
    private com.google.ads.mediation.vungle.rtb.c rtbInterstitialAd;
    private com.google.ads.mediation.vungle.rtb.d rtbNativeAd;
    private e rtbRewardedAd;
    private e rtbRewardedInterstitialAd;
    private String userId;
    private final com.google.ads.mediation.vungle.b vungleFactory;
    private com.google.ads.mediation.vungle.waterfall.a waterfallAppOpenAd;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ InitializationCompleteCallback a;
        final /* synthetic */ VungleMediationAdapter b;

        a(VungleMediationAdapter r1, InitializationCompleteCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            this.a.onInitializationSucceeded();
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            this.a.onInitializationFailed(r3.toString());
        }
    }

    class b implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ VungleMediationAdapter c;

        b(VungleMediationAdapter r1, Context r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            VungleMediationAdapter r0 = this.c;
            VungleMediationAdapter.f(r0, VungleMediationAdapter.e(r0).e(this.a, this.b, VungleMediationAdapter.a(this.c)));
            VungleMediationAdapter.c(this.c).setAdListener(this.c);
            if (TextUtils.isEmpty(VungleMediationAdapter.d(this.c)) == true) goto L5;
            VungleMediationAdapter.c(this.c).setUserId(VungleMediationAdapter.d(this.c));
        L5:
            VungleMediationAdapter.c(this.c).load(null);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            VungleMediationAdapter.b(this.c).onFailure(r3);
        }
    }

    public static class c implements RewardItem {
        private final String a;
        private final int b;

        public c(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public int getAmount() {
            return this.b;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        @NonNull
        public String getType() {
            return this.a;
        }
    }

    static {
    }

    public VungleMediationAdapter() {
        this.vungleFactory = new com.google.ads.mediation.vungle.b();
    }

    @VisibleForTesting
    VungleMediationAdapter(com.google.ads.mediation.vungle.b r1) {
        this.vungleFactory = r1;
    }

    static /* bridge */ /* synthetic */ AdConfig a(VungleMediationAdapter r0) {
        return r0.adConfig;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback b(VungleMediationAdapter r0) {
        return r0.mediationAdLoadCallback;
    }

    static /* bridge */ /* synthetic */ w0 c(VungleMediationAdapter r0) {
        return r0.rewardedAd;
    }

    static /* bridge */ /* synthetic */ String d(VungleMediationAdapter r0) {
        return r0.userId;
    }

    static /* bridge */ /* synthetic */ com.google.ads.mediation.vungle.b e(VungleMediationAdapter r0) {
        return r0.vungleFactory;
    }

    static /* bridge */ /* synthetic */ void f(VungleMediationAdapter r0, w0 r1) {
        r0.rewardedAd = r1;
    }

    @NonNull
    public static AdError getAdError(@NonNull VungleError r3) {
        return new AdError(r3.getCode(), r3.getErrorMessage(), "com.vungle.ads");
    }

    static String getAdapterVersion() {
        return "7.4.0.0";
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData r4, @NonNull SignalCallbacks r5) {
        String r6 = d.b.a(r4.getContext());
        if (TextUtils.isEmpty(r6) == false) goto L5;
        AdError r7 = new AdError(108, "Liftoff Monetize returned an empty bid token.", "com.google.ads.mediation.vungle");
        Log.w(TAG, r7.toString());
        r5.onFailure(r7);
        return;
    L5:
        r5.onSuccess(r6);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String r0 = d.b.getSdkVersion();
        String[] r1 = r0.split("\\.");
        if (r1.length >= 3) goto L5;
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r1[0]), Integer.parseInt(r1[1]), Integer.parseInt(r1[2]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String r0 = getAdapterVersion();
        String[] r1 = r0.split("\\.");
        if (r1.length >= 4) goto L5;
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r1[0]), Integer.parseInt(r1[1]), (Integer.parseInt(r1[2]) * 100) + Integer.parseInt(r1[3]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context r6, @NonNull InitializationCompleteCallback r7, @NonNull List<MediationConfiguration> r8) {
        if (d.b.isInitialized() == false) goto L6;
        r7.onInitializationSucceeded();
        return;
    L6:
        HashSet r0 = new HashSet();
        Iterator<MediationConfiguration> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L12;
        String r1 = r9.next().getServerParameters().getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r1) == true) goto L8;
        r0.add(r1);
        goto L8
    L12:
        int r10 = r0.size();
        if (r10 > 0) goto L17;
        if (r7 == null) goto L27;
        AdError r11 = new AdError(101, "Missing or Invalid App ID.", "com.google.ads.mediation.vungle");
        Log.w(TAG, r11.toString());
        r7.onInitializationFailed(r11.toString());
        return;
    L27:
        return;
    L17:
        String r2 = (String) r0.iterator().next();
        if (r10 <= 1) goto L20;
        Log.w(TAG, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the Vungle SDK.", new Object[]{HiAnalyticsConstant.HaKey.BI_KEY_APPID, r0, r2}));
    L20:
        com.google.ads.mediation.vungle.c.a().b(r2, r6, new a(this, r7));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.waterfall.a r0 = new com.google.ads.mediation.vungle.waterfall.a(r3, r4, this.vungleFactory);
        this.waterfallAppOpenAd = r0;
        r0.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration r3, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.rtb.d r0 = new com.google.ads.mediation.vungle.rtb.d(r3, r4, this.vungleFactory);
        this.rtbNativeAd = r0;
        r0.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration r7, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r8) {
        this.mediationAdLoadCallback = r8;
        Bundle r0 = r7.getMediationExtras();
        Bundle r1 = r7.getServerParameters();
        if (r0 == null) goto L5;
        this.userId = r0.getString("userId");
    L5:
        String r2 = r1.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r2) == false) goto L9;
        AdError r9 = new AdError(101, "Failed to load waterfall rewarded ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(TAG, r9.toString());
        r8.onFailure(r9);
        return;
    L9:
        String r3 = r1.getString("placementID");
        if (TextUtils.isEmpty(r3) == false) goto L13;
        AdError r10 = new AdError(101, "Failed to load waterfall rewarded ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(TAG, r10.toString());
        r8.onFailure(r10);
        return;
    L13:
        this.adConfig = this.vungleFactory.a();
        if (r0 != null) goto L16;
    L18:
        com.google.ads.mediation.vungle.c.a().c(r7.taggedForChildDirectedTreatment());
        Context r11 = r7.getContext();
        com.google.ads.mediation.vungle.c.a().b(r2, r11, new b(this, r11, r3));
        return;
    L16:
        if (r0.containsKey("adOrientation") == false) goto L18;
        this.adConfig.setAdOrientation(r0.getInt("adOrientation", 2));
        goto L18
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedInterstitialAd(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2) {
        loadRewardedAd(r1, r2);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbAppOpenAd(@NonNull MediationAppOpenAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.rtb.a r0 = new com.google.ads.mediation.vungle.rtb.a(r3, r4, this.vungleFactory);
        this.rtbAppOpenAd = r0;
        r0.h();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.rtb.b r0 = new com.google.ads.mediation.vungle.rtb.b(r3, r4, this.vungleFactory);
        this.rtbBannerAd = r0;
        r0.e();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.rtb.c r0 = new com.google.ads.mediation.vungle.rtb.c(r3, r4, this.vungleFactory);
        this.rtbInterstitialAd = r0;
        r0.e();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration r3, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        com.google.ads.mediation.vungle.rtb.d r0 = new com.google.ads.mediation.vungle.rtb.d(r3, r4, this.vungleFactory);
        this.rtbNativeAd = r0;
        r0.h();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        e r0 = new e(r3, r4, this.vungleFactory);
        this.rtbRewardedAd = r0;
        r0.e();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedInterstitialAd(@NonNull MediationRewardedAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r4) {
        com.google.ads.mediation.vungle.c.a().c(r3.taggedForChildDirectedTreatment());
        e r0 = new e(r3, r4, this.vungleFactory);
        this.rtbRewardedInterstitialAd = r0;
        r0.e();
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdClicked(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.mediationRewardedAdCallback;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdEnd(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.mediationRewardedAdCallback;
        if (r2 == null) goto L6;
        r2.onAdClosed();
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToLoad(@NonNull BaseAd r3, @NonNull VungleError r4) {
        AdError r5 = getAdError(r4);
        Log.w(TAG, "Failed to load waterfall rewarded ad from Liftoff Monetize with error: " + r5.toString());
        MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r6 = this.mediationAdLoadCallback;
        if (r6 == null) goto L6;
        r6.onFailure(r5);
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToPlay(@NonNull BaseAd r3, @NonNull VungleError r4) {
        AdError r5 = getAdError(r4);
        Log.w(TAG, "Failed to play waterfall rewarded ad from Liftoff Monetize with error: " + r5.toString());
        MediationRewardedAdCallback r6 = this.mediationRewardedAdCallback;
        if (r6 == null) goto L6;
        r6.onAdFailedToShow(r5);
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdImpression(@NonNull BaseAd r1) {
        this.mediationRewardedAdCallback.onVideoStart();
        this.mediationRewardedAdCallback.reportAdImpression();
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLeftApplication(@NonNull BaseAd r1) {
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLoaded(@NonNull BaseAd r1) {
        MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2 = this.mediationAdLoadCallback;
        if (r2 == null) goto L6;
        this.mediationRewardedAdCallback = r2.onSuccess(this);
        return;
    }

    @Override // com.vungle.ads.y0
    public void onAdRewarded(@NonNull BaseAd r4) {
        MediationRewardedAdCallback r5 = this.mediationRewardedAdCallback;
        if (r5 == null) goto L6;
        r5.onVideoComplete();
        this.mediationRewardedAdCallback.onUserEarnedReward(new c("vungle", 1));
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdStart(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.mediationRewardedAdCallback;
        if (r2 == null) goto L6;
        r2.onAdOpened();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r4) {
        w0 r0 = this.rewardedAd;
        if (r0 == null) goto L6;
        r0.play(r4);
        return;
    L6:
        if (this.mediationRewardedAdCallback == null) goto L10;
        AdError r5 = new AdError(107, "Failed to show waterfall rewarded ad from Liftoff Monetize.", "com.google.ads.mediation.vungle");
        Log.w(TAG, r5.toString());
        this.mediationRewardedAdCallback.onAdFailedToShow(r5);
        return;
    }
}
