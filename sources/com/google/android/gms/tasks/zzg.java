package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zzg implements Runnable {
    final /* synthetic */ zzh zza;

    zzg(zzh r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzh.zzb(this.zza);
        monitor-enter(r0);
        zzh r1 = this.zza;     // Catch: Throwable -> L9
        if (zzh.zza(r1) == null) goto L7;
        zzh.zza(r1).onCanceled();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
