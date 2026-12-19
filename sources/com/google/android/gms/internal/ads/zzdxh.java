package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxh implements zzdgj {
    private final Bundle zza;

    @VisibleForTesting
    public zzdxh() {
        this.zza = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zza(String r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final synchronized void zzb(String r2, String r3) {
        monitor-enter(this);
        this.zza.putInt(r2, 3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final synchronized void zzc(String r3) {
        monitor-enter(this);
        this.zza.putInt(r3, 1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final synchronized void zzd(String r3) {
        monitor-enter(this);
        this.zza.putInt(r3, 2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzf() {
    }

    public final synchronized Bundle zzg() {
        monitor-enter(this);
        Bundle r0 = new Bundle(this.zza);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
