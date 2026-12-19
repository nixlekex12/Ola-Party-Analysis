package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzk implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzl zzb;

    zzk(zzl r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzl.zzb(this.zzb);
        monitor-enter(r0);
        zzl r1 = this.zzb;     // Catch: Throwable -> L9
        if (zzl.zza(r1) == null) goto L7;
        zzl.zza(r1).onFailure((Exception) Preconditions.checkNotNull(this.zza.getException()));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
