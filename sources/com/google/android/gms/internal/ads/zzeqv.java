package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqv implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzeqv(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        com.google.common.util.concurrent.m r0 = (com.google.common.util.concurrent.m) this.zza.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzequ(r0, r1, (ScheduledExecutorService) this.zzc.zzb());
    }
}
