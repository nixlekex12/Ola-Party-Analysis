package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzftj {
    final /* synthetic */ zzftk zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zzftj(zzftk r1, byte[] r2, zzfti r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzftj zza(int r1) {
        this.zzd = r1;
        return this;
    }

    public final zzftj zzb(int r1) {
        this.zzc = r1;
        return this;
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        zzftk r0 = this.zza;     // Catch: Throwable -> L10 RemoteException -> L13
        if (r0.zzb == false) goto L8;
        r0.zza.zzj(this.zzb);     // Catch: Throwable -> L10 RemoteException -> L13
        this.zza.zza.zzi(this.zzc);     // Catch: Throwable -> L10 RemoteException -> L13
        this.zza.zza.zzg(this.zzd);     // Catch: Throwable -> L10 RemoteException -> L13
        this.zza.zza.zzh(null);     // Catch: Throwable -> L10 RemoteException -> L13
        this.zza.zza.zzf();     // Catch: Throwable -> L10 RemoteException -> L13
        monitor-exit(this);
        return;
        goto L14
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
