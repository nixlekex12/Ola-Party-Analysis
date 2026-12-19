package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzjj implements Runnable {
    final /* synthetic */ zziu zza;
    final /* synthetic */ zzkb zzb;

    zzjj(zzkb r1, zziu r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzb;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L15;
        r0.zzs.zzaz().zzd().zza("Failed to send current screen to service");
        return;
    L15:
        zziu r2 = this.zza;     // Catch: RemoteException -> L12
        if (r2 != null) goto L9;
        r1.zzq(0, null, null, r0.zzs.zzav().getPackageName());     // Catch: RemoteException -> L12
    L10:
        zzkb.zzp(this.zzb);     // Catch: RemoteException -> L12
        return;
    L9:
        r1.zzq(r2.zzc, r2.zza, r2.zzb, r0.zzs.zzav().getPackageName());     // Catch: RemoteException -> L12
    L12:
        e = move-exception;
        this.zzb.zzs.zzaz().zzd().zzb("Failed to send current screen to the service", e);
    }
}
