package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzead implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzead(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public final zzeac zza() {
        ScheduledExecutorService r2 = (ScheduledExecutorService) this.zza.zzb();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        zzgge r4 = zzcci.zzb;
        zzhkx.zzb(r4);
        return new zzeac(r2, r3, r4, ((zzeav) this.zzd).zza(), zzhko.zza(zzhla.zza(this.zze)));
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
