package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdLoadCallback;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzboj extends AdManagerInterstitialAd {
    private final Context zza;
    private final com.google.android.gms.ads.internal.client.zzp zzb;
    private final com.google.android.gms.ads.internal.client.zzbu zzc;
    private final String zzd;
    private final zzbrb zze;

    @Nullable
    private AppEventListener zzf;

    @Nullable
    private FullScreenContentCallback zzg;

    @Nullable
    private OnPaidEventListener zzh;

    public zzboj(Context r4, String r5) {
        zzbrb r0 = new zzbrb();
        this.zze = r0;
        this.zza = r4;
        this.zzd = r5;
        this.zzb = com.google.android.gms.ads.internal.client.zzp.zza;
        this.zzc = com.google.android.gms.ads.internal.client.zzay.zza().zze(r4, new com.google.android.gms.ads.internal.client.zzq(), r5, r0);
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    public final String getAdUnitId() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.admanager.AdManagerInterstitialAd
    @Nullable
    public final AppEventListener getAppEventListener() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    @Nullable
    public final FullScreenContentCallback getFullScreenContentCallback() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    @Nullable
    public final OnPaidEventListener getOnPaidEventListener() {
        return this.zzh;
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    @NonNull
    public final ResponseInfo getResponseInfo() {
        com.google.android.gms.ads.internal.client.zzdn r0 = null;
        com.google.android.gms.ads.internal.client.zzbu r1 = this.zzc;     // Catch: RemoteException -> L7
        if (r1 == null) goto L10;
        r0 = r1.zzk();     // Catch: RemoteException -> L7
    L10:
        return ResponseInfo.zzb(r0);
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L10
    }

    @Override // com.google.android.gms.ads.admanager.AdManagerInterstitialAd
    public final void setAppEventListener(@Nullable AppEventListener r3) {
        this.zzf = r3;     // Catch: RemoteException -> L9
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L9
        if (r0 == null) goto L14;
        if (r3 == null) goto L6;
        zzbbb r1 = new zzbbb(r3);     // Catch: RemoteException -> L9
    L7:
        r0.zzG(r1);     // Catch: RemoteException -> L9
        return;
    L6:
        r1 = null;
        goto L7
    L14:
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    public final void setFullScreenContentCallback(@Nullable FullScreenContentCallback r3) {
        this.zzg = r3;     // Catch: RemoteException -> L6
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzJ(new com.google.android.gms.ads.internal.client.zzbb(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    public final void setImmersiveMode(boolean r2) {
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzL(r2);     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    public final void setOnPaidEventListener(@Nullable OnPaidEventListener r3) {
        this.zzh = r3;     // Catch: RemoteException -> L6
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzP(new com.google.android.gms.ads.internal.client.zzfe(r3));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    @Override // com.google.android.gms.ads.interstitial.InterstitialAd
    public final void show(@NonNull Activity r2) {
        if (r2 != null) goto L11;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The activity for show is null, will proceed with show using the context provided when loading the ad.");
    L11:
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L8
        if (r0 == null) goto L13;
        r0.zzW(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L8
        return;
    L13:
        return;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzdx r8, AdLoadCallback r9) {
        com.google.android.gms.ads.internal.client.zzbu r0 = this.zzc;     // Catch: RemoteException -> L6
        if (r0 == null) goto L11;
        r0.zzy(this.zzb.zza(this.zza, r8), new com.google.android.gms.ads.internal.client.zzh(r9, this));     // Catch: RemoteException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        r9.onAdFailedToLoad(new LoadAdError(0, "Internal Error.", "com.google.android.gms.ads", null, null));
    }
}
