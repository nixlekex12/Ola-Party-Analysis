package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcue implements zzdaz, zzban {
    private final zzfgt zza;
    private final zzdad zzb;
    private final zzdbi zzc;
    private final AtomicBoolean zzd;
    private final AtomicBoolean zze;

    public zzcue(zzfgt r2, zzdad r3, zzdbi r4) {
        this.zzd = new AtomicBoolean();
        this.zze = new AtomicBoolean();
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    private final void zza() {
        if (this.zzd.compareAndSet(false, true) == false) goto L6;
        this.zzb.zza();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final void zzdp(zzbam r3) {
        if (this.zza.zzf != 1) goto L8;
        if (r3.zzj == false) goto L8;
        zza();
    L8:
        if (r3.zzj == true) goto L10;
        return;
    L10:
        if (this.zze.compareAndSet(false, true) == false) goto L14;
        this.zzc.zza();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final synchronized void zzs() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.zzf == 1) goto L8;
        zza();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }
}
