package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdaa implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzdaa(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzczx r0 = ((zzczz) this.zza).zza();
        Set r1 = ((zzhld) this.zzb).zzc();
        zzgge r2 = zzcci.zza;
        zzhkx.zzb(r2);
        return new zzczy(r0, r1, r2, (ScheduledExecutorService) this.zzd.zzb());
    }
}
