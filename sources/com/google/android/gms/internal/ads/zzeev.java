package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeev {
    private long zza;
    private int zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private final Object zzf;
    private final Object zzg;
    private final Object zzh;
    private final Object zzi;
    private final Object zzj;

    public zzeev() {
        this.zzf = new Object();
        this.zzg = new Object();
        this.zzh = new Object();
        this.zzi = new Object();
        this.zzj = new Object();
    }

    public final int zza() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        int r1 = this.zzb;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzb() {
        monitor-enter(this);
        Object r0 = this.zzj;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        long r1 = this.zze;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r1;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzc() {
        monitor-enter(this);
        Object r0 = this.zzi;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        long r1 = this.zzd;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r1;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzd() {
        monitor-enter(this);
        Object r0 = this.zzf;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        long r1 = this.zza;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return r1;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final long zze() {
        Object r0 = this.zzh;
        monitor-enter(r0);
        long r1 = this.zzc;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzf(long r2) {
        monitor-enter(this);
        Object r0 = this.zzj;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        this.zze = r2;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzg(long r2) {
        monitor-enter(this);
        Object r0 = this.zzi;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        this.zzd = r2;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzh(long r2) {
        monitor-enter(this);
        Object r0 = this.zzf;     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        this.zza = r2;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final void zzi(int r2) {
        Object r0 = this.zzg;
        monitor-enter(r0);
        this.zzb = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzj(long r2) {
        Object r0 = this.zzh;
        monitor-enter(r0);
        this.zzc = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
