package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfav implements zzexw {
    final ScheduledExecutorService zza;
    final Context zzb;
    final zzbvk zzc;

    public zzfav(zzbvk r1, ScheduledExecutorService r2, Context r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 49;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        com.google.common.util.concurrent.m r0 = zzgft.zzh(new Bundle());
        zzbeg r1 = zzbep.zzee;
        return zzgft.zzm(zzgft.zzo(r0, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).longValue(), TimeUnit.MILLISECONDS, this.zza), new zzfau(), zzcci.zza);
    }
}
