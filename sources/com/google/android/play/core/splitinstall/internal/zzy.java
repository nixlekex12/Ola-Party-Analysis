package com.google.android.play.core.splitinstall.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzy extends zzv {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzv zzb;
    final /* synthetic */ zzaf zzc;

    zzy(zzaf r1, TaskCompletionSource r2, TaskCompletionSource r3, zzv r4) {
        this.zzc = r1;
        this.zza = r3;
        this.zzb = r4;
        super(r2);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void zzc() {
        Object r0 = zzaf.zzg(this.zzc);
        monitor-enter(r0);
        zzaf.zzn(this.zzc, this.zza);     // Catch: Throwable -> L10
        if (zzaf.zzi(this.zzc).getAndIncrement() <= 0) goto L7;
        zzaf.zzf(this.zzc).zzd("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L10
    L7:
        zzaf.zzp(this.zzc, this.zzb);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
