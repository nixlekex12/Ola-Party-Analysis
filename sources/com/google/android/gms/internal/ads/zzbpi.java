package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpi implements zzccr {
    final /* synthetic */ zzbps zza;
    final /* synthetic */ zzfmc zzb;
    final /* synthetic */ zzbpt zzc;

    zzbpi(zzbpt r1, zzbps r2, zzfmc r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzccr
    public final /* bridge */ /* synthetic */ void zza(Object r4) {
        zzboo r5 = (zzboo) r4;
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Trying to acquire lock");
        Object r6 = zzbpt.zzf(this.zzc);
        monitor-enter(r6);
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock acquired");     // Catch: Throwable -> L17
        zzbpt.zzh(this.zzc, 0);     // Catch: Throwable -> L17
        zzbpt r0 = this.zzc;     // Catch: Throwable -> L17
        if (zzbpt.zzc(r0) != null) goto L7;
    L9:
        zzbpt.zzg(this.zzc, this.zza);     // Catch: Throwable -> L17
        if (((Boolean) zzbgd.zzd.zze()).booleanValue() == false) goto L14;
        zzbpt r1 = this.zzc;     // Catch: Throwable -> L17
        if (zzbpt.zze(r1) == null) goto L14;
        zzfmq r2 = zzbpt.zze(r1);     // Catch: Throwable -> L17
        zzfmc r3 = this.zzb;     // Catch: Throwable -> L17
        r3.zzh(true);     // Catch: Throwable -> L17
        r2.zzb(r3.zzn());     // Catch: Throwable -> L17
    L14:
        monitor-exit(r6);     // Catch: Throwable -> L17
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock released");
        return;
    L7:
        if (this.zza == zzbpt.zzc(r0)) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("New JS engine is loaded, marking previous one as destroyable.");     // Catch: Throwable -> L17
        zzbpt.zzc(this.zzc).zzb();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
