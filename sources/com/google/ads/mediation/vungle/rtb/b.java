package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.g;
import com.vungle.ads.n;
import com.vungle.mediation.VungleInterstitialAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class b implements MediationBannerAd, n {
    private final MediationBannerAdConfiguration a;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b;
    private MediationBannerAdCallback c;
    private g d;
    private RelativeLayout f;
    private final com.google.ads.mediation.vungle.b g;

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ AdSize c;
        final /* synthetic */ BannerAdSize d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ b g;

        a(b r1, Context r2, String r3, AdSize r4, BannerAdSize r5, String r6, String r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            b.b(this.g, this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            b.a(this.g).onFailure(r3);
        }
    }

    public b(@NonNull MediationBannerAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2, com.google.ads.mediation.vungle.b r3) {
        this.a = r1;
        this.b = r2;
        this.g = r3;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback a(b r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ void b(b r0, Context r1, String r2, AdSize r3, BannerAdSize r4, String r5, String r6) {
        r0.d(r1, r2, r3, r4, r5, r6);
    }

    private void c() {
        View r0 = this.d.getBannerView();
        if (r0 != null) goto L6;
        AdError r1 = new AdError(106, "Vungle SDK returned a successful load callback, but getBannerView() returned null.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r1.toString());
        this.b.onFailure(r1);
        return;
    L6:
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, -2);
        r2.addRule(14, -1);
        r2.addRule(15, -1);
        r0.setLayoutParams(r2);
        this.f.addView(r0);
        this.c = this.b.onSuccess(this);
    }

    private void d(Context r3, String r4, AdSize r5, BannerAdSize r6, String r7, String r8) {
        this.f = new RelativeLayout(r3);
        int r0 = r5.getHeightInPixels(r3);
        if (r0 > 0) goto L5;
        r0 = Math.round(r6.getHeight() * r3.getResources().getDisplayMetrics().density);
    L5:
        this.f.setLayoutParams(new RelativeLayout.LayoutParams(r5.getWidthInPixels(r3), r0));
        g r9 = this.g.b(r3, r4, r6);
        this.d = r9;
        r9.setAdListener(this);
        if (TextUtils.isEmpty(r8) == true) goto L8;
        this.d.getAdConfig().setWatermark(r8);
    L8:
        this.d.load(r7);
    }

    public void e() {
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.e(VungleMediationAdapter.TAG, r2.getMessage());
        this.b.onFailure(r2);
        return;
    L6:
        String r8 = r0.getString("placementID");
        if (TextUtils.isEmpty(r8) == false) goto L10;
        AdError r3 = new AdError(101, "Failed to load bidding banner ad from Liftoff Monetize. Missing or Invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.e(VungleMediationAdapter.TAG, r3.getMessage());
        this.b.onFailure(r3);
        return;
    L10:
        Context r4 = this.a.getContext();
        AdSize r9 = this.a.getAdSize();
        BannerAdSize r10 = VungleInterstitialAdapter.getVungleBannerAdSizeFromGoogleAdSize(r4, r9);
        if (r10 != null) goto L14;
        AdError r5 = new AdError(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, String.format("The requested banner size: %s is not supported by Vungle SDK.", new Object[]{r9}), "com.google.ads.mediation.vungle");
        Log.e(VungleMediationAdapter.TAG, r5.getMessage());
        this.b.onFailure(r5);
        return;
    L14:
        com.google.ads.mediation.vungle.c.a().b(r1, r4, new a(this, r4, r8, r9, r10, this.a.getBidResponse(), this.a.getWatermark()));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    @NonNull
    public View getView() {
        return this.f;
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdClicked(@NonNull BaseAd r1) {
        MediationBannerAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        this.c.onAdOpened();
        return;
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdEnd(@NonNull BaseAd r1) {
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdFailedToLoad(@NonNull BaseAd r2, @NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdFailedToPlay(@NonNull BaseAd r1, @NonNull VungleError r2) {
        AdError r3 = VungleMediationAdapter.getAdError(r2);
        Log.w(VungleMediationAdapter.TAG, r3.toString());
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdImpression(@NonNull BaseAd r1) {
        MediationBannerAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdLeftApplication(@NonNull BaseAd r1) {
        MediationBannerAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdLeftApplication();
        return;
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdLoaded(@NonNull BaseAd r1) {
        c();
    }

    @Override // com.vungle.ads.n, com.vungle.ads.r
    public void onAdStart(@NonNull BaseAd r1) {
    }
}
