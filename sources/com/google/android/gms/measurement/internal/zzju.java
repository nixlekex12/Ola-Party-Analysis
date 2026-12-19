package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzju implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzp zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzkb zzf;

    zzju(zzkb r1, AtomicReference r2, String r3, String r4, String r5, zzp r6, boolean r7) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference r0 = this.zza;
        monitor-enter(r0);
        zzkb r2 = this.zzf;     // Catch: Throwable -> L20 RemoteException -> L22
        zzeo r3 = zzkb.zzh(r2);     // Catch: Throwable -> L20 RemoteException -> L22
        if (r3 != null) goto L12;
        r2.zzs.zzaz().zzd().zzd("(legacy) Failed to get user properties; not connected to service", null, this.zzb, this.zzc);     // Catch: Throwable -> L20 RemoteException -> L22
        this.zza.set(Collections.emptyList());     // Catch: Throwable -> L20 RemoteException -> L22
        this.zza.notify();     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L12:
        if (TextUtils.isEmpty(null) == false) goto L15;
        Preconditions.checkNotNull(this.zzd);     // Catch: Throwable -> L20 RemoteException -> L22
        AtomicReference r4 = this.zza;     // Catch: Throwable -> L20 RemoteException -> L22
        List r5 = r3.zzh(this.zzb, this.zzc, this.zze, this.zzd);     // Catch: Throwable -> L20 RemoteException -> L22
    L14:
        r4.set(r5);     // Catch: Throwable -> L20 RemoteException -> L22
        zzkb.zzp(this.zzf);     // Catch: Throwable -> L20 RemoteException -> L22
        AtomicReference r1 = this.zza;     // Catch: Throwable -> L29
    L18:
        r1.notify();     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L15:
        r4 = this.zza;     // Catch: Throwable -> L20 RemoteException -> L22
        r5 = r3.zzi(null, this.zzb, this.zzc, this.zze);     // Catch: Throwable -> L20 RemoteException -> L22
    L20:
        th = move-exception;
        this.zza.notify();     // Catch: Throwable -> L29
        throw th;     // Catch: Throwable -> L29
    L22:
        e = move-exception;
        this.zzf.zzs.zzaz().zzd().zzd("(legacy) Failed to get user properties; remote exception", null, this.zzb, e);     // Catch: Throwable -> L20
        this.zza.set(Collections.emptyList());     // Catch: Throwable -> L20
        r1 = this.zza;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }
}
