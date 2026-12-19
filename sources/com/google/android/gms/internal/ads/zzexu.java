package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexu implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzexu(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzext zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzext(r0, ((zzcjj) this.zzb).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
