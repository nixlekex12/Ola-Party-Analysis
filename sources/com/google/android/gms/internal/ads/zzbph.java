package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzbph implements Runnable {
    final /* synthetic */ zzbps zza;
    final /* synthetic */ zzboo zzb;
    final /* synthetic */ ArrayList zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzbpt zze;

    zzbph(zzbpt r1, zzbps r2, zzboo r3, ArrayList r4, long r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
        Object r0 = zzbpt.zzf(this.zze);
        monitor-enter(r0);
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");     // Catch: Throwable -> L24
        if (this.zza.zze() != (-1)) goto L7;
    L21:
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L7:
        if (this.zza.zze() == 1) goto L21;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhO)).booleanValue() == false) goto L12;
        this.zza.zzh(new TimeoutException("Unable to fully load JS engine."), "SdkJavascriptFactory.loadJavascriptEngine.Runnable");     // Catch: Throwable -> L24
    L13:
        zzgge r1 = zzcci.zze;     // Catch: Throwable -> L24
        final zzboo r2 = this.zzb;     // Catch: Throwable -> L24
        Objects.requireNonNull(r2);     // Catch: Throwable -> L24
        r1.execute(new zzbpg(r2));     // Catch: Throwable -> L24
        String r3 = String.valueOf(com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzd));     // Catch: Throwable -> L24
        int r4 = this.zza.zze();     // Catch: Throwable -> L24
        int r5 = zzbpt.zza(this.zze);     // Catch: Throwable -> L24
        if (this.zzc.isEmpty() == false) goto L16;
        String r6 = ". Still waiting for the engine to be loaded";
    L17:
        com.google.android.gms.ads.internal.util.zze.zza("Could not finish the full JS engine loading in " + r3 + " ms. JS engine session reference status(fullLoadTimeout) is " + r4 + ". Update status(fullLoadTimeout) is " + r5 + r6 + " ms. Total latency(fullLoadTimeout) is " + (com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zzd) + " ms at timeout. Rejecting.");     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
        return;
    L16:
        r6 = ". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is " + String.valueOf(this.zzc.get(0));     // Catch: Throwable -> L24
        goto L17
    L12:
        this.zza.zzg();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }
}
