package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class zzev implements Runnable {
    final /* synthetic */ zzew zza;

    zzev(zzew r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzew r0 = this.zza;
        if (zzew.zzb(r0) == null) goto L11;
        zzew.zzb(r0).zze(1);     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not notify onAdFailedToLoad event.", e);
        return;
    }
}
