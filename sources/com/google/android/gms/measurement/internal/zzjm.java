package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzjm implements Runnable {
    final /* synthetic */ zzav zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzc;
    final /* synthetic */ zzkb zzd;

    zzjm(zzkb r1, zzav r2, String r3, com.google.android.gms.internal.measurement.zzcf r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] r0 = null;
        zzkb r1 = this.zzd;     // Catch: Throwable -> L10 RemoteException -> L12
        zzeo r2 = zzkb.zzh(r1);     // Catch: Throwable -> L10 RemoteException -> L12
        if (r2 != null) goto L8;
        r1.zzs.zzaz().zzd().zza("Discarding data. Failed to send event to service to bundle");     // Catch: Throwable -> L10 RemoteException -> L12
    L19:
    L6:
        this.zzd.zzs.zzv().zzS(this.zzc, r0);
        return;
    L8:
        r0 = r2.zzu(this.zza, this.zzb);     // Catch: Throwable -> L10 RemoteException -> L12
        zzkb.zzp(this.zzd);     // Catch: Throwable -> L10 RemoteException -> L12
    L10:
        th = move-exception;
        this.zzd.zzs.zzv().zzS(this.zzc, r0);
        throw th;
    L12:
        e = move-exception;
        this.zzd.zzs.zzaz().zzd().zzb("Failed to send event to the service to bundle", e);     // Catch: Throwable -> L10
        goto L6
    }
}
