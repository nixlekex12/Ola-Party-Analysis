package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zziw implements Runnable {
    final /* synthetic */ zziu zza;
    final /* synthetic */ zziu zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzjb zze;

    zziw(zzjb r1, zziu r2, zziu r3, long r4, boolean r6) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjb.zzo(this.zze, this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
