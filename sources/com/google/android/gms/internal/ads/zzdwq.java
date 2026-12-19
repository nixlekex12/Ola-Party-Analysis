package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdwq extends zzbzg {
    final /* synthetic */ zzdws zza;

    zzdwq(zzdws r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zze(int r5) throws RemoteException {
        zzdws r0 = this.zza;
        zzdws.zze(r0).zzm(zzdws.zzd(r0), r5);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(com.google.android.gms.ads.internal.client.zze r5) throws RemoteException {
        zzdws r0 = this.zza;
        zzdws.zze(r0).zzm(zzdws.zzd(r0), r5.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg() throws RemoteException {
        zzdws r0 = this.zza;
        zzdws.zze(r0).zzp(zzdws.zzd(r0));
    }
}
