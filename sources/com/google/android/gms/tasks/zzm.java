package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zzm implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzn zzb;

    zzm(zzn r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzn.zzb(this.zzb);
        monitor-enter(r0);
        zzn r1 = this.zzb;     // Catch: Throwable -> L9
        if (zzn.zza(r1) == null) goto L7;
        zzn.zza(r1).onSuccess(this.zza.getResult());     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
