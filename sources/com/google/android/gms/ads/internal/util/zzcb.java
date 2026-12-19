package com.google.android.gms.ads.internal.util;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcb {
    private long zza;
    private long zzb;
    private final Object zzc;

    public zzcb(long r3) {
        this.zzb = Long.MIN_VALUE;
        this.zzc = new Object();
        this.zza = r3;
    }

    public final void zza(long r2) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        this.zza = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zzb() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();     // Catch: Throwable -> L13
        if ((this.zzb + this.zza) <= r1) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L9:
        this.zzb = r1;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return true;
    L13:
        th = move-exception;
        throw th;
    }
}
