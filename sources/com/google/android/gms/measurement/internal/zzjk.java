package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjk implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ zzkb zzc;

    zzjk(zzkb r1, zzp r2, Bundle r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zzc;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L11;
        r0.zzs.zzaz().zzd().zza("Failed to send default event parameters to service");
        return;
    L11:
        Preconditions.checkNotNull(this.zza);     // Catch: RemoteException -> L8
        r1.zzr(this.zzb, this.zza);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        this.zzc.zzs.zzaz().zzd().zzb("Failed to send default event parameters to service", e);
    }
}
