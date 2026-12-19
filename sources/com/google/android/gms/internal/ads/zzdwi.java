package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdwi implements zzhkp {
    private final zzhlg zza;

    public zzdwi(zzhlg r1) {
        this.zza = r1;
    }

    public static zzdwh zzc(zzbmo r1) {
        return new zzdwh(r1);
    }

    public final zzdwh zza() {
        return new zzdwh((zzbmo) this.zza.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
