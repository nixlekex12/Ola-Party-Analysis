package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzedz implements zzgfp {
    final /* synthetic */ zzbxk zza;

    zzedz(zzeea r1, zzbxk r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        this.zza.zze(com.google.android.gms.ads.internal.util.zzbb.zzb(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Ad service can't call client", e);
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r2) {
        ParcelFileDescriptor r3 = (ParcelFileDescriptor) r2;
        this.zza.zzf(r3);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Ad service can't call client", e);
    }
}
