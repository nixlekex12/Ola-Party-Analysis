package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzcyj(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzdad r2 = (zzdad) this.zza.zzb();
        zzfgt r3 = ((zzcvg) this.zzb).zza();
        ScheduledExecutorService r4 = (ScheduledExecutorService) this.zzc.zzb();
        zzgge r5 = zzcci.zza;
        zzhkx.zzb(r5);
        return new zzcyi(r2, r3, r4, r5, ((zzcvh) this.zze).zza());
    }
}
