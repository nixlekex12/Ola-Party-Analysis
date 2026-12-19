package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzao {
    private static volatile Handler zza;
    private final zzhd zzb;
    private final Runnable zzc;
    private volatile long zzd;

    zzao(zzhd r2) {
        Preconditions.checkNotNull(r2);
        this.zzb = r2;
        this.zzc = new zzan(this, r2);
    }

    static /* bridge */ /* synthetic */ void zza(zzao r0, long r1) {
        r0.zzd = 0;
    }

    private final Handler zzf() {
        if (zza == null) goto L7;
        return zza;
    L7:
        monitor-enter(zzao.class);
    L14:
        th = move-exception;
        throw th;
    L9:
        if (zza != null) goto L11;
        zza = new com.google.android.gms.internal.measurement.zzby(this.zzb.zzav().getMainLooper());     // Catch: Throwable -> L14
    L11:
        Handler r1 = zza;     // Catch: Throwable -> L14
        monitor-exit(zzao.class);     // Catch: Throwable -> L14
        return r1;
    }

    final void zzb() {
        this.zzd = 0;
        zzf().removeCallbacks(this.zzc);
    }

    public abstract void zzc();

    public final void zzd(long r4) {
        zzb();
        if (r4 < 0) goto L8;
        this.zzd = this.zzb.zzaw().currentTimeMillis();
        if (zzf().postDelayed(this.zzc, r4) == true) goto L9;
        this.zzb.zzaz().zzd().zzb("Failed to schedule delayed post. time", Long.valueOf(r4));
        return;
    L9:
        return;
    }

    public final boolean zze() {
        if (this.zzd == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
