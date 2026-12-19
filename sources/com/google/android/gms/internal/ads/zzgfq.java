package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfq implements Runnable {
    final Future zza;
    final zzgfp zzb;

    zzgfq(Future r1, zzgfp r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = this.zza;
        if ((r0 instanceof zzggw) == false) goto L18;
        Throwable r1 = zzggx.zza((zzggw) r0);
        if (r1 == null) goto L18;
        this.zzb.zza(r1);
        return;
    L18:
        Object r2 = zzgft.zzp(this.zza);     // Catch: Throwable -> L12 ExecutionException -> L15
        this.zzb.zzb(r2);
        return;
    L15:
        e = move-exception;
        this.zzb.zza(e.getCause());
        return;
    L12:
        th = move-exception;
        this.zzb.zza(th);
    }

    public final String toString() {
        zzfxy r0 = zzfxz.zza(this);
        r0.zza(this.zzb);
        return r0.toString();
    }
}
