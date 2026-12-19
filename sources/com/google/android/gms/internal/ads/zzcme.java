package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcme implements zzdwe {
    private final Long zza;
    private final String zzb;
    private final zzcla zzc;
    private final zzcmi zzd;
    private final zzcme zze;

    /* synthetic */ zzcme(zzcla r1, zzcmi r2, Long r3, String r4, zzcmd r5) {
        this.zze = this;
        this.zzc = r1;
        this.zzd = r2;
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzdwe
    public final zzdwo zza() {
        zzcmi r0 = this.zzd;
        return zzdwp.zza(this.zza.longValue(), zzcmi.zza(r0), zzcmi.zzc(r0), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzdwe
    public final zzdws zzb() {
        zzcmi r0 = this.zzd;
        return zzdwt.zza(this.zza.longValue(), zzcmi.zza(r0), zzcmi.zzc(r0), this.zzc, this.zzb);
    }
}
