package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrm implements zzbbg {
    private final ScheduledExecutorService zza;
    private final Clock zzb;

    @Nullable
    private ScheduledFuture zzc;
    private long zzd;
    private long zze;
    private Runnable zzf;
    private boolean zzg;

    public zzcrm(ScheduledExecutorService r3, Clock r4) {
        this.zzd = -1;
        this.zze = -1;
        this.zza = r3;
        this.zzb = r4;
        com.google.android.gms.ads.internal.zzu.zzb().zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbbg
    public final void zza(boolean r1) {
        if (r1 == false) goto L5;
        zzc();
        return;
    L5:
        zzb();
    }

    @VisibleForTesting
    final synchronized void zzb() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.zzg == true) goto L14;
        ScheduledFuture r0 = this.zzc;     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
    L10:
        this.zze = -1;     // Catch: Throwable -> L16
    L11:
        this.zzg = true;     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L8:
        if (r0.isDone() == true) goto L10;
        this.zzc.cancel(true);     // Catch: Throwable -> L16
        this.zze = this.zzd - this.zzb.elapsedRealtime();     // Catch: Throwable -> L16
        goto L11
    L14:
        monitor-exit(this);
    }

    @VisibleForTesting
    final synchronized void zzc() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.zzg == true) goto L6;
        monitor-exit(this);
        return;
    L6:
        if (this.zze <= 0) goto L12;
        ScheduledFuture r0 = this.zzc;     // Catch: Throwable -> L17
        if (r0 == null) goto L12;
        if (r0.isCancelled() == false) goto L12;
        this.zzc = this.zza.schedule(this.zzf, this.zze, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L17
    L12:
        this.zzg = false;     // Catch: Throwable -> L17
        monitor-exit(this);
    }

    public final synchronized void zzd(int r5, Runnable r6) {
        monitor-enter(this);
        this.zzf = r6;     // Catch: Throwable -> L6
        long r2 = r5;
        this.zzd = this.zzb.elapsedRealtime() + r2;     // Catch: Throwable -> L6
        this.zzc = this.zza.schedule(r6, r2, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
