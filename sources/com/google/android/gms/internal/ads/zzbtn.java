package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzbtn implements MediationAdLoadCallback {
    final /* synthetic */ zzbsy zza;
    final /* synthetic */ zzbrl zzb;

    zzbtn(zzbtr r1, zzbsy r2, zzbrl r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdLoadCallback
    public final void onFailure(AdError r2) {
        this.zza.zzf(r2.zza());     // Catch: RemoteException -> L4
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
    @Nullable
    public final /* bridge */ /* synthetic */ Object onSuccess(Object r4) {
        UnifiedNativeAdMapper r5 = (UnifiedNativeAdMapper) r4;
        if (r5 != null) goto L15;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Adapter incorrectly returned a null ad. The onFailure() callback should be called if an adapter fails to load an ad.");
        this.zza.zze("Adapter returned null.");     // Catch: RemoteException -> L7
        return null;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    L15:
        this.zza.zzg(new zzbsm(r5));     // Catch: RemoteException -> L11
    L14:
        return new zzbts(this.zzb);
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L14
    }
}
