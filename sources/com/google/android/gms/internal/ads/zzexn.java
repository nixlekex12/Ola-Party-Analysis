package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexn implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzexn(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final zzexl zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzexl(r0, ((zzcjj) this.zzb).zza(), ((zzcjv) this.zzc).zza(), ((zzcjo) this.zzd).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
