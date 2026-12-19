package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqh implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;

    public zzeqh(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    public final zzeqf zza() {
        zzgge r2 = (zzgge) this.zza.zzb();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        return new zzeqf(r2, r3, ((zzcjj) this.zzc).zza(), ((zzczc) this.zzd).zza(), ((zzcsd) this.zze).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
