package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmj {
    private final zzmi zza;
    private final zzmh zzb;
    private final zzer zzc;
    private final zzdc zzd;
    private int zze;

    @Nullable
    private Object zzf;
    private final Looper zzg;
    private final int zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public zzmj(zzmh r1, zzmi r2, zzdc r3, int r4, zzer r5, Looper r6) {
        this.zzb = r1;
        this.zza = r2;
        this.zzd = r3;
        this.zzg = r6;
        this.zzc = r5;
        this.zzh = r4;
    }

    public final int zza() {
        return this.zze;
    }

    public final Looper zzb() {
        return this.zzg;
    }

    public final zzmi zzc() {
        return this.zza;
    }

    public final zzmj zzd() {
        zzeq.zzf(!this.zzi);
        this.zzi = true;
        this.zzb.zzm(this);
        return this;
    }

    public final zzmj zze(@Nullable Object r2) {
        zzeq.zzf(!this.zzi);
        this.zzf = r2;
        return this;
    }

    public final zzmj zzf(int r2) {
        zzeq.zzf(!this.zzi);
        this.zze = r2;
        return this;
    }

    @Nullable
    public final Object zzg() {
        return this.zzf;
    }

    public final synchronized void zzh(boolean r2) {
        monitor-enter(this);
        this.zzj = r2 | this.zzj;     // Catch: Throwable -> L6
        this.zzk = true;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzi(long r6) throws InterruptedException, TimeoutException {
        monitor-enter(this);
        zzeq.zzf(this.zzi);     // Catch: Throwable -> L18
        if (this.zzg.getThread() == Thread.currentThread()) goto L6;
        boolean r0 = true;
    L7:
        zzeq.zzf(r0);     // Catch: Throwable -> L18
        long r1 = SystemClock.elapsedRealtime() + r6;     // Catch: Throwable -> L18
    L9:
        if (this.zzk == true) goto L15;
        if (r6 <= 0) goto L14;
        wait(r6);     // Catch: Throwable -> L18
        r6 = r1 - SystemClock.elapsedRealtime();     // Catch: Throwable -> L18
        goto L9
    L14:
        throw new TimeoutException("Message delivery timed out.");     // Catch: Throwable -> L18
    L15:
        boolean r7 = this.zzj;     // Catch: Throwable -> L18
        monitor-exit(this);
        return r7;
    L6:
        r0 = false;
    L18:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zzj() {
        monitor-enter(this);
        monitor-exit(this);
        return false;
    }
}
