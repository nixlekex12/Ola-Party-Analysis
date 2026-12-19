package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeai implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;

    public zzeai(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r2 = ((zzcjj) this.zza).zza();
        zzfho r3 = ((zzczc) this.zzb).zza();
        zzdzi r4 = ((zzdzj) this.zzc).zza();
        zzgge r5 = zzcci.zza;
        zzhkx.zzb(r5);
        return new zzeah(r2, r3, r4, r5, (ScheduledExecutorService) this.zze.zzb(), (zzeev) this.zzf.zzb(), (zzfmn) this.zzg.zzb());
    }
}
