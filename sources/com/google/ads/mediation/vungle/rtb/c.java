package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.f0;
import com.vungle.ads.h0;

/* JADX INFO: loaded from: classes2.dex */
public class c implements MediationInterstitialAd, h0 {

    @NonNull
    private final MediationInterstitialAdConfiguration a;

    @NonNull
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> b;

    @Nullable
    private MediationInterstitialAdCallback c;
    private f0 d;
    private final com.google.ads.mediation.vungle.b f;

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ AdConfig c;
        final /* synthetic */ String d;
        final /* synthetic */ c e;

        a(c r1, Context r2, String r3, AdConfig r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            c r0 = this.e;
            c.d(r0, c.c(r0).c(this.a, this.b, this.c));
            c.a(this.e).setAdListener(this.e);
            c.a(this.e).load(this.d);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            c.b(this.e).onFailure(r3);
        }
    }

    public c(@NonNull MediationInterstitialAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r2, com.google.ads.mediation.vungle.b r3) {
        this.a = r1;
        this.b = r2;
        this.f = r3;
    }

    static /* bridge */ /* synthetic */ f0 a(c r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback b(c r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ com.google.ads.mediation.vungle.b c(c r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ void d(c r0, f0 r1) {
        r0.d = r1;
    }

    public void e() {
        Bundle r0 = this.a.getMediationExtras();
        Bundle r1 = this.a.getServerParameters();
        String r2 = r1.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r2) == false) goto L6;
        AdError r3 = new AdError(101, "Failed to load bidding interstitial ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r3.toString());
        this.b.onFailure(r3);
        return;
    L6:
        String r9 = r1.getString("placementID");
        if (TextUtils.isEmpty(r9) == false) goto L10;
        AdError r4 = new AdError(101, "Failed to load bidding interstitial ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
        return;
    L10:
        String r11 = this.a.getBidResponse();
        AdConfig r10 = this.f.a();
        if (r0.containsKey("adOrientation") == false) goto L13;
        r10.setAdOrientation(r0.getInt("adOrientation", 2));
    L13:
        String r5 = this.a.getWatermark();
        if (TextUtils.isEmpty(r5) == true) goto L16;
        r10.setWatermark(r5);
    L16:
        Context r6 = this.a.getContext();
        com.google.ads.mediation.vungle.c.a().b(r2, r6, new a(this, r6, r9, r10, r11));
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdClicked(@NonNull BaseAd r1) {
        MediationInterstitialAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdEnd(@NonNull BaseAd r1) {
        MediationInterstitialAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdClosed();
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToLoad(@NonNull BaseAd r2, @NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToPlay(@NonNull BaseAd r2, @NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        MediationInterstitialAdCallback r5 = this.c;
        if (r5 == null) goto L6;
        r5.onAdFailedToShow(r4);
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdImpression(@NonNull BaseAd r1) {
        MediationInterstitialAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLeftApplication(@NonNull BaseAd r1) {
        MediationInterstitialAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdLeftApplication();
        return;
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLoaded(@NonNull BaseAd r1) {
        this.c = this.b.onSuccess(this);
    }

    @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdStart(@NonNull BaseAd r1) {
        MediationInterstitialAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdOpened();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(@NonNull Context r4) {
        f0 r0 = this.d;
        if (r0 == null) goto L6;
        r0.play(r4);
        return;
    L6:
        if (this.c == null) goto L10;
        AdError r5 = new AdError(107, "Failed to show bidding rewarded ad from Liftoff Monetize.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r5.toString());
        this.c.onAdFailedToShow(r5);
        return;
    }
}
