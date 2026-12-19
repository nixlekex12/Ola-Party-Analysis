package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzczy extends zzdez implements zzczp {
    private final ScheduledExecutorService zzb;
    private ScheduledFuture zzc;
    private boolean zzd;

    public zzczy(zzczx r1, Set r2, Executor r3, ScheduledExecutorService r4) {
        super(r2);
        this.zzb = r4;
        zzo(r1, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zza(final com.google.android.gms.ads.internal.client.zze r2) {
        zzq(new zzczq(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzb() {
        zzq(new zzczr());
    }

    @Override // com.google.android.gms.internal.ads.zzczp
    public final void zzc(final zzdjo r3) {
        if (this.zzd == false) goto L5;
        return;
    L5:
        ScheduledFuture r0 = this.zzc;
        if (r0 == null) goto L8;
        r0.cancel(true);
    L8:
        zzq(new zzczt(r3));
    }

    final /* synthetic */ void zzd() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Timeout waiting for show call succeed to be called.");     // Catch: Throwable -> L6
        zzc(new zzdjo("Timeout for show call succeed."));     // Catch: Throwable -> L6
        this.zzd = true;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze() {
        monitor-enter(this);
        ScheduledFuture r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.cancel(true);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzf() {
        int r0 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzkJ)).intValue();
        this.zzc = this.zzb.schedule(new zzczs(this), r0, TimeUnit.MILLISECONDS);
    }
}
