package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zziy implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzjb zzb;

    zziy(zzjb r1, long r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzs.zzd().zzf(this.zza);
        this.zzb.zza = null;
    }
}
