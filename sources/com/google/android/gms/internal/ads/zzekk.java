package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzekk extends zzbsx {
    final /* synthetic */ zzekl zza;
    private final zzeho zzb;

    /* synthetic */ zzekk(zzekl r1, zzeho r2, zzekj r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zze(String r3) throws RemoteException {
        ((zzejh) this.zzb.zzc).zzi(0, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzf(com.google.android.gms.ads.internal.client.zze r2) throws RemoteException {
        ((zzejh) this.zzb.zzc).zzh(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzg(zzbru r2) throws RemoteException {
        zzekl.zzc(this.zza, r2);
        ((zzejh) this.zzb.zzc).zzo();
    }
}
