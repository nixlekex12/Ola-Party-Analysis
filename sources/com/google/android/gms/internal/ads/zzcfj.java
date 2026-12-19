package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfj implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzcfp zze;

    zzcfj(zzcfp r1, String r2, String r3, int r4, int r5, boolean r6) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap r0 = new HashMap();
        r0.put("event", "precacheProgress");
        r0.put("src", this.zza);
        r0.put("cachedSrc", this.zzb);
        r0.put("bytesLoaded", Integer.toString(this.zzc));
        r0.put("totalBytes", Integer.toString(this.zzd));
        r0.put("cacheReady", "0");
        zzcfp.zze(this.zze, "onPrecacheEvent", r0);
    }
}
