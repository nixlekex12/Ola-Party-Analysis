package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjh implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzb;
    final /* synthetic */ zzkb zzc;

    zzjh(zzkb r1, zzp r2, com.google.android.gms.internal.measurement.zzcf r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String r1 = null;
    L18:
        e = move-exception;
        this.zzc.zzs.zzaz().zzd().zzb("Failed to get app instance id", e);     // Catch: Throwable -> L16
    L6:
        this.zzc.zzs.zzv().zzV(this.zzb, r1);
        return;
    L4:
        if (this.zzc.zzs.zzm().zzc().zzi(zzag.zzb) == true) goto L8;
        this.zzc.zzs.zzaz().zzl().zza("Analytics storage consent denied; will not get app instance id");     // Catch: Throwable -> L16 RemoteException -> L18
        this.zzc.zzs.zzq().zzP(null);     // Catch: Throwable -> L16 RemoteException -> L18
        this.zzc.zzs.zzm().zze.zzb(null);     // Catch: Throwable -> L16 RemoteException -> L18
        goto L6
    L8:
        zzkb r2 = this.zzc;     // Catch: Throwable -> L16 RemoteException -> L18
        zzeo r3 = zzkb.zzh(r2);     // Catch: Throwable -> L16 RemoteException -> L18
        if (r3 != null) goto L11;
        r2.zzs.zzaz().zzd().zza("Failed to get app instance id");     // Catch: Throwable -> L16 RemoteException -> L18
        goto L6
    L11:
        Preconditions.checkNotNull(this.zza);     // Catch: Throwable -> L16 RemoteException -> L18
        r1 = r3.zzd(this.zza);     // Catch: Throwable -> L16 RemoteException -> L18
        if (r1 == null) goto L14;
        this.zzc.zzs.zzq().zzP(r1);     // Catch: Throwable -> L16 RemoteException -> L18
        this.zzc.zzs.zzm().zze.zzb(r1);     // Catch: Throwable -> L16 RemoteException -> L18
    L14:
        zzkb.zzp(this.zzc);     // Catch: Throwable -> L16 RemoteException -> L18
    L16:
        th = move-exception;
        this.zzc.zzs.zzv().zzV(this.zzb, null);
        throw th;
    }
}
