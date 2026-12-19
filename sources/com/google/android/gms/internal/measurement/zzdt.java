package com.google.android.gms.internal.measurement;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzdt implements Runnable {
    final long zzh;
    final long zzi;
    final boolean zzj;
    final /* synthetic */ zzee zzk;

    zzdt(zzee r3, boolean r4) {
        this.zzk = r3;
        this.zzh = r3.zza.currentTimeMillis();
        this.zzi = r3.zza.elapsedRealtime();
        this.zzj = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zzee.zzP(this.zzk) == false) goto L11;
        zzb();
        return;
    L11:
        zza();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        zzee.zzs(this.zzk, e, false, this.zzj);
        zzb();
    }

    abstract void zza() throws RemoteException;

    protected void zzb() {
    }
}
