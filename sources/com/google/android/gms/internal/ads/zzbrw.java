package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbrw implements MediationBannerAdCallback, MediationInterstitialAdCallback, MediationNativeAdCallback, MediationAppOpenAdCallback {
    private final zzbrl zza;

    public zzbrw(zzbrl r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdClosed() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdClosed.");
        this.zza.zzf();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationAppOpenAdCallback
    public final void onAdFailedToShow(@NonNull AdError r6) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToShow.");
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mediation ad failed to show: Error Code = " + r6.getCode() + ". Error Message = " + r6.getMessage() + " Error Domain = " + r6.getDomain());
        this.zza.zzk(r6.zza());     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdCallback
    public final void onAdFailedToShow(String r3) {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdFailedToShow.");
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Mediation ad failed to show: ".concat(String.valueOf(r3)));
        this.zza.zzl(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdCallback, com.google.android.gms.ads.mediation.MediationInterstitialAdCallback, com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onAdLeftApplication() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdLeftApplication.");
        this.zza.zzn();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdOpened() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onAdOpened.");
        this.zza.zzp();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoComplete() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onVideoComplete.");
        this.zza.zzu();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoMute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPause() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onVideoPause.");
        this.zza.zzw();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPlay() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called onVideoPlay.");
        this.zza.zzx();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoUnmute() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdClicked() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called reportAdClicked.");
        this.zza.zze();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdImpression() {
        Preconditions.checkMainThread("#008 Must be called on the main UI thread.");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Adapter called reportAdImpression.");
        this.zza.zzm();     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
