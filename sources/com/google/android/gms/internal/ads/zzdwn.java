package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdwn extends com.google.android.gms.ads.internal.client.zzbg {
    final /* synthetic */ zzdwh zza;
    final /* synthetic */ zzdwo zzb;

    zzdwn(zzdwo r1, zzdwh r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzc() throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zzb(zzdwo.zzd(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzd() throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zzc(zzdwo.zzd(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zze(int r5) throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zzd(zzdwo.zzd(r0), r5);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzf(com.google.android.gms.ads.internal.client.zze r5) throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zzd(zzdwo.zzd(r0), r5.zza);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzg() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzh() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzi() throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zze(zzdwo.zzd(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzj() throws RemoteException {
        zzdwo r0 = this.zzb;
        this.zza.zzg(zzdwo.zzd(r0));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbh
    public final void zzk() {
    }
}
