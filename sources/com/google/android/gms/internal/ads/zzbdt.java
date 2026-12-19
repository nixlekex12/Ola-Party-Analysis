package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdt {
    final /* synthetic */ zzbdu zza;
    private final byte[] zzb;
    private int zzc;

    /* synthetic */ zzbdt(zzbdu r1, byte[] r2, zzbds r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static /* synthetic */ void zzb(zzbdt r0) {
        r0.zzd();
    }

    private final synchronized void zzd() {
        monitor-enter(this);
        zzbdu r0 = this.zza;     // Catch: Throwable -> L10 RemoteException -> L12
        if (r0.zzb == false) goto L8;
        r0.zza.zzj(this.zzb);     // Catch: Throwable -> L10 RemoteException -> L12
        this.zza.zza.zzi(0);     // Catch: Throwable -> L10 RemoteException -> L12
        this.zza.zza.zzg(this.zzc);     // Catch: Throwable -> L10 RemoteException -> L12
        this.zza.zza.zzh(null);     // Catch: Throwable -> L10 RemoteException -> L12
        this.zza.zza.zzf();     // Catch: Throwable -> L10 RemoteException -> L12
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("Clearcut log failed", e);     // Catch: Throwable -> L10
    }

    public final zzbdt zza(int r1) {
        this.zzc = r1;
        return this;
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        zzbdu.zza(this.zza).execute(new zzbdr(this));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
