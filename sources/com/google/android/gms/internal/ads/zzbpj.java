package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpj implements zzccp {
    final /* synthetic */ zzbps zza;
    final /* synthetic */ zzfmc zzb;
    final /* synthetic */ zzbpt zzc;

    zzbpj(zzbpt r1, zzbps r2, zzfmc r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Trying to acquire lock");
        Object r0 = zzbpt.zzf(this.zzc);
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock acquired");     // Catch: Throwable -> L12
        zzbpt.zzh(this.zzc, 1);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("Failed loading new engine. Marking new engine destroyable.");     // Catch: Throwable -> L12
        this.zza.zzb();     // Catch: Throwable -> L12
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L9;
        zzbpt r1 = this.zzc;     // Catch: Throwable -> L12
        if (zzbpt.zze(r1) == null) goto L9;
        zzfmq r2 = zzbpt.zze(r1);     // Catch: Throwable -> L12
        zzfmc r3 = this.zzb;     // Catch: Throwable -> L12
        r3.zzc("Failed loading new engine");     // Catch: Throwable -> L12
        r3.zzh(false);     // Catch: Throwable -> L12
        r2.zzb(r3.zzn());     // Catch: Throwable -> L12
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock released");
        return;
    L12:
        th = move-exception;
        throw th;
    }
}
