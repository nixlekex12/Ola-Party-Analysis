package com.google.ads.mediation.facebook.rtb;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.ads.Ad;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.ads.mediation.facebook.g;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b implements MediationInterstitialAd, InterstitialAdExtendedListener {
    private final MediationInterstitialAdConfiguration a;
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> b;
    private InterstitialAd c;
    private MediationInterstitialAdCallback d;
    private final AtomicBoolean f;
    private final AtomicBoolean g;
    private final g h;

    public b(MediationInterstitialAdConfiguration r2, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r3, g r4) {
        this.f = new AtomicBoolean();
        this.g = new AtomicBoolean();
        this.a = r2;
        this.b = r3;
        this.h = r4;
    }

    public void a() {
        String r0 = FacebookMediationAdapter.getPlacementID(this.a.getServerParameters());
        if (TextUtils.isEmpty(r0) == false) goto L6;
        AdError r1 = new AdError(101, "Failed to request ad. PlacementID is null or empty. ", "com.google.ads.mediation.facebook");
        Log.e(FacebookMediationAdapter.TAG, r1.getMessage());
        this.b.onFailure(r1);
        return;
    L6:
        FacebookMediationAdapter.setMixedAudience(this.a);
        this.c = this.h.a(this.a.getContext(), r0);
        if (TextUtils.isEmpty(this.a.getWatermark()) == true) goto L9;
        this.c.setExtraHints(new ExtraHints.Builder().mediationData(this.a.getWatermark()).build());
    L9:
        InterstitialAd r2 = this.c;
        r2.loadAd(r2.buildLoadAdConfig().withBid(this.a.getBidResponse()).withAdListener(this).build());
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad r1) {
        MediationInterstitialAdCallback r2 = this.d;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        this.d.onAdLeftApplication();
        return;
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad r1) {
        this.d = this.b.onSuccess(this);
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad r2, com.facebook.ads.AdError r3) {
        AdError r4 = FacebookMediationAdapter.getAdError(r3);
        Log.w(FacebookMediationAdapter.TAG, r4.getMessage());
        if (this.f.get() == false) goto L8;
        MediationInterstitialAdCallback r5 = this.d;
        if (r5 == null) goto L10;
        r5.onAdFailedToShow(r4);
        return;
    L10:
        return;
    L8:
        this.b.onFailure(r4);
    }

    @Override // com.facebook.ads.InterstitialAdExtendedListener
    public void onInterstitialActivityDestroyed() {
        if (this.g.getAndSet(true) == true) goto L8;
        MediationInterstitialAdCallback r0 = this.d;
        if (r0 == null) goto L9;
        r0.onAdClosed();
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public void onInterstitialDismissed(Ad r2) {
        if (this.g.getAndSet(true) == true) goto L8;
        MediationInterstitialAdCallback r3 = this.d;
        if (r3 == null) goto L9;
        r3.onAdClosed();
        return;
    L9:
        return;
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public void onInterstitialDisplayed(Ad r1) {
        MediationInterstitialAdCallback r2 = this.d;
        if (r2 == null) goto L6;
        r2.onAdOpened();
        return;
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad r1) {
        MediationInterstitialAdCallback r2 = this.d;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }

    @Override // com.facebook.ads.RewardedAdListener
    public void onRewardedAdCompleted() {
    }

    @Override // com.facebook.ads.RewardedAdListener
    public void onRewardedAdServerFailed() {
    }

    @Override // com.facebook.ads.RewardedAdListener
    public void onRewardedAdServerSucceeded() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(@NonNull Context r4) {
        this.f.set(true);
        if (this.c.show() == true) goto L8;
        AdError r5 = new AdError(110, "Failed to present interstitial ad.", "com.google.ads.mediation.facebook");
        Log.w(FacebookMediationAdapter.TAG, r5.toString());
        MediationInterstitialAdCallback r0 = this.d;
        if (r0 == null) goto L9;
        r0.onAdFailedToShow(r5);
        return;
    L9:
        return;
    }
}
