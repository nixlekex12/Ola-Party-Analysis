package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzbya implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzbyc zzb;

    zzbya(zzbyc r1, Context r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzbyb r0 = (zzbyb) zzbyc.zza(this.zzb).get(this.zza);
        if (r0 == null) goto L8;
        long r1 = ((Long) zzbfz.zza.zze()).longValue();
        if ((r0.zza + r1) < com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()) goto L8;
        zzbxz r2 = new zzbxy(this.zza, r0.zzb).zza();
    L9:
        zzbyc r3 = this.zzb;
        Context r4 = this.zza;
        zzbyc.zza(r3).put(r4, new zzbyb(r3, r2));
        return r2;
    L8:
        r2 = new zzbxy(this.zza).zza();
        goto L9
    }
}
