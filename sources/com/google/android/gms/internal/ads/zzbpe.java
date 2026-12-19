package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpe implements zzblp {
    final /* synthetic */ long zza;
    final /* synthetic */ zzbps zzb;
    final /* synthetic */ zzboo zzc;
    final /* synthetic */ zzbpt zzd;

    zzbpe(zzbpt r1, long r2, zzbps r4, zzboo r5) {
        this.zza = r2;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzbpu r5 = (zzbpu) r3;
        com.google.android.gms.ads.internal.util.zze.zza("onGmsg /jsLoaded. JsLoaded latency is " + (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zza) + " ms.");
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        Object r6 = zzbpt.zzf(this.zzd);
        monitor-enter(r6);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock acquired");     // Catch: Throwable -> L16
        if (this.zzb.zze() != (-1)) goto L7;
    L13:
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");     // Catch: Throwable -> L16
        monitor-exit(r6);     // Catch: Throwable -> L16
        return;
    L7:
        if (this.zzb.zze() == 1) goto L13;
        zzbpt.zzh(this.zzd, 0);     // Catch: Throwable -> L16
        zzboo r7 = this.zzc;     // Catch: Throwable -> L16
        r7.zzq("/log", zzblo.zzg);     // Catch: Throwable -> L16
        r7.zzq("/result", zzblo.zzo);     // Catch: Throwable -> L16
        this.zzb.zzi(this.zzc);     // Catch: Throwable -> L16
        zzbpt.zzg(this.zzd, this.zzb);     // Catch: Throwable -> L16
        com.google.android.gms.ads.internal.util.zze.zza("Successfully loaded JS Engine.");     // Catch: Throwable -> L16
        monitor-exit(r6);     // Catch: Throwable -> L16
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released");
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
