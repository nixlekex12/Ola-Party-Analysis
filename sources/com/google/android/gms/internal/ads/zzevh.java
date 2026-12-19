package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevh implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzevh(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzevf zza() {
        zzgge r0 = zzcci.zza;
        zzhkx.zzb(r0);
        return new zzevf(r0, (zzdya) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
