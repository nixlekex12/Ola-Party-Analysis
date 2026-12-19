package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgs {
    private final Clock zza;
    private final Object zzb;
    private volatile long zzc;
    private volatile int zzd;

    public zzfgs(Clock r3) {
        this.zzb = new Object();
        this.zzd = 1;
        this.zzc = 0;
        this.zza = r3;
    }

    private final void zze() {
        long r0 = this.zza.currentTimeMillis();
        Object r2 = this.zzb;
        monitor-enter(r2);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd != 3) goto L9;
        long r3 = this.zzc;     // Catch: Throwable -> L11
        zzbeg r5 = zzbep.zzgg;     // Catch: Throwable -> L11
        if ((r3 + ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue()) > r0) goto L9;
        this.zzd = 1;     // Catch: Throwable -> L11
    L9:
        monitor-exit(r2);     // Catch: Throwable -> L11
    }

    private final void zzf(int r5, int r6) {
        zze();
        Object r0 = this.zzb;
        long r1 = this.zza.currentTimeMillis();
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd == r5) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L8:
        this.zzd = r6;     // Catch: Throwable -> L13
        if (this.zzd != 3) goto L11;
        this.zzc = r1;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    }

    public final void zza() {
        zzf(2, 3);
    }

    public final void zzb(boolean r3) {
        if (r3 == false) goto L6;
        zzf(1, 2);
        return;
    L6:
        zzf(2, 1);
    }

    public final boolean zzc() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        zze();     // Catch: Throwable -> L10
        if (this.zzd != 3) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public final boolean zzd() {
        Object r0 = this.zzb;
        monitor-enter(r0);
        zze();     // Catch: Throwable -> L10
        if (this.zzd != 2) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
    L10:
        th = move-exception;
        throw th;
    }
}
