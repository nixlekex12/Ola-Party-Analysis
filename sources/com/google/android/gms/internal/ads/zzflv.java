package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzflv implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzflv(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzflt(r0, (ScheduledExecutorService) this.zzb.zzb(), ((zzflw) this.zzc).zza());
    }
}
