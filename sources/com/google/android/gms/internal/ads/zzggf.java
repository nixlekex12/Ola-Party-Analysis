package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
final class zzggf implements Executor {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzgeh zzb;

    zzggf(Executor r1, zzgeh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r2) {
        this.zza.execute(r2);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        this.zzb.zzd(e);
    }
}
