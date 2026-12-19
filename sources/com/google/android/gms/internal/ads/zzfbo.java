package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfbo implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;

    public zzfbo(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7) {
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
        zzcby r2 = (zzcby) this.zza.zzb();
        boolean r3 = ((zzfbc) this.zzb).zza().booleanValue();
        boolean r4 = ((zzfbd) this.zzc).zza().booleanValue();
        zzcbn r5 = new zzcbn();
        zzgge r6 = zzcci.zza;
        zzhkx.zzb(r6);
        return new zzfbm(r2, r3, r4, r5, r6, ((zzfaz) this.zzf).zza(), (ScheduledExecutorService) this.zzg.zzb());
    }
}
