package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdkWithMembers
@KeepName
public final class CustomEventAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {

    @VisibleForTesting
    static final AdError zza = null;

    @Nullable
    @VisibleForTesting
    CustomEventBanner zzb;

    @Nullable
    @VisibleForTesting
    CustomEventInterstitial zzc;

    @Nullable
    @VisibleForTesting
    CustomEventNative zzd;
    private View zze;

    static {
        zza = new AdError(0, "Could not instantiate custom event adapter", "com.google.android.gms.ads");
    }

    public CustomEventAdapter() {
    }

    static /* synthetic */ void zza(CustomEventAdapter r0, View r1) {
        r0.zze = r1;
    }

    @Nullable
    private static Object zzb(Class r3, @Nullable String r4) {
        r4.getClass();
        return r3.cast(Class.forName(r4).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    L5:
        th = move-exception;
        zzm.zzj("Could not instantiate custom event adapter: " + r4 + ". " + th.getMessage());
        return null;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    @NonNull
    public View getBannerView() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        CustomEventBanner r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        CustomEventInterstitial r1 = this.zzc;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        CustomEventNative r2 = this.zzd;
        if (r2 == null) goto L12;
        r2.onDestroy();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        CustomEventBanner r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.onPause();
    L5:
        CustomEventInterstitial r1 = this.zzc;
        if (r1 == null) goto L8;
        r1.onPause();
    L8:
        CustomEventNative r2 = this.zzd;
        if (r2 == null) goto L12;
        r2.onPause();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        CustomEventBanner r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.onResume();
    L5:
        CustomEventInterstitial r1 = this.zzc;
        if (r1 == null) goto L8;
        r1.onResume();
    L8:
        CustomEventNative r2 = this.zzd;
        if (r2 == null) goto L12;
        r2.onResume();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(@NonNull Context r8, @NonNull MediationBannerListener r9, @NonNull Bundle r10, @NonNull AdSize r11, @NonNull MediationAdRequest r12, @Nullable Bundle r13) {
        CustomEventBanner r0 = (CustomEventBanner) zzb(CustomEventBanner.class, r10.getString("class_name"));
        this.zzb = r0;
        if (r0 != null) goto L6;
        r9.onAdFailedToLoad(this, zza);
        return;
    L6:
        if (r13 != null) goto L8;
        Bundle r14 = null;
    L9:
        CustomEventBanner r1 = this.zzb;
        r1.getClass();
        zza r2 = new zza(this, r9);
        String r3 = r10.getString("parameter");
        r1.requestBannerAd(r8, r2, r3, r11, r12, r14);
        return;
    L8:
        r14 = r13.getBundle(r10.getString("class_name"));
        goto L9
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(@NonNull Context r7, @NonNull MediationInterstitialListener r8, @NonNull Bundle r9, @NonNull MediationAdRequest r10, @Nullable Bundle r11) {
        CustomEventInterstitial r0 = (CustomEventInterstitial) zzb(CustomEventInterstitial.class, r9.getString("class_name"));
        this.zzc = r0;
        if (r0 != null) goto L6;
        r8.onAdFailedToLoad(this, zza);
        return;
    L6:
        if (r11 != null) goto L8;
        Bundle r12 = null;
    L9:
        CustomEventInterstitial r1 = this.zzc;
        r1.getClass();
        zzb r2 = new zzb(this, this, r8);
        String r3 = r9.getString("parameter");
        r1.requestInterstitialAd(r7, r2, r3, r10, r12);
        return;
    L8:
        r12 = r11.getBundle(r9.getString("class_name"));
        goto L9
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(@NonNull Context r7, @NonNull MediationNativeListener r8, @NonNull Bundle r9, @NonNull NativeMediationAdRequest r10, @Nullable Bundle r11) {
        CustomEventNative r0 = (CustomEventNative) zzb(CustomEventNative.class, r9.getString("class_name"));
        this.zzd = r0;
        if (r0 != null) goto L6;
        r8.onAdFailedToLoad(this, zza);
        return;
    L6:
        if (r11 != null) goto L8;
        Bundle r12 = null;
    L9:
        CustomEventNative r1 = this.zzd;
        r1.getClass();
        zzc r2 = new zzc(this, r8);
        String r3 = r9.getString("parameter");
        r1.requestNativeAd(r7, r2, r3, r10, r12);
        return;
    L8:
        r12 = r11.getBundle(r9.getString("class_name"));
        goto L9
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        CustomEventInterstitial r0 = this.zzc;
        if (r0 == null) goto L6;
        r0.showInterstitial();
        return;
    }
}
