package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes3.dex */
final class zzc implements Runnable {
    final /* synthetic */ Task zza;
    final /* synthetic */ zzd zzb;

    zzc(zzd r1, Task r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.isCanceled() == false) goto L19;
        zzd.zzb(this.zzb).zzc();
        return;
    L19:
        Object r0 = zzd.zza(this.zzb).then(this.zza);     // Catch: Exception -> L9 RuntimeExecutionException -> L12
        zzd.zzb(this.zzb).zzb(r0);
        return;
    L12:
        e = move-exception;
        if ((e.getCause() instanceof Exception) == false) goto L17;
        zzd.zzb(this.zzb).zza((Exception) e.getCause());
        return;
    L17:
        zzd.zzb(this.zzb).zza(e);
        return;
    L9:
        e = move-exception;
        zzd.zzb(this.zzb).zza(e);
    }
}
