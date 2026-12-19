package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjx implements Runnable {
    final /* synthetic */ zzeo zza;
    final /* synthetic */ zzka zzb;

    zzjx(zzka r1, zzeo r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzka r0 = this.zzb;
        monitor-enter(r0);
        zzka.zza(this.zzb, false);     // Catch: Throwable -> L9
        if (this.zzb.zza.zzL() == true) goto L7;
        this.zzb.zza.zzs.zzaz().zzc().zza("Connected to remote service");     // Catch: Throwable -> L9
        this.zzb.zza.zzJ(this.zza);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
