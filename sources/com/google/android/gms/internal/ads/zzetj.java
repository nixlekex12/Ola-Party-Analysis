package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzetj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzetj(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzewe(((zzerr) this.zza).zza(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzme)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
