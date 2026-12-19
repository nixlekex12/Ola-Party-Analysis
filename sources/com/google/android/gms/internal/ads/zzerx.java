package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerx implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzerx(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = ((zzcjj) this.zza).zza();
        zzcby r1 = (zzcby) this.zzb.zzb();
        ScheduledExecutorService r2 = (ScheduledExecutorService) this.zzc.zzb();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        return new zzerv(r0, r1, r2, r3);
    }
}
