package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezt implements zzexw {
    private final zzcby zza;
    private final String zzb;
    private final ScheduledExecutorService zzc;
    private final zzgge zzd;
    private final zzbcp zze;

    zzezt(String r1, zzbcp r2, zzcby r3, ScheduledExecutorService r4, zzgge r5) {
        this.zzb = r1;
        this.zze = r2;
        this.zza = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 43;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzcK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzbeg r1 = zzbep.zzcP;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L12;
        com.google.common.util.concurrent.m r2 = zzgft.zzn(zzfvk.zza(Tasks.forResult(null), null), new zzezr(), this.zzd);
        if (((Boolean) zzbfy.zza.zze()).booleanValue() == false) goto L10;
        long r3 = ((Long) zzbfy.zzb.zze()).longValue();
        ScheduledExecutorService r4 = this.zzc;
        r2 = zzgft.zzo(r2, r3, TimeUnit.MILLISECONDS, r4);
    L10:
        return zzgft.zze(r2, Exception.class, new zzezs(this), this.zzd);
    L12:
        return zzgft.zzh(new zzezu(null, -1));
    }

    final /* synthetic */ zzezu zzc(Exception r3) {
        this.zza.zzw(r3, "AppSetIdInfoGmscoreSignal");
        return new zzezu(null, -1);
    }
}
