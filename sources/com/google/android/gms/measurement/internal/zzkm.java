package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzkm implements Runnable {
    final long zza;
    final long zzb;
    final /* synthetic */ zzkn zzc;

    zzkm(zzkn r1, long r2, long r4) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzs.zzaA().zzp(new zzkl(this));
    }
}
