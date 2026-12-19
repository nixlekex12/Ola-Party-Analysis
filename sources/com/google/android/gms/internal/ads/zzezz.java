package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezz implements zzexw {
    private final Context zza;
    private final zzcby zzb;
    private final ScheduledExecutorService zzc;
    private final Executor zzd;
    private final String zze;
    private final zzcbp zzf;

    public zzezz(zzcbp r1, int r2, Context r3, zzcby r4, ScheduledExecutorService r5, Executor r6, String r7) {
        this.zzf = r1;
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 44;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        com.google.common.util.concurrent.m r0 = zzgft.zzm(zzgfk.zzu(zzgft.zzk(new zzezw(this), this.zzd)), new zzezx(), this.zzd);
        zzbeg r1 = zzbep.zzaW;
        return zzgft.zze((zzgfk) zzgft.zzo(r0, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).longValue(), TimeUnit.MILLISECONDS, this.zzc), Exception.class, new zzezy(this), zzggk.zzb());
    }

    final /* synthetic */ zzfaa zzc(Exception r3) {
        this.zzb.zzw(r3, "AttestationTokenSignal");
        return null;
    }
}
