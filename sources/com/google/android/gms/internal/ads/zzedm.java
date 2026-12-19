package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzedm implements zzgfp {
    final /* synthetic */ zzbxn zza;
    final /* synthetic */ zzbxu zzb;

    zzedm(zzedq r1, zzbxn r2, zzbxu r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        this.zza.zze(com.google.android.gms.ads.internal.util.zzbb.zzb(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        ParcelFileDescriptor r4 = (ParcelFileDescriptor) r3;
        zzbeg r0 = zzbep.zzcd;     // Catch: RemoteException -> L9
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        this.zza.zzg(r4, this.zzb);     // Catch: RemoteException -> L9
        return;
    L7:
        this.zza.zzf(r4);     // Catch: RemoteException -> L9
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
    }
}
