package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfk implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ zzcfp zzk;

    zzcfk(zzcfp r4, String r5, String r6, long r7, long r9, long r11, long r13, long r15, boolean r17, int r18, int r19) {
        this.zza = r5;
        this.zzb = r6;
        this.zzc = r7;
        this.zzd = r9;
        this.zze = r11;
        this.zzf = r13;
        this.zzg = r15;
        this.zzh = r17;
        this.zzi = r18;
        this.zzj = r19;
        this.zzk = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap r0 = new HashMap();
        r0.put("event", "precacheProgress");
        r0.put("src", this.zza);
        r0.put("cachedSrc", this.zzb);
        r0.put("bufferedDuration", Long.toString(this.zzc));
        r0.put("totalDuration", Long.toString(this.zzd));
        zzbeg r1 = zzbep.zzbR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L6;
        r0.put("qoeLoadedBytes", Long.toString(this.zze));
        r0.put("qoeCachedBytes", Long.toString(this.zzf));
        r0.put("totalBytes", Long.toString(this.zzg));
        r0.put("reportTime", Long.toString(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()));
    L6:
        if (true == this.zzh) goto L8;
        String r2 = "0";
    L9:
        r0.put("cacheReady", r2);
        r0.put("playerCount", Integer.toString(this.zzi));
        r0.put("playerPreparedCount", Integer.toString(this.zzj));
        zzcfp.zze(this.zzk, "onPrecacheEvent", r0);
        return;
    L8:
        r2 = "1";
        goto L9
    }
}
