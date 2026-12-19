package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeto implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzeto(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzesw r0 = zzesy.zza();
        ScheduledExecutorService r1 = (ScheduledExecutorService) this.zzb.zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzea)).booleanValue() == false) goto L5;
        zzgbh r2 = zzgbh.zzo(new zzewe(r0, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeb)).intValue(), r1));
    L6:
        zzhkx.zzb(r2);
        return r2;
    L5:
        r2 = zzgbh.zzn();
        goto L6
    }
}
