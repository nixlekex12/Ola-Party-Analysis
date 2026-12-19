package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzkk implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zzkr zzb;

    zzkk(zzkr r1, long r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkr.zzj(this.zzb, this.zza);
    }
}
