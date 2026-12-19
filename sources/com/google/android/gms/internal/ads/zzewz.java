package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewz implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;

    public zzewz(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzewx(r1, (ScheduledExecutorService) this.zzb.zzb(), (String) this.zzc.zzb(), (zzeny) this.zzd.zzb(), (Context) this.zze.zzb(), ((zzczc) this.zzf).zza(), (zzenu) this.zzg.zzb(), (zzdst) this.zzh.zzb(), (zzdxh) this.zzi.zzb());
    }
}
