package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;

/* JADX INFO: loaded from: classes3.dex */
final class zzbse implements MediationAdLoadCallback {
    final /* synthetic */ zzbrl zza;
    final /* synthetic */ zzbsg zzb;

    zzbse(zzbsg r1, zzbrl r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(AdError r6) {
        com.google.android.gms.ads.internal.util.client.zzm.zze(zzbsg.zzb(this.zzb).getClass().getCanonicalName() + "failed to load mediation ad: ErrorCode = " + r6.getCode() + ". ErrorMessage = " + r6.getMessage() + ". ErrorDomain = " + r6.getDomain());     // Catch: RemoteException -> L4
        this.zza.zzh(r6.zza());     // Catch: RemoteException -> L4
        this.zza.zzi(r6.getCode(), r6.getMessage());     // Catch: RemoteException -> L4
        this.zza.zzg(r6.getCode());     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(String r3) {
        com.google.android.gms.ads.internal.util.client.zzm.zze(zzbsg.zzb(this.zzb).getClass().getCanonicalName() + "failed to loaded mediation ad: " + r3);     // Catch: RemoteException -> L4
        this.zza.zzi(0, r3);     // Catch: RemoteException -> L4
        this.zza.zzg(0);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final /* bridge */ /* synthetic */ Object onSuccess(Object r2) {
        MediationRewardedAd r3 = (MediationRewardedAd) r2;
        zzbsg.zzS(this.zzb, r3);     // Catch: RemoteException -> L5
        this.zza.zzo();     // Catch: RemoteException -> L5
    L8:
        return new zzbzq(this.zza);
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L8
    }
}
