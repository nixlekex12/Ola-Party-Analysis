package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzjc implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzp zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzcf zze;
    final /* synthetic */ zzkb zzf;

    zzjc(zzkb r1, String r2, String r3, zzp r4, boolean r5, com.google.android.gms.internal.measurement.zzcf r6) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle r0 = new Bundle();
        zzkb r1 = this.zzf;     // Catch: Throwable -> L29 RemoteException -> L31
        zzeo r2 = zzkb.zzh(r1);     // Catch: Throwable -> L29 RemoteException -> L31
        if (r2 != null) goto L8;
        r1.zzs.zzaz().zzd().zzc("Failed to get user properties; not connected to service", this.zza, this.zzb);     // Catch: Throwable -> L29 RemoteException -> L31
        this.zzf.zzs.zzv().zzR(this.zze, r0);
        return;
    L8:
        Preconditions.checkNotNull(this.zzc);     // Catch: Throwable -> L29 RemoteException -> L31
        List r3 = r2.zzh(this.zza, this.zzb, this.zzd, this.zzc);     // Catch: Throwable -> L29 RemoteException -> L31
        Bundle r4 = new Bundle();     // Catch: Throwable -> L29 RemoteException -> L31
        if (r3 == null) goto L40;
        Iterator r5 = r3.iterator();     // Catch: Throwable -> L29 RemoteException -> L31
    L13:
        if (r5.hasNext() == false) goto L40;
        zzll r6 = (zzll) r5.next();     // Catch: Throwable -> L29 RemoteException -> L31
        String r7 = r6.zze;     // Catch: Throwable -> L29 RemoteException -> L31
        if (r7 != null) goto L16;
        Long r8 = r6.zzd;     // Catch: Throwable -> L29 RemoteException -> L31
        if (r8 != null) goto L19;
        Double r9 = r6.zzg;     // Catch: Throwable -> L29 RemoteException -> L31
        if (r9 == null) goto L13;
        r4.putDouble(r6.zzb, r9.doubleValue());     // Catch: Throwable -> L29 RemoteException -> L31
        goto L13
    L19:
        r4.putLong(r6.zzb, r8.longValue());     // Catch: Throwable -> L29 RemoteException -> L31
        goto L13
    L16:
        r4.putString(r6.zzb, r7);     // Catch: Throwable -> L29 RemoteException -> L31
    L40:
        zzkb.zzp(this.zzf);     // Catch: RemoteException -> L27 Throwable -> L36
        this.zzf.zzs.zzv().zzR(this.zze, r4);
        return;
    L27:
        RemoteException e = e;
    L33:
        this.zzf.zzs.zzaz().zzd().zzc("Failed to get user properties; remote exception", this.zza, e);     // Catch: Throwable -> L36
        this.zzf.zzs.zzv().zzR(this.zze, r4);
        return;
    L36:
        th = move-exception;
        th = th;
        r0 = r4;
    L38:
        this.zzf.zzs.zzv().zzR(this.zze, r0);
        throw th;
    L31:
        e = move-exception;
        r4 = r0;
        e = e;
    L29:
        th = th;
        goto L38
    }
}
