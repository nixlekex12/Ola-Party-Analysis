package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class zzjt implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzp zzc;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zzd;
    final /* synthetic */ zzkb zze;

    zzjt(zzkb r1, String r2, String r3, zzp r4, com.google.android.gms.internal.measurement.zzcf r5) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList r0 = new ArrayList();
        zzkb r1 = this.zze;     // Catch: Throwable -> L10 RemoteException -> L12
        zzeo r2 = zzkb.zzh(r1);     // Catch: Throwable -> L10 RemoteException -> L12
        if (r2 != null) goto L8;
        r1.zzs.zzaz().zzd().zzc("Failed to get conditional properties; not connected to service", this.zza, this.zzb);     // Catch: Throwable -> L10 RemoteException -> L12
    L19:
    L6:
        this.zze.zzs.zzv().zzQ(this.zzd, r0);
        return;
    L8:
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L10 RemoteException -> L12
        r0 = zzlp.zzH(r2.zzf(this.zza, this.zzb, this.zzc));     // Catch: Throwable -> L10 RemoteException -> L12
        zzkb.zzp(this.zze);     // Catch: Throwable -> L10 RemoteException -> L12
    L10:
        th = move-exception;
        this.zze.zzs.zzv().zzQ(this.zzd, r0);
        throw th;
    L12:
        e = move-exception;
        this.zze.zzs.zzaz().zzd().zzd("Failed to get conditional properties; remote exception", this.zza, this.zzb, e);     // Catch: Throwable -> L10
        goto L6
    }
}
