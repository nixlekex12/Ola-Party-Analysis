package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzelv extends zzbta {
    private final zzeho zza;

    /* synthetic */ zzelv(zzelw r1, zzeho r2, zzelu r3) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zze(String r3) throws RemoteException {
        ((zzejh) this.zza.zzc).zzi(0, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        ((zzejh) this.zza.zzc).zzh(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbtb
    public final void zzg() throws RemoteException {
        ((zzejh) this.zza.zzc).zzo();
    }
}
