package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfxa extends zzfww {
    final /* synthetic */ zzfxg zza;

    zzfxa(zzfxg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfww
    public final void zza() {
        Object r0 = zzfxg.zzg(this.zza);
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (zzfxg.zzi(this.zza).get() > 0) goto L7;
    L11:
        zzfxg r1 = this.zza;     // Catch: Throwable -> L17
        if (zzfxg.zzd(r1) == null) goto L14;
        zzfxg.zzf(r1).zzc("Unbind from service.", new Object[0]);     // Catch: Throwable -> L17
        zzfxg r2 = this.zza;     // Catch: Throwable -> L17
        zzfxg.zza(r2).unbindService(zzfxg.zzb(r2));     // Catch: Throwable -> L17
        zzfxg.zzl(this.zza, false);     // Catch: Throwable -> L17
        zzfxg.zzm(this.zza, null);     // Catch: Throwable -> L17
        zzfxg.zzk(this.zza, null);     // Catch: Throwable -> L17
    L14:
        zzfxg.zzo(this.zza);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L7:
        if (zzfxg.zzi(this.zza).decrementAndGet() <= 0) goto L11;
        zzfxg.zzf(this.zza).zzc("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
    }
}
