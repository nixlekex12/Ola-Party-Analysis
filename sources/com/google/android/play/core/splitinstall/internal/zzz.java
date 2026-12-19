package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzz extends zzv {
    final /* synthetic */ zzaf zza;

    zzz(zzaf r1) {
        this.zza = r1;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void zzc() {
        Object r0 = zzaf.zzg(this.zza);
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (zzaf.zzi(this.zza).get() > 0) goto L7;
    L12:
        zzaf r1 = this.zza;     // Catch: Throwable -> L18
        if (zzaf.zzd(r1) == null) goto L15;
        zzaf.zzf(r1).zzd("Unbind from service.", new Object[0]);     // Catch: Throwable -> L18
        zzaf r2 = this.zza;     // Catch: Throwable -> L18
        zzaf.zza(r2).unbindService(zzaf.zzb(r2));     // Catch: Throwable -> L18
        zzaf.zzl(this.zza, false);     // Catch: Throwable -> L18
        zzaf.zzm(this.zza, null);     // Catch: Throwable -> L18
        zzaf.zzk(this.zza, null);     // Catch: Throwable -> L18
    L15:
        zzaf.zzo(this.zza);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L7:
        if (zzaf.zzi(this.zza).decrementAndGet() <= 0) goto L12;
        zzaf.zzf(this.zza).zzd("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
    }
}
