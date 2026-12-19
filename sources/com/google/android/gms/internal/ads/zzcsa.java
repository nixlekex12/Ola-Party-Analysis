package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcsa extends zzbcf {
    private final zzcrz zza;
    private final com.google.android.gms.ads.internal.client.zzbu zzb;
    private final zzfcr zzc;
    private boolean zzd;
    private final zzdvc zze;

    public zzcsa(zzcrz r3, com.google.android.gms.ads.internal.client.zzbu r4, zzfcr r5, zzdvc r6) {
        zzbeg r0 = zzbep.zzaH;
        this.zzd = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue();
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zze = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final com.google.android.gms.ads.internal.client.zzbu zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzdn zzf() {
        zzbeg r0 = zzbep.zzgW;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        return null;
    L7:
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzg(boolean r1) {
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzh(com.google.android.gms.ads.internal.client.zzdg r3) {
        Preconditions.checkMainThread("setOnPaidEventListener must be called on the main UI thread.");
        if (this.zzc == null) goto L14;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Error in making CSI ping for reporting paid event callback", e);
    L10:
        this.zzc.zzn(r3);
        return;
    L5:
        if (r3.zzf() == true) goto L10;
        this.zze.zze();     // Catch: RemoteException -> L8
        goto L10
    }

    @Override // com.google.android.gms.internal.ads.zzbcg
    public final void zzi(IObjectWrapper r3, zzbcn r4) {
        this.zzc.zzp(r4);     // Catch: RemoteException -> L4
        this.zza.zzd((Activity) ObjectWrapper.unwrap(r3), r4, this.zzd);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
    }
}
