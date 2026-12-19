package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzz implements Runnable {
    final /* synthetic */ zzw zza;
    final /* synthetic */ Callable zzb;

    zzz(zzw r1, Callable r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb(this.zzb.call());     // Catch: Throwable -> L4 Exception -> L7
        return;
    L7:
        e = move-exception;
        this.zza.zza(e);
        return;
    L4:
        th = move-exception;
        this.zza.zza(new RuntimeException(th));
    }
}
