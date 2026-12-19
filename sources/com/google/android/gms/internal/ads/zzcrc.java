package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcrc implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;

    public zzcrc(zzhlg r1, zzhlg r2, zzhlg r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbaj r0 = (zzbaj) this.zza.zzb();
        zzbqq r1 = (zzbqq) this.zzb.zzb();
        zzgge r2 = zzfkg.zza();
        zzhkx.zzb(r2);
        return new zzcqv(r0.zzc(), r1, r2);
    }
}
