package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqe implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;

    public zzcqe(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r2 = ((zzcjj) this.zza).zza();
        com.google.android.gms.ads.internal.util.zzg r3 = ((zzcjh) this.zzb).zza();
        zzehh r4 = (zzehh) this.zzc.zzb();
        zzdsi r5 = (zzdsi) this.zzd.zzb();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzcqd(r2, r3, r4, r5, r6, (zzgge) this.zzf.zzb(), (ScheduledExecutorService) this.zzg.zzb());
    }
}
