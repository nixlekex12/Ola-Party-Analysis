package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdca extends zzdez {
    private final ScheduledExecutorService zzb;
    private final Clock zzc;
    private long zzd;
    private long zze;
    private boolean zzf;

    @Nullable
    private ScheduledFuture zzg;

    public zzdca(ScheduledExecutorService r3, Clock r4) {
        super(Collections.emptySet());
        this.zzd = -1;
        this.zze = -1;
        this.zzf = false;
        this.zzb = r3;
        this.zzc = r4;
    }

    private final synchronized void zze(long r4) {
        monitor-enter(this);
        ScheduledFuture r0 = this.zzg;     // Catch: Throwable -> L11
        if (r0 != null) goto L6;
    L8:
        this.zzd = this.zzc.elapsedRealtime() + r4;     // Catch: Throwable -> L11
        this.zzg = this.zzb.schedule(new zzdbz(this, null), r4, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L6:
        if (r0.isDone() == true) goto L8;
        this.zzg.cancel(true);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void zza() {
        monitor-enter(this);
        this.zzf = false;     // Catch: Throwable -> L7
        zze(0);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf == true) goto L14;
        ScheduledFuture r0 = this.zzg;     // Catch: Throwable -> L16
        if (r0 != null) goto L8;
    L10:
        this.zze = -1;     // Catch: Throwable -> L16
    L11:
        this.zzf = true;     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L8:
        if (r0.isCancelled() == true) goto L10;
        this.zzg.cancel(true);     // Catch: Throwable -> L16
        this.zze = this.zzd - this.zzc.elapsedRealtime();     // Catch: Throwable -> L16
        goto L11
    L14:
        monitor-exit(this);
    }

    public final synchronized void zzc() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.zzf == true) goto L6;
        monitor-exit(this);
        return;
    L6:
        if (this.zze > 0) goto L8;
    L10:
        this.zzf = false;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        if (this.zzg.isCancelled() == false) goto L10;
        zze(this.zze);     // Catch: Throwable -> L15
        goto L10
    }

    public final synchronized void zzd(int r7) {
        monitor-enter(this);
        if (r7 > 0) goto L30;
    L22:
        monitor-exit(this);
        return;
    L30:
        long r0 = TimeUnit.SECONDS.toMillis(r7);     // Catch: Throwable -> L27
        if (this.zzf == false) goto L16;
        long r2 = this.zze;     // Catch: Throwable -> L27
        if (r2 > 0) goto L10;
    L12:
        r0 = r2;
    L13:
        this.zze = r0;     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L10:
        if (r0 >= r2) goto L12;
    L16:
        long r3 = this.zzc.elapsedRealtime();     // Catch: Throwable -> L27
        long r4 = this.zzd;     // Catch: Throwable -> L27
        if (r3 <= r4) goto L20;
    L24:
        zze(r0);     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L20:
        if ((r4 - this.zzc.elapsedRealtime()) <= r0) goto L22;
    L27:
        th = move-exception;
        throw th;
    }
}
