package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzgc implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzgf zza;
    private final String zzb;

    public zzgc(zzgf r1, String r2) {
        this.zza = r1;
        Preconditions.checkNotNull(r2);
        this.zzb = r2;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread r2, Throwable r3) {
        monitor-enter(this);
        this.zza.zzs.zzaz().zzd().zzb(this.zzb, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
