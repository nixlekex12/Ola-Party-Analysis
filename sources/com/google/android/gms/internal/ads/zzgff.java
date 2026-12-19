package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgff extends zzggc {
    private final Executor zza;
    final /* synthetic */ zzgfg zzb;

    zzgff(zzgfg r1, Executor r2) {
        this.zzb = r1;
        r2.getClass();
        this.zza = r2;
    }

    abstract void zzc(Object r1);

    @Override // com.google.android.gms.internal.ads.zzggc
    final void zzd(Throwable r3) {
        zzgfg.zzG(this.zzb, null);
        if ((r3 instanceof ExecutionException) == false) goto L7;
        this.zzb.zzd(((ExecutionException) r3).getCause());
        return;
    L7:
        if ((r3 instanceof CancellationException) == false) goto L10;
        this.zzb.cancel(false);
        return;
    L10:
        this.zzb.zzd(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final void zze(Object r3) {
        zzgfg.zzG(this.zzb, null);
        zzc(r3);
    }

    final void zzf() {
        this.zza.execute(this);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.zzd(e);
    }

    @Override // com.google.android.gms.internal.ads.zzggc
    final boolean zzg() {
        return this.zzb.isDone();
    }
}
