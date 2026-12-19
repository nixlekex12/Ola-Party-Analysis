package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbx {
    private final Object zza;
    private volatile long zzb;
    private volatile int zzc;

    private zzcbx() {
        this.zza = new Object();
        this.zzc = 1;
        this.zzb = 0;
    }

    /* synthetic */ zzcbx(zzcbw r3) {
        this.zza = new Object();
        this.zzc = 1;
        this.zzb = 0;
    }

    public final void zza() {
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        Object r2 = this.zza;
        monitor-enter(r2);
    L24:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc != 3) goto L9;
        long r5 = this.zzb;     // Catch: Throwable -> L24
        zzbeg r3 = zzbep.zzgg;     // Catch: Throwable -> L24
        if ((r5 + ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).longValue()) > r0) goto L9;
        this.zzc = 1;     // Catch: Throwable -> L24
    L9:
        monitor-exit(r2);     // Catch: Throwable -> L24
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        Object r4 = this.zza;
        monitor-enter(r4);
    L21:
        th = move-exception;
        throw th;
    L13:
        if (this.zzc == 2) goto L16;
        monitor-exit(r4);     // Catch: Throwable -> L21
        return;
    L16:
        this.zzc = 3;     // Catch: Throwable -> L21
        if (this.zzc != 3) goto L19;
        this.zzb = r1;     // Catch: Throwable -> L21
    L19:
        monitor-exit(r4);     // Catch: Throwable -> L21
    }
}
