package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzend implements com.google.android.gms.ads.internal.zzg {
    final AtomicBoolean zza;
    private final zzczj zzb;
    private final zzdad zzc;
    private final zzdhk zzd;
    private final zzdhc zze;
    private final zzcra zzf;

    zzend(zzczj r3, zzdad r4, zzdhk r5, zzdhc r6, zzcra r7) {
        this.zza = new AtomicBoolean(false);
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final synchronized void zza(View r4) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.compareAndSet(false, true) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.zzf.zzr();     // Catch: Throwable -> L10
        this.zze.zza(r4);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
        if (this.zza.get() == false) goto L6;
        this.zzb.onAdClicked();
        return;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
        if (this.zza.get() == false) goto L6;
        this.zzc.zza();
        this.zzd.zza();
        return;
    }
}
