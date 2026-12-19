package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjf implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzkb zzb;

    zzjf(zzkb r1, zzp r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzb;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L12;
        r0.zzs.zzaz().zzd().zza("Failed to reset data on the service: not connected to service");
        return;
    L12:
        Preconditions.checkNotNull(this.zza);     // Catch: RemoteException -> L8
        r1.zzm(this.zza);     // Catch: RemoteException -> L8
    L10:
        zzkb.zzp(this.zzb);
        return;
    L8:
        e = move-exception;
        this.zzb.zzs.zzaz().zzd().zzb("Failed to reset data on the service: remote exception", e);
        goto L10
    }
}
