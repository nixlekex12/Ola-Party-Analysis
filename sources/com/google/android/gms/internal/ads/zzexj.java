package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzexj(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final zzexh zza() {
        zzcau r0 = (zzcau) this.zza.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzexh(r0, r1, ((zzcjj) this.zzc).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
