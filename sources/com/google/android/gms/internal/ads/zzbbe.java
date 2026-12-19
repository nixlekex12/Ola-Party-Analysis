package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzbbe implements Runnable {
    final /* synthetic */ zzbbf zza;

    zzbbe(zzbbf r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzbbf.zzc(this.zza);
        monitor-enter(r0);
        zzbbf r1 = this.zza;     // Catch: Throwable -> L19
        if (zzbbf.zzi(r1) == true) goto L7;
    L16:
        com.google.android.gms.ads.internal.util.client.zzm.zze("App is still foreground");     // Catch: Throwable -> L19
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L7:
        if (zzbbf.zzj(r1) == false) goto L16;
        zzbbf.zze(r1, false);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.util.client.zzm.zze("App went background");     // Catch: Throwable -> L19
        Iterator r2 = zzbbf.zzd(this.zza).iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L17;
        ((zzbbg) r2.next()).zza(false);     // Catch: Exception -> L14 Throwable -> L19
    L14:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
