package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfn implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzcfp zzd;

    zzcfn(zzcfp r1, String r2, String r3, long r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap r0 = new HashMap();
        r0.put("event", "precacheComplete");
        r0.put("src", this.zza);
        r0.put("cachedSrc", this.zzb);
        r0.put("totalDuration", Long.toString(this.zzc));
        zzcfp.zze(this.zzd, "onPrecacheEvent", r0);
    }
}
