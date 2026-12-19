package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwz extends zzfww {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzfww zzb;
    final /* synthetic */ zzfxg zzc;

    zzfwz(zzfxg r1, TaskCompletionSource r2, TaskCompletionSource r3, zzfww r4) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r1;
        super(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfww
    public final void zza() {
        Object r0 = zzfxg.zzg(this.zzc);
        monitor-enter(r0);
        zzfxg.zzn(this.zzc, this.zza);     // Catch: Throwable -> L10
        if (zzfxg.zzi(this.zzc).getAndIncrement() <= 0) goto L7;
        zzfxg.zzf(this.zzc).zzc("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L10
    L7:
        zzfxg.zzp(this.zzc, this.zzb);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
