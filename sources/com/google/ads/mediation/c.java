package com.google.ads.mediation;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class c extends InterstitialAdLoadCallback {

    @VisibleForTesting
    final AbstractAdViewAdapter a;

    @VisibleForTesting
    final MediationInterstitialListener b;

    public c(AbstractAdViewAdapter r1, MediationInterstitialListener r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError r3) {
        this.b.onAdFailedToLoad(this.a, r3);
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final /* bridge */ /* synthetic */ void onAdLoaded(InterstitialAd r4) {
        AbstractAdViewAdapter r0 = this.a;
        InterstitialAd r5 = r4;
        r0.mInterstitialAd = r5;
        r5.setFullScreenContentCallback(new d(r0, this.b));
        this.b.onAdLoaded(this.a);
    }
}
