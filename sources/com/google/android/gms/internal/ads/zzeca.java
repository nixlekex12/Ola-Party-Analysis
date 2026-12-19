package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeca implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzeca(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final zzebz zza() {
        zzgge r0 = zzcci.zzb;
        zzhkx.zzb(r0);
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzebz(r0, r1, ((zzecv) this.zzc).zza(), zzhko.zza(zzhla.zza(this.zzd)));
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
