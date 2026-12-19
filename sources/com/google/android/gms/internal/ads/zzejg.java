package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejg implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;

    public zzejg(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public final zzejf zza() {
        zzctg r2 = (zzctg) this.zza.zzb();
        zzeim r3 = ((zzein) this.zzb).zza();
        zzczn r4 = (zzczn) this.zzc.zzb();
        ScheduledExecutorService r5 = (ScheduledExecutorService) this.zzd.zzb();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzejf(r2, r3, r4, r5, r6, (zzdux) this.zzf.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
