package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;

/* JADX INFO: loaded from: classes3.dex */
final class zzbsa implements MediationAdLoadCallback {
    final /* synthetic */ zzbrl zza;
    final /* synthetic */ zzbsg zzb;

    zzbsa(zzbsg r1, zzbrl r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(AdError r6) {
        com.google.android.gms.ads.internal.util.client.zzm.zze(zzbsg.zzb(this.zzb).getClass().getCanonicalName() + "failed to loaded mediation ad: ErrorCode = " + r6.getCode() + ". ErrorMessage = " + r6.getMessage() + ". ErrorDomain = " + r6.getDomain());     // Catch: RemoteException -> L4
        this.zza.zzh(r6.zza());     // Catch: RemoteException -> L4
        this.zza.zzi(r6.getCode(), r6.getMessage());     // Catch: RemoteException -> L4
        this.zza.zzg(r6.getCode());     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(String r4) {
        onFailure(new AdError(0, r4, "undefined"));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final /* bridge */ /* synthetic */ Object onSuccess(Object r2) {
        MediationBannerAd r3 = (MediationBannerAd) r2;
        zzbsg.zzU(this.zzb, r3.getView());     // Catch: RemoteException -> L5
        this.zza.zzo();     // Catch: RemoteException -> L5
    L8:
        return new zzbrw(this.zza);
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L8
    }
}
