package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmu implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;

    public zzdmu(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public final zzdmt zza() {
        com.google.android.gms.ads.internal.util.zzg r2 = ((zzcjh) this.zza).zza();
        zzfho r3 = ((zzczc) this.zzb).zza();
        zzdly r4 = (zzdly) this.zzc.zzb();
        zzdlt r5 = ((zzdmm) this.zzd).zza();
        zzdnf r6 = (zzdnf) this.zze.zzb();
        zzdnn r7 = (zzdnn) this.zzf.zzb();
        Executor r8 = (Executor) this.zzg.zzb();
        zzgge r9 = zzcci.zza;
        zzhkx.zzb(r9);
        return new zzdmt(r2, r3, r4, r5, r6, r7, r8, r9, (zzdlq) this.zzi.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
