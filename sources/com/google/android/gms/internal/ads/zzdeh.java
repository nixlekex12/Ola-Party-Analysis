package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdeh implements zzdcg {
    private int zza;

    @VisibleForTesting
    public zzdeh() {
        zzbeg r0 = zzbep.zzbh;
        this.zza = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue();
    }

    public final synchronized int zzc() {
        monitor-enter(this);
        int r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final synchronized void zzdo(zzfhf r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzbi;     // Catch: Throwable -> L12
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L15;
        monitor-exit(this);
        return;
    L15:
        this.zza = r3.zzb.zzb.zzc;     // Catch: NullPointerException -> L8 Throwable -> L12
        monitor-exit(this);
        return;
    L9:
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
