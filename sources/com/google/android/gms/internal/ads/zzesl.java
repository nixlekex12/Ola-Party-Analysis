package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesl implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzesl(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzesj zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzesj(r0, ((zzczc) this.zzb).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
