package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgb {

    @GuardedBy
    private long zza;

    @GuardedBy
    private long zzb;

    @GuardedBy
    private long zzc;
    private final ThreadLocal zzd;

    public zzgb(long r1) {
        this.zzd = new ThreadLocal();
        zzi(0);
    }

    public static long zzg(long r2) {
        return (r2 * 1000000) / 90000;
    }

    public static long zzh(long r2) {
        return (r2 * 90000) / 1000000;
    }

    public final synchronized long zza(long r6) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (zzj() == true) goto L11;
        long r0 = this.zza;     // Catch: Throwable -> L15
        if (r0 != 9223372036854775806L) goto L10;
        Long r1 = (Long) this.zzd.get();     // Catch: Throwable -> L15
        r1.getClass();
        r0 = r1.longValue();     // Catch: Throwable -> L15
    L10:
        this.zzb = r0 - r6;     // Catch: Throwable -> L15
        notifyAll();     // Catch: Throwable -> L15
    L11:
        this.zzc = r6;     // Catch: Throwable -> L15
        long r7 = r6 + this.zzb;
        monitor-exit(this);
        return r7;
    }

    public final synchronized long zzb(long r9) {
        monitor-enter(this);
        if (r9 != (-9223372036854775807L)) goto L18;
        monitor-exit(this);
        return -9223372036854775807L;
    L18:
        long r2 = this.zzc;     // Catch: Throwable -> L15
        if (r2 == (-9223372036854775807L)) goto L12;
        long r0 = zzh(r2);     // Catch: Throwable -> L15
        long r3 = (4294967296L + r0) / 8589934592L;     // Catch: Throwable -> L15
        long r6 = (((-1) + r3) * 8589934592L) + r9;     // Catch: Throwable -> L15
        r9 = r9 + (r3 * 8589934592L);     // Catch: Throwable -> L15
        long r4 = r9 - r0;     // Catch: Throwable -> L15
        if (Math.abs(r6 - r0) >= Math.abs(r4)) goto L12;
        r9 = r6;
    L12:
        long r10 = zza(zzg(r9));     // Catch: Throwable -> L15
        monitor-exit(this);
        return r10;
    L15:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzc(long r11) {
        monitor-enter(this);
        if (r11 != (-9223372036854775807L)) goto L19;
        monitor-exit(this);
        return -9223372036854775807L;
    L19:
        long r2 = this.zzc;     // Catch: Throwable -> L16
        if (r2 == (-9223372036854775807L)) goto L13;
        long r0 = zzh(r2);     // Catch: Throwable -> L16
        long r4 = r0 / 8589934592L;     // Catch: Throwable -> L16
        Long.signum(r4);
        long r6 = (r4 * 8589934592L) + r11;
        r11 = r11 + ((r4 + 1) * 8589934592L);
        if (r6 < r0) goto L13;
        r11 = r6;
    L13:
        long r12 = zza(zzg(r11));     // Catch: Throwable -> L16
        monitor-exit(this);
        return r12;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzd() {
        monitor-enter(this);
        long r0 = this.zza;     // Catch: Throwable -> L14
        if (r0 == Long.MAX_VALUE) goto L12;
        if (r0 == 9223372036854775806L) goto L12;
        monitor-exit(this);
        return r0;
    L12:
        monitor-exit(this);
        return -9223372036854775807L;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized long zze() {
        monitor-enter(this);
        long r0 = this.zzc;     // Catch: Throwable -> L9
        if (r0 == (-9223372036854775807L)) goto L6;
        long r1 = r0 + this.zzb;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r1;
    L6:
        r1 = zzd();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized long zzf() {
        monitor-enter(this);
        long r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzi(long r6) {
        monitor-enter(this);
        this.zza = r6;     // Catch: Throwable -> L10
        if (r6 != Long.MAX_VALUE) goto L6;
        long r7 = 0;
    L7:
        this.zzb = r7;     // Catch: Throwable -> L10
        this.zzc = -9223372036854775807L;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r7 = -9223372036854775807L;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzj() {
        monitor-enter(this);
        if (this.zzb == (-9223372036854775807L)) goto L9;
        boolean r0 = true;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = false;
    L10:
        th = move-exception;
        throw th;
    }
}
