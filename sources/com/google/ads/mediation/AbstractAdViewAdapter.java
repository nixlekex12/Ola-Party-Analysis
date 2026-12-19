package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.util.client.zzf;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener;
import com.google.android.gms.ads.mediation.zza;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter, OnImmersiveModeUpdatedListener, zza {
    private AdLoader adLoader;

    @NonNull
    protected AdView mAdView;

    @NonNull
    protected InterstitialAd mInterstitialAd;

    public AbstractAdViewAdapter() {
    }

    AdRequest buildAdRequest(Context r4, MediationAdRequest r5, Bundle r6, Bundle r7) {
        AdRequest.Builder r0 = new AdRequest.Builder();
        Set<String> r1 = r5.getKeywords();
        if (r1 == null) goto L9;
        Iterator<String> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L9;
        r0.addKeyword(r2.next());
    L9:
        if (r5.isTesting() == false) goto L12;
        zzay.zzb();
        r0.zza(zzf.zzz(r4));
    L12:
        if (r5.taggedForChildDirectedTreatment() == (-1)) goto L18;
        boolean r3 = true;
        if (r5.taggedForChildDirectedTreatment() == 1) goto L17;
        r3 = false;
    L17:
        r0.zzc(r3);
    L18:
        r0.zzb(r5.isDesignedForFamilies());
        r0.addNetworkExtrasBundle(AdMobAdapter.class, buildExtrasBundle(r6, r7));
        return r0.build();
    }

    @NonNull
    protected abstract Bundle buildExtrasBundle(@NonNull Bundle r1, @NonNull Bundle r2);

    @NonNull
    public String getAdUnitId(@NonNull Bundle r2) {
        return r2.getString("pubid");
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.mAdView;
    }

    @VisibleForTesting
    InterstitialAd getInterstitialAd() {
        return this.mInterstitialAd;
    }

    @Override // com.google.android.gms.ads.mediation.zza
    @Nullable
    public zzdq getVideoController() {
        AdView r0 = this.mAdView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zza().zza();
    }

    @VisibleForTesting
    AdLoader.Builder newAdLoader(Context r2, String r3) {
        return new AdLoader.Builder(r2, r3);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        AdView r0 = this.mAdView;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mAdView = null;
    L6:
        if (this.mInterstitialAd == null) goto L9;
        this.mInterstitialAd = null;
    L9:
        if (this.adLoader == null) goto L12;
        this.adLoader = null;
        return;
    }

    @Override // com.google.android.gms.ads.mediation.OnImmersiveModeUpdatedListener
    public void onImmersiveModeUpdated(boolean r2) {
        InterstitialAd r0 = this.mInterstitialAd;
        if (r0 == null) goto L6;
        r0.setImmersiveMode(r2);
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        AdView r0 = this.mAdView;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        AdView r0 = this.mAdView;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull Context r4, @NonNull MediationBannerListener r5, @NonNull Bundle r6, @NonNull AdSize r7, @NonNull MediationAdRequest r8, @NonNull Bundle r9) {
        AdView r0 = new AdView(r4);
        this.mAdView = r0;
        r0.setAdSize(new AdSize(r7.getWidth(), r7.getHeight()));
        this.mAdView.setAdUnitId(getAdUnitId(r6));
        this.mAdView.setAdListener(new b(this, r5));
        this.mAdView.loadAd(buildAdRequest(r4, r8, r9, r6));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@NonNull Context r2, @NonNull MediationInterstitialListener r3, @NonNull Bundle r4, @NonNull MediationAdRequest r5, @NonNull Bundle r6) {
        InterstitialAd.load(r2, getAdUnitId(r4), buildAdRequest(r2, r5, r6, r4), new c(this, r3));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(@NonNull Context r6, @NonNull MediationNativeListener r7, @NonNull Bundle r8, @NonNull NativeMediationAdRequest r9, @NonNull Bundle r10) {
        e r0 = new e(this, r7);
        AdLoader.Builder r11 = newAdLoader(r6, r8.getString("pubid")).withAdListener(r0);
        r11.zzc(r9.getNativeAdOptions());
        r11.withNativeAdOptions(r9.getNativeAdRequestOptions());
        if (r9.isUnifiedNativeAdRequested() == false) goto L6;
        r11.zzb(r0);
    L6:
        if (r9.zzb() == false) goto L15;
        Iterator r1 = r9.zza().keySet().iterator();
    L9:
        if (r1.hasNext() == false) goto L15;
        String r2 = (String) r1.next();
        if (true == ((Boolean) r9.zza().get(r2)).booleanValue()) goto L13;
        e r3 = null;
    L14:
        r11.zza(r2, r0, r3);
        goto L9
    L13:
        r3 = r0;
    L15:
        AdLoader r12 = r11.build();
        this.adLoader = r12;
        r12.loadAd(buildAdRequest(r6, r9, r10, r8));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        InterstitialAd r0 = this.mInterstitialAd;
        if (r0 == null) goto L6;
        r0.show(null);
        return;
    }
}
