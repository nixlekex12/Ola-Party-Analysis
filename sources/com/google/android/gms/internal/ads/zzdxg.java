package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxg implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;
    private final zzhlg zzj;

    public zzdxg(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Executor r2 = (Executor) this.zza.zzb();
        Context r3 = ((zzcjj) this.zzb).zza();
        WeakReference r4 = ((zzcjk) this.zzc).zza();
        zzgge r5 = zzcci.zza;
        zzhkx.zzb(r5);
        return new zzdxf(r2, r3, r4, r5, (zzdst) this.zze.zzb(), (ScheduledExecutorService) this.zzf.zzb(), (zzdvm) this.zzg.zzb(), ((zzcjv) this.zzh).zza(), ((zzdgi) this.zzi).zza(), (zzfmq) this.zzj.zzb());
    }
}
