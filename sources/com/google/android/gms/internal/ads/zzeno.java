package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeno implements com.google.android.gms.ads.internal.zzg {
    private com.google.android.gms.ads.internal.zzg zza;

    public zzeno() {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final synchronized void zza(View r2) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzg r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zza(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final synchronized void zzb() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzg r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzb();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final synchronized void zzc() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.zzg r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzc();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(com.google.android.gms.ads.internal.zzg r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
