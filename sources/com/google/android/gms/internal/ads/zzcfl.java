package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfl implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ boolean zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ zzcfp zzj;

    zzcfl(zzcfp r1, String r2, String r3, int r4, int r5, long r6, long r8, boolean r10, int r11, int r12) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r12;
        this.zzj = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap r0 = new HashMap();
        r0.put("event", "precacheProgress");
        r0.put("src", this.zza);
        r0.put("cachedSrc", this.zzb);
        r0.put("bytesLoaded", Integer.toString(this.zzc));
        r0.put("totalBytes", Integer.toString(this.zzd));
        r0.put("bufferedDuration", Long.toString(this.zze));
        r0.put("totalDuration", Long.toString(this.zzf));
        if (true == this.zzg) goto L5;
        String r1 = "0";
    L6:
        r0.put("cacheReady", r1);
        r0.put("playerCount", Integer.toString(this.zzh));
        r0.put("playerPreparedCount", Integer.toString(this.zzi));
        zzcfp.zze(this.zzj, "onPrecacheEvent", r0);
        return;
    L5:
        r1 = "1";
        goto L6
    }
}
