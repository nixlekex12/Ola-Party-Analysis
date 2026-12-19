package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezv implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzezv(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public static zzezt zza(String r7, zzbcp r8, zzcby r9, ScheduledExecutorService r10, zzgge r11) {
        return new zzezt(r7, r8, r9, r10, r11);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        String r2 = ((zzfaz) this.zza).zza();
        zzbcp r3 = new zzbcp();
        zzcby r4 = (zzcby) this.zzc.zzb();
        ScheduledExecutorService r5 = (ScheduledExecutorService) this.zzd.zzb();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzezt(r2, r3, r4, r5, r6);
    }
}
