package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzer implements Runnable {
    final /* synthetic */ zzet zza;

    zzer(zzet r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzeu r0 = this.zza.zza;
        if (zzeu.zzb(r0) == null) goto L11;
        zzeu.zzb(r0).zze(1);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not notify onAdFailedToLoad event.", e);
        return;
    }
}
