package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzebv implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;

    public zzebv(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public final zzebu zza() {
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzebu(r1, ((zzeaz) this.zzb).zza(), zzhko.zza(zzhla.zza(this.zzc)), (zzfmq) this.zzd.zzb(), ((zzcjj) this.zze).zza(), ((zzcjv) this.zzf).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
