package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzjg implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzkb zzc;

    zzjg(zzkb r1, AtomicReference r2, zzp r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference r0 = this.zza;
        monitor-enter(r0);
    L25:
        e = move-exception;
        this.zzc.zzs.zzaz().zzd().zzb("Failed to get app instance id", e);     // Catch: Throwable -> L23
        AtomicReference r1 = this.zza;     // Catch: Throwable -> L32
    L21:
        r1.notify();     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return;
    L5:
        if (this.zzc.zzs.zzm().zzc().zzi(zzag.zzb) == true) goto L10;
        this.zzc.zzs.zzaz().zzl().zza("Analytics storage consent denied; will not get app instance id");     // Catch: Throwable -> L23 RemoteException -> L25
        this.zzc.zzs.zzq().zzP(null);     // Catch: Throwable -> L23 RemoteException -> L25
        this.zzc.zzs.zzm().zze.zzb(null);     // Catch: Throwable -> L23 RemoteException -> L25
        this.zza.set(null);     // Catch: Throwable -> L23 RemoteException -> L25
        this.zza.notify();     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return;
    L10:
        zzkb r2 = this.zzc;     // Catch: Throwable -> L23 RemoteException -> L25
        zzeo r3 = zzkb.zzh(r2);     // Catch: Throwable -> L23 RemoteException -> L25
        if (r3 != null) goto L16;
        r2.zzs.zzaz().zzd().zza("Failed to get app instance id");     // Catch: Throwable -> L23 RemoteException -> L25
        this.zza.notify();     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return;
    L16:
        Preconditions.checkNotNull(this.zzb);     // Catch: Throwable -> L23 RemoteException -> L25
        this.zza.set(r3.zzd(this.zzb));     // Catch: Throwable -> L23 RemoteException -> L25
        String r4 = (String) this.zza.get();     // Catch: Throwable -> L23 RemoteException -> L25
        if (r4 == null) goto L19;
        this.zzc.zzs.zzq().zzP(r4);     // Catch: Throwable -> L23 RemoteException -> L25
        this.zzc.zzs.zzm().zze.zzb(r4);     // Catch: Throwable -> L23 RemoteException -> L25
    L19:
        zzkb.zzp(this.zzc);     // Catch: Throwable -> L23 RemoteException -> L25
        r1 = this.zza;     // Catch: Throwable -> L32
    L23:
        th = move-exception;
        this.zza.notify();     // Catch: Throwable -> L32
        throw th;     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }
}
