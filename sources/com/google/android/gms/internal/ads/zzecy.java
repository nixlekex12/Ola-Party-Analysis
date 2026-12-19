package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecy implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzecy(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzecx zza() {
        return new zzecx(((zzcjj) this.zza).zza(), (ScheduledExecutorService) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
