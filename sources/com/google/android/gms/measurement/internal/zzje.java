package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzje implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ zzkb zzd;

    zzje(zzkb r1, AtomicReference r2, zzp r3, boolean r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference r0 = this.zza;
        monitor-enter(r0);
        zzkb r1 = this.zzd;     // Catch: Throwable -> L14 RemoteException -> L16
        zzeo r2 = zzkb.zzh(r1);     // Catch: Throwable -> L14 RemoteException -> L16
        if (r2 != null) goto L10;
        r1.zzs.zzaz().zzd().zza("Failed to get all user properties; not connected to service");     // Catch: Throwable -> L14 RemoteException -> L16
        this.zza.notify();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L10:
        Preconditions.checkNotNull(this.zzb);     // Catch: Throwable -> L14 RemoteException -> L16
        this.zza.set(r2.zze(this.zzb, this.zzc));     // Catch: Throwable -> L14 RemoteException -> L16
        zzkb.zzp(this.zzd);     // Catch: Throwable -> L14 RemoteException -> L16
        AtomicReference r3 = this.zza;     // Catch: Throwable -> L23
    L12:
        r3.notify();     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L16:
        e = move-exception;
        this.zzd.zzs.zzaz().zzd().zzb("Failed to get all user properties; remote exception", e);     // Catch: Throwable -> L14
        r3 = this.zza;     // Catch: Throwable -> L23
    L14:
        th = move-exception;
        this.zza.notify();     // Catch: Throwable -> L23
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }
}
