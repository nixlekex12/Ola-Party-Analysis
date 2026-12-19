package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zze implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzf zzb;

    zze(zzf r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Task r0 = (Task) zzf.zza(this.zzb).then(this.zza);     // Catch: Exception -> L8 RuntimeExecutionException -> L11
        if (r0 != null) goto L6;
        this.zzb.onFailure(new NullPointerException("Continuation returned null"));
        return;
    L6:
        zzf r1 = this.zzb;
        Executor r2 = TaskExecutors.zza;
        r0.addOnSuccessListener(r2, r1);
        r0.addOnFailureListener(r2, this.zzb);
        r0.addOnCanceledListener(r2, this.zzb);
        return;
    L11:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L16;
        zzf.zzb(this.zzb).zza((Exception) e.getCause());
        return;
    L16:
        zzf.zzb(this.zzb).zza(e);
        return;
    L8:
        e = move-exception;
        zzf.zzb(this.zzb).zza(e);
    }
}
