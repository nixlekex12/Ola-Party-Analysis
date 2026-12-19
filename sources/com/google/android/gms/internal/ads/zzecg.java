package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzecg implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzecg(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzecf zza() {
        zzgge r0 = zzcci.zzb;
        zzhkx.zzb(r0);
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzecf(r0, r1, ((zzecy) this.zzc).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
