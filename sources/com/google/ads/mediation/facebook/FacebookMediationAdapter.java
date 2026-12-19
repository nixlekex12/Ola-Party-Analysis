package com.google.ads.mediation.facebook;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.BidderTokenProvider;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdConfiguration;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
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
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FacebookMediationAdapter extends RtbAdapter {
    public static final String TAG = "FacebookMediationAdapter";
    private com.google.ads.mediation.facebook.rtb.a a;
    private com.google.ads.mediation.facebook.rtb.b b;
    private com.google.ads.mediation.facebook.rtb.c c;
    private d d;
    private e f;
    private final g g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    class a implements b.a {
        final /* synthetic */ InitializationCompleteCallback a;
        final /* synthetic */ FacebookMediationAdapter b;

        a(FacebookMediationAdapter r1, InitializationCompleteCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.ads.mediation.facebook.b.a
        public void a() {
            this.a.onInitializationSucceeded();
        }

        @Override // com.google.ads.mediation.facebook.b.a
        public void b(AdError r2) {
            this.a.onInitializationFailed(r2.getMessage());
        }
    }

    static {
    }

    public FacebookMediationAdapter() {
        this.g = new g();
    }

    @NonNull
    public static AdError getAdError(com.facebook.ads.AdError r3) {
        return new AdError(r3.getErrorCode(), r3.getErrorMessage(), "com.facebook.ads");
    }

    @Nullable
    public static String getPlacementID(@NonNull Bundle r1) {
        String r0 = r1.getString("placement_id");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1.getString("pubid");
    }

    public static void setMixedAudience(@NonNull MediationAdConfiguration r2) {
        if (r2.taggedForChildDirectedTreatment() != 1) goto L6;
        AdSettings.setMixedAudience(true);
        return;
    L6:
        if (r2.taggedForChildDirectedTreatment() != 0) goto L10;
        AdSettings.setMixedAudience(false);
        return;
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(RtbSignalData r1, SignalCallbacks r2) {
        r2.onSuccess(BidderTokenProvider.getBidderToken(r1.getContext()));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String r0 = f.a();
        String[] r1 = r0.split("\\.");
        if (r1.length >= 3) goto L5;
        Log.w(TAG, String.format("Unexpected SDK version format: %s.Returning 0.0.0 for SDK version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r1[0]), Integer.parseInt(r1[1]), Integer.parseInt(r1[2]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String r0 = com.google.ads.mediation.facebook.a.a();
        String[] r1 = r0.split("\\.");
        if (r1.length >= 4) goto L5;
        Log.w(TAG, String.format("Unexpected adapter version format: %s.Returning 0.0.0 for adapter version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r1[0]), Integer.parseInt(r1[1]), (Integer.parseInt(r1[2]) * 100) + Integer.parseInt(r1[3]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context r4, @NonNull InitializationCompleteCallback r5, @NonNull List<MediationConfiguration> r6) {
        ArrayList<String> r0 = new ArrayList();
        Iterator<MediationConfiguration> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        String r1 = getPlacementID(r7.next().getServerParameters());
        if (TextUtils.isEmpty(r1) == true) goto L4;
        r0.add(r1);
        goto L4
    L9:
        if (r0.isEmpty() == false) goto L12;
        r5.onInitializationFailed("Initialization failed. No placement IDs found.");
        return;
    L12:
        b.a().b(r4, r0, new a(this, r5));
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r4) {
        com.google.ads.mediation.facebook.rtb.a r0 = new com.google.ads.mediation.facebook.rtb.a(r3, r4, this.g);
        this.a = r0;
        r0.a();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r4) {
        com.google.ads.mediation.facebook.rtb.b r0 = new com.google.ads.mediation.facebook.rtb.b(r3, r4, this.g);
        this.b = r0;
        r0.a();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration r3, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r4) {
        com.google.ads.mediation.facebook.rtb.c r0 = new com.google.ads.mediation.facebook.rtb.c(r3, r4, this.g);
        this.c = r0;
        r0.f();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r4) {
        d r0 = new d(r3, r4, this.g);
        this.d = r0;
        r0.b();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedInterstitialAd(@NonNull MediationRewardedAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r4) {
        e r0 = new e(r3, r4, this.g);
        this.f = r0;
        r0.b();
    }
}
