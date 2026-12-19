package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zzi implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzj zzb;

    zzi(zzj r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzj.zzb(this.zzb);
        monitor-enter(r0);
        zzj r1 = this.zzb;     // Catch: Throwable -> L9
        if (zzj.zza(r1) == null) goto L7;
        zzj.zza(r1).onComplete(this.zza);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
