package com.vungle.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.f0;
import com.vungle.ads.g;
import com.vungle.ads.h0;
import com.vungle.ads.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class VungleInterstitialAdapter extends VungleMediationAdapter implements MediationInterstitialAdapter, MediationBannerAdapter {
    private g bannerAd;
    private RelativeLayout bannerLayout;
    private f0 interstitialAd;
    private MediationBannerListener mediationBannerListener;
    private MediationInterstitialListener mediationInterstitialListener;

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ AdConfig c;
        final /* synthetic */ MediationInterstitialListener d;
        final /* synthetic */ VungleInterstitialAdapter e;

        a(VungleInterstitialAdapter r1, Context r2, String r3, AdConfig r4, MediationInterstitialListener r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            VungleInterstitialAdapter.n(this.e, new f0(this.a, this.b, this.c));
            VungleInterstitialAdapter.i(this.e).setAdListener(new d(this.e, null));
            VungleInterstitialAdapter.i(this.e).load(null);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            this.d.onAdFailedToLoad(this.e, r3);
            Log.w(VungleMediationAdapter.TAG, r3.toString());
        }
    }

    class b implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ AdSize b;
        final /* synthetic */ BannerAdSize c;
        final /* synthetic */ String d;
        final /* synthetic */ VungleInterstitialAdapter e;

        b(VungleInterstitialAdapter r1, Context r2, AdSize r3, BannerAdSize r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            VungleInterstitialAdapter.m(this.e, new RelativeLayout(this.a));
            int r0 = this.b.getHeightInPixels(this.a);
            if (r0 > 0) goto L5;
            r0 = Math.round(this.c.getHeight() * this.a.getResources().getDisplayMetrics().density);
        L5:
            VungleInterstitialAdapter.h(this.e).setLayoutParams(new RelativeLayout.LayoutParams(this.b.getWidthInPixels(this.a), r0));
            VungleInterstitialAdapter.l(this.e, new g(this.a, this.d, this.c));
            VungleInterstitialAdapter.g(this.e).setAdListener(new c(this.e, null));
            VungleInterstitialAdapter.g(this.e).load(null);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            if (VungleInterstitialAdapter.j(this.e) == null) goto L6;
            VungleInterstitialAdapter.j(this.e).onAdFailedToLoad(this.e, r3);
            return;
        }
    }

    private class c implements n {
        final /* synthetic */ VungleInterstitialAdapter a;

        private c(VungleInterstitialAdapter r1) {
            this.a = r1;
        }

        /* synthetic */ c(VungleInterstitialAdapter r1, com.vungle.mediation.a r2) {
            this(r1);
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdClicked(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.j(this.a) == null) goto L6;
            VungleInterstitialAdapter.j(this.a).onAdClicked(this.a);
            VungleInterstitialAdapter.j(this.a).onAdOpened(this.a);
            return;
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdEnd(@NonNull BaseAd r1) {
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdFailedToLoad(@NonNull BaseAd r2, @NonNull VungleError r3) {
            AdError r4 = VungleMediationAdapter.getAdError(r3);
            Log.w(VungleMediationAdapter.TAG, r4.toString());
            if (VungleInterstitialAdapter.j(this.a) == null) goto L6;
            VungleInterstitialAdapter.j(this.a).onAdFailedToLoad(this.a, r4);
            return;
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdFailedToPlay(@NonNull BaseAd r1, @NonNull VungleError r2) {
            AdError r3 = VungleMediationAdapter.getAdError(r2);
            Log.w(VungleMediationAdapter.TAG, r3.toString());
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdImpression(@NonNull BaseAd r1) {
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdLeftApplication(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.j(this.a) == null) goto L6;
            VungleInterstitialAdapter.j(this.a).onAdLeftApplication(this.a);
            return;
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdLoaded(@NonNull BaseAd r1) {
            VungleInterstitialAdapter.o(this.a);
        }

        @Override // com.vungle.ads.n, com.vungle.ads.r
        public void onAdStart(@NonNull BaseAd r1) {
        }
    }

    private class d implements h0 {
        final /* synthetic */ VungleInterstitialAdapter a;

        private d(VungleInterstitialAdapter r1) {
            this.a = r1;
        }

        /* synthetic */ d(VungleInterstitialAdapter r1, com.vungle.mediation.b r2) {
            this(r1);
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdClicked(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdClicked(this.a);
            return;
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdEnd(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdClosed(this.a);
            return;
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdFailedToLoad(@NonNull BaseAd r2, @NonNull VungleError r3) {
            AdError r4 = VungleMediationAdapter.getAdError(r3);
            Log.w(VungleMediationAdapter.TAG, r4.toString());
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdFailedToLoad(this.a, r4);
            return;
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdFailedToPlay(@NonNull BaseAd r1, @NonNull VungleError r2) {
            AdError r3 = VungleMediationAdapter.getAdError(r2);
            Log.w(VungleMediationAdapter.TAG, r3.toString());
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdImpression(@NonNull BaseAd r1) {
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdLeftApplication(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdLeftApplication(this.a);
            return;
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdLoaded(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdLoaded(this.a);
            return;
        }

        @Override // com.vungle.ads.h0, com.vungle.ads.d0, com.vungle.ads.r
        public void onAdStart(@NonNull BaseAd r2) {
            if (VungleInterstitialAdapter.k(this.a) == null) goto L6;
            VungleInterstitialAdapter.k(this.a).onAdOpened(this.a);
            return;
        }
    }

    public VungleInterstitialAdapter() {
    }

    private void createBanner() {
        g r0 = this.bannerAd;
        if (r0 != null) goto L8;
        AdError r1 = new AdError(106, "Try to play banner ad but the Vungle BannerAd instance not created.", "com.google.ads.mediation.vungle");
        MediationBannerListener r2 = this.mediationBannerListener;
        if (r2 == null) goto L18;
        r2.onAdFailedToLoad(this, r1);
        return;
    L18:
        return;
    L8:
        View r3 = r0.getBannerView();
        if (r3 != null) goto L14;
        AdError r4 = new AdError(106, "Vungle SDK returned a successful load callback, but getBannerView() returned null.", "com.google.ads.mediation.vungle");
        MediationBannerListener r5 = this.mediationBannerListener;
        if (r5 == null) goto L19;
        r5.onAdFailedToLoad(this, r4);
        return;
    L19:
        return;
    L14:
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(14, -1);
        r6.addRule(15, -1);
        r3.setLayoutParams(r6);
        this.bannerLayout.addView(r3);
        MediationBannerListener r7 = this.mediationBannerListener;
        if (r7 == null) goto L20;
        r7.onAdLoaded(this);
        return;
    }

    static /* bridge */ /* synthetic */ g g(VungleInterstitialAdapter r0) {
        return r0.bannerAd;
    }

    public static BannerAdSize getVungleBannerAdSizeFromGoogleAdSize(Context r8, AdSize r9) {
        ArrayList r0 = new ArrayList();
        BannerAdSize r2 = BannerAdSize.BANNER_SHORT;
        r0.add(new AdSize(r2.getWidth(), r2.getHeight()));
        BannerAdSize r3 = BannerAdSize.BANNER;
        r0.add(new AdSize(r3.getWidth(), r3.getHeight()));
        BannerAdSize r4 = BannerAdSize.BANNER_LEADERBOARD;
        r0.add(new AdSize(r4.getWidth(), r4.getHeight()));
        BannerAdSize r5 = BannerAdSize.VUNGLE_MREC;
        r0.add(new AdSize(r5.getWidth(), r5.getHeight()));
        AdSize r10 = MediationUtils.findClosestSize(r8, r9, r0);
        if (r10 != null) goto L6;
        return null;
    L6:
        if (r10.getWidth() != r2.getWidth()) goto L11;
        if (r10.getHeight() != r2.getHeight()) goto L11;
        return r2;
    L11:
        if (r10.getWidth() != r3.getWidth()) goto L16;
        if (r10.getHeight() != r3.getHeight()) goto L16;
        return r3;
    L16:
        if (r10.getWidth() != r4.getWidth()) goto L21;
        if (r10.getHeight() != r4.getHeight()) goto L21;
        return r4;
    L21:
        if (r10.getWidth() == r5.getWidth()) goto L23;
    L25:
        return null;
    L23:
        if (r10.getHeight() != r5.getHeight()) goto L25;
        return r5;
    }

    static /* bridge */ /* synthetic */ RelativeLayout h(VungleInterstitialAdapter r0) {
        return r0.bannerLayout;
    }

    static /* bridge */ /* synthetic */ f0 i(VungleInterstitialAdapter r0) {
        return r0.interstitialAd;
    }

    static /* bridge */ /* synthetic */ MediationBannerListener j(VungleInterstitialAdapter r0) {
        return r0.mediationBannerListener;
    }

    static /* bridge */ /* synthetic */ MediationInterstitialListener k(VungleInterstitialAdapter r0) {
        return r0.mediationInterstitialListener;
    }

    static /* bridge */ /* synthetic */ void l(VungleInterstitialAdapter r0, g r1) {
        r0.bannerAd = r1;
    }

    static /* bridge */ /* synthetic */ void m(VungleInterstitialAdapter r0, RelativeLayout r1) {
        r0.bannerLayout = r1;
    }

    static /* bridge */ /* synthetic */ void n(VungleInterstitialAdapter r0, f0 r1) {
        r0.interstitialAd = r1;
    }

    static /* bridge */ /* synthetic */ void o(VungleInterstitialAdapter r0) {
        r0.createBanner();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.bannerLayout;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        if (this.bannerAd == null) goto L6;
        this.bannerLayout.removeAllViews();
        this.bannerAd.finishAd();
        this.bannerAd = null;
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull Context r10, @NonNull MediationBannerListener r11, @NonNull Bundle r12, @NonNull AdSize r13, @NonNull MediationAdRequest r14, @Nullable Bundle r15) {
        this.mediationBannerListener = r11;
        String r16 = r12.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r16) == false) goto L6;
        AdError r17 = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r17.toString());
        r11.onAdFailedToLoad(this, r17);
        return;
    L6:
        com.google.ads.mediation.vungle.c.a().c(r14.taggedForChildDirectedTreatment());
        String r8 = r12.getString("placementID");
        if (TextUtils.isEmpty(r8) == false) goto L10;
        AdError r18 = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r18.toString());
        r11.onAdFailedToLoad(this, r18);
        return;
    L10:
        BannerAdSize r7 = getVungleBannerAdSizeFromGoogleAdSize(r10, r13);
        if (r7 != null) goto L14;
        AdError r19 = new AdError(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "Failed to load waterfall banner ad from Liftoff Monetize. Invalid banner size.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r19.toString());
        r11.onAdFailedToLoad(this, r19);
        return;
    L14:
        com.google.ads.mediation.vungle.c.a().b(r16, r10, new b(this, r10, r13, r7, r8));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@NonNull Context r11, @NonNull MediationInterstitialListener r12, @NonNull Bundle r13, @NonNull MediationAdRequest r14, @Nullable Bundle r15) {
        this.mediationInterstitialListener = r12;
        String r0 = r13.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r0) == false) goto L6;
        AdError r16 = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r16.toString());
        r12.onAdFailedToLoad(this, r16);
        return;
    L6:
        String r7 = r13.getString("placementID");
        if (TextUtils.isEmpty(r7) == false) goto L10;
        AdError r17 = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r17.toString());
        r12.onAdFailedToLoad(this, r17);
        return;
    L10:
        com.google.ads.mediation.vungle.c.a().c(r14.taggedForChildDirectedTreatment());
        AdConfig r8 = new AdConfig();
        if (r15 != null) goto L13;
    L15:
        com.google.ads.mediation.vungle.c.a().b(r0, r11, new a(this, r11, r7, r8, r12));
        return;
    L13:
        if (r15.containsKey("adOrientation") == false) goto L15;
        r8.setAdOrientation(r15.getInt("adOrientation", 2));
        goto L15
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        f0 r0 = this.interstitialAd;
        if (r0 == null) goto L6;
        r0.play(null);
        return;
    }
}
