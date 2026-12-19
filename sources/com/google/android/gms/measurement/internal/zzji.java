package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzji implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzkb zzb;

    zzji(zzkb r1, zzp r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzb;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L11;
        r0.zzs.zzaz().zzd().zza("Discarding data. Failed to send app launch");
        return;
    L11:
        Preconditions.checkNotNull(this.zza);     // Catch: RemoteException -> L8
        r1.zzj(this.zza);     // Catch: RemoteException -> L8
        this.zzb.zzs.zzi().zzm();     // Catch: RemoteException -> L8
        this.zzb.zzD(r1, null, this.zza);     // Catch: RemoteException -> L8
        zzkb.zzp(this.zzb);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        this.zzb.zzs.zzaz().zzd().zzb("Failed to send app launch to the service", e);
    }
}
