package com.google.ads.mediation.pangle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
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
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PangleMediationAdapter extends RtbAdapter {
    public static final String TAG = "PangleMediationAdapter";
    private static int k = -1;
    private static int l = -1;
    private final com.google.ads.mediation.pangle.b a;
    private final e b;
    private final com.google.ads.mediation.pangle.a c;
    private final c d;
    private com.google.ads.mediation.pangle.renderer.a f;
    private com.google.ads.mediation.pangle.renderer.b g;
    private com.google.ads.mediation.pangle.renderer.c h;
    private com.google.ads.mediation.pangle.renderer.d i;
    private com.google.ads.mediation.pangle.renderer.e j;

    class a implements BiddingTokenCallback {
        final /* synthetic */ SignalCallbacks a;
        final /* synthetic */ PangleMediationAdapter b;

        a(PangleMediationAdapter r1, SignalCallbacks r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
        public void onBiddingTokenCollected(String r2) {
            this.a.onSuccess(r2);
        }
    }

    class b implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ InitializationCompleteCallback a;
        final /* synthetic */ PangleMediationAdapter b;

        b(PangleMediationAdapter r1, InitializationCompleteCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            this.a.onInitializationSucceeded();
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            this.a.onInitializationFailed(r3.getMessage());
        }
    }

    static {
    }

    public PangleMediationAdapter() {
        this.a = com.google.ads.mediation.pangle.b.a();
        e r0 = new e();
        this.b = r0;
        this.c = new com.google.ads.mediation.pangle.a();
        this.d = new c(r0);
    }

    @VisibleForTesting
    static void a(@PAGConstant.PAGDoNotSellType int r1, e r2) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L10;
        if (r1 == (-1)) goto L10;
        Log.w(TAG, "Invalid CCPA value. Pangle SDK only accepts -1, 0 or 1.");
        return;
    L10:
        if (r2.d() == false) goto L12;
        r2.k(r1);
    L12:
        l = r1;
    }

    @VisibleForTesting
    static void b(@PAGConstant.PAGGDPRConsentType int r1, e r2) {
        if (r1 == 1) goto L10;
        if (r1 == 0) goto L10;
        if (r1 == (-1)) goto L10;
        Log.w(TAG, "Invalid GDPR value. Pangle SDK only accepts -1, 0 or 1.");
        return;
    L10:
        if (r2.d() == false) goto L12;
        r2.l(r1);
    L12:
        k = r1;
    }

    public static int getDoNotSell() {
        return l;
    }

    public static int getGDPRConsent() {
        return k;
    }

    public static void setDoNotSell(@PAGConstant.PAGDoNotSellType int r1) {
        a(r1, new e());
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int r1) {
        b(r1, new e());
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData r4, @NonNull SignalCallbacks r5) {
        Bundle r6 = r4.getNetworkExtras();
        if (r6 != null) goto L5;
    L7:
        this.b.a(new a(this, r5));
        return;
    L5:
        if (r6.containsKey("user_data") == false) goto L7;
        this.b.m(r6.getString("user_data", ""));
        goto L7
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String r0 = this.b.b();
        String[] r1 = r0.split("\\.");
        if (r1.length < 3) goto L9;
        int r2 = Integer.parseInt(r1[0]);
        int r3 = Integer.parseInt(r1[1]);
        int r4 = Integer.parseInt(r1[2]);
        if (r1.length < 4) goto L8;
        r4 = (r4 * 100) + Integer.parseInt(r1[3]);
    L8:
        return new VersionInfo(r2, r3, r4);
    L9:
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        return getVersionInfo("6.1.0.9.0");
    }

    @NonNull
    @VisibleForTesting
    VersionInfo getVersionInfo(String r7) {
        String[] r0 = r7.split("\\.");
        if (r0.length < 4) goto L9;
        int r8 = Integer.parseInt(r0[0]);
        int r1 = Integer.parseInt(r0[1]);
        int r2 = (Integer.parseInt(r0[2]) * 100) + Integer.parseInt(r0[3]);
        if (r0.length < 5) goto L8;
        r2 = (r2 * 100) + Integer.parseInt(r0[4]);
    L8:
        return new VersionInfo(r8, r1, r2);
    L9:
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", new Object[]{r7}));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context r5, @NonNull InitializationCompleteCallback r6, @NonNull List<MediationConfiguration> r7) {
        HashSet r0 = new HashSet();
        Iterator<MediationConfiguration> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        String r1 = r8.next().getServerParameters().getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r1) == true) goto L4;
        r0.add(r1);
        goto L4
    L8:
        int r9 = r0.size();
        if (r9 > 0) goto L12;
        AdError r10 = PangleConstants.a(101, "Missing or invalid App ID.");
        Log.w(TAG, r10.toString());
        r6.onInitializationFailed(r10.toString());
        return;
    L12:
        String r2 = (String) r0.iterator().next();
        if (r9 <= 1) goto L15;
        Log.w(TAG, String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", new Object[]{r0, r2}));
    L15:
        this.d.b(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
        this.a.b(r5, r2, new b(this, r6));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration r7, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r8) {
        com.google.ads.mediation.pangle.renderer.a r9 = this.c.g(r7, r8, this.a, this.b, this.d);
        this.f = r9;
        r9.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration r7, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r8) {
        com.google.ads.mediation.pangle.renderer.b r9 = this.c.h(r7, r8, this.a, this.b, this.d);
        this.g = r9;
        r9.g();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration r7, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r8) {
        com.google.ads.mediation.pangle.renderer.c r9 = this.c.i(r7, r8, this.a, this.b, this.d);
        this.h = r9;
        r9.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration r7, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r8) {
        com.google.ads.mediation.pangle.renderer.d r9 = this.c.j(r7, r8, this.a, this.b, this.d);
        this.i = r9;
        r9.j();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration r7, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r8) {
        com.google.ads.mediation.pangle.renderer.e r9 = this.c.k(r7, r8, this.a, this.b, this.d);
        this.j = r9;
        r9.h();
    }
}
