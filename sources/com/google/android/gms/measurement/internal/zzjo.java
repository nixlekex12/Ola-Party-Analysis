package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjo implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzkb zzb;

    zzjo(zzkb r1, zzp r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzb;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L11;
        r0.zzs.zzaz().zzd().zza("Failed to send measurementEnabled to service");
        return;
    L11:
        Preconditions.checkNotNull(this.zza);     // Catch: RemoteException -> L8
        r1.zzs(this.zza);     // Catch: RemoteException -> L8
        zzkb.zzp(this.zzb);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        this.zzb.zzs.zzaz().zzd().zzb("Failed to send measurementEnabled to the service", e);
    }
}
