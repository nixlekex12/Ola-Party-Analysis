package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzo implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzp zzb;

    zzo(zzp r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task r0 = zzp.zza(this.zzb).then(this.zza.getResult());     // Catch: Exception -> L8 CancellationException -> L11 RuntimeExecutionException -> L13
        if (r0 != null) goto L6;
        this.zzb.onFailure(new NullPointerException("Continuation returned null"));
        return;
    L6:
        zzp r1 = this.zzb;
        Executor r2 = TaskExecutors.zza;
        r0.addOnSuccessListener(r2, r1);
        r0.addOnFailureListener(r2, this.zzb);
        r0.addOnCanceledListener(r2, this.zzb);
        return;
    L13:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L18;
        this.zzb.onFailure((Exception) e.getCause());
        return;
    L18:
        this.zzb.onFailure(e);
        return;
    L11:
        this.zzb.onCanceled();
        return;
    L8:
        e = move-exception;
        this.zzb.onFailure(e);
    }
}
